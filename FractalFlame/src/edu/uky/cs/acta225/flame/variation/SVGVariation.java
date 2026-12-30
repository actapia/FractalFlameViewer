package edu.uky.cs.acta225.flame.variation;

import java.awt.Shape;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import javax.xml.namespace.NamespaceContext;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import org.apache.batik.anim.dom.SAXSVGDocumentFactory;
import org.apache.batik.anim.dom.SVGOMElement;
import org.apache.batik.anim.dom.SVGOMPathElement;
import org.apache.batik.bridge.BridgeContext;
import org.apache.batik.bridge.DocumentLoader;
import org.apache.batik.bridge.GVTBuilder;
import org.apache.batik.bridge.SVGPathElementBridge;
import org.apache.batik.bridge.SVGShapeElementBridge;
import org.apache.batik.bridge.UserAgent;
import org.apache.batik.bridge.UserAgentAdapter;
import org.apache.batik.ext.awt.geom.PathLength;
import org.apache.batik.gvt.GraphicsNode;
import org.apache.batik.util.XMLResourceDescriptor;
import org.w3c.dom.NodeList;
import org.w3c.dom.svg.SVGDocument;
import org.w3c.dom.svg.SVGPathElement;
import org.w3c.dom.svg.SVGPoint;
import org.w3c.dom.svg.SVGRect;

import edu.uky.cs.acta225.flame.Point;
import edu.uky.cs.acta225.flame.svg.BidiMapNamespaceContextBuilder;
import edu.uky.cs.acta225.flame.svg.SVGElementProxy;

public class SVGVariation extends ImageVariation {
	private static String NAME = "SVG";
	private static String[] PARAMETER_NAMES = {"Pull", "Radius", "Movement"};
	
	private static int PULL = 0;
	private static int SCALE = 1;
	private static int MOVEMENT = 2;
	
	private SVGDocument doc;
//	private ArrayList<SVGElementProxy<?>> curveElements;
	private double last;
//	private BridgeContext ctx;
//	private Map<String, SVGShapeElementBridge> bridges;
	private Rectangle2D boundingBox;
	private Shape outline;
	private PathLength pl;
	
	private static NamespaceContext svgNamespaceContext = (new BidiMapNamespaceContextBuilder(Map.ofEntries(
			Map.entry("svg", "http://www.w3.org/2000/svg")))).buildContext();
	
	private static Number[] makeParamArray(double pl, double scale, double mov) {
		Number[] values = new Number[PARAMETER_NAMES.length];
		values[PULL] = pl;
		values[SCALE] = scale;
		values[MOVEMENT] = mov;
		return values;
	}

	public SVGVariation(String n, SVGDocument document, double pl, double scale, double mov) {
		super(n, makeParamArray(pl, scale, mov));
		setImage(document);
//		curveElements = new ArrayList<SVGElementProxy<?>>();
//		bridges = Map.ofEntries(Map.entry("path", new SVGPathElementBridge()));
	}
	
//	private SVGVariation(String n, SVGDocument document, Shape out)
	
	public SVGVariation() {
		super(NAME, makeParamArray(0.9, 1, 0.1));
	}
	
	public SVGDocument getDocument() {
		return doc;
	}
	
//	public void setCurveElements(Collection<SVGElementProxy<?>> elements) {
//		curveElements.clear();
//		curveElements.addAll(elements);
//		float minX = Float.MAX_VALUE;
//		float minY = Float.MAX_VALUE;
//		float maxX = -Float.MAX_VALUE;
//		float maxY = -Float.MAX_VALUE;
//		for (SVGElementProxy<?> elem: curveElements) {
//			if (bridges.containsKey(elem.getElement().getTagName())) {
//				elem.prepareForGraphics(bridges.get(elem.getElement().getTagName()), ctx);
//			}
//			SVGRect bbox = elem.getBBox();
//			minX = Math.min(bbox.getX(), minX);
//			minY = Math.min(bbox.getY(), minY);
//			maxX = Math.min(bbox.getX() + bbox.getWidth(), maxX);
//			maxY = Math.min(bbox.getY() + bbox.getHeight(), maxY);
//		}
//		boundingBox = (minX, minY, maxX - minX, maxY - minY);
//	}
	
	public void setImage(SVGDocument document) {
		doc = document;
		if (doc == null) {
			return;
		}
		UserAgent userAgent = new UserAgentAdapter();
		BridgeContext ctx = new BridgeContext(userAgent);
		ctx.setDynamic(true);
		GVTBuilder builder = new GVTBuilder();
		GraphicsNode graphicsNode = builder.build(ctx, doc);
		outline = graphicsNode.getOutline();
		pl =  new PathLength(outline);
		boundingBox = graphicsNode.getBounds();
	}
	
	@Override
	public void setImage(File imageFile) throws IOException {
		BufferedReader reader = new BufferedReader(new FileReader(imageFile));
	    String parser = XMLResourceDescriptor.getXMLParserClassName();
	    SAXSVGDocumentFactory f = new SAXSVGDocumentFactory(parser);
	    setImage((SVGDocument)f.createDocument(imageFile.getAbsolutePath(), reader));
	}

	@Override
	public Point calculate(double x, double y) {
		if (outline == null) {
			return null;
		}
		
		last = (last + getMovement())%pl.lengthOfPath();
		Point2D point = pl.pointAtLength((float)last);
		double divDim = Math.max(boundingBox.getWidth(), boundingBox.getHeight());
		Point point2 = new Point((point.getX() - boundingBox.getX() - boundingBox.getWidth()/2)/divDim,  (point.getY() - boundingBox.getY() - boundingBox.getHeight()/2)/divDim);
		Point point3 = new Point(getScale()*point2.getX(), getScale()*point2.getY());
		var res = new Point(getPull()*point3.getX() + (1-getPull())*x, getPull()*point3.getY() + (1-getPull())*y);
		return res;
	}

	@Override
	public String getVariationTypeName() {
		return NAME;
	}
	
	public double getPull() {
		return parameters[PULL].doubleValue();
	}
	
	public double getMovement() {
		return parameters[MOVEMENT].doubleValue();
	}
	
	public double getScale() {
		return parameters[SCALE].doubleValue();
	}

	@Override
	public NamedVariation cloneVariation() {
//		System.out.println("Clone!");
//		System.out.println(doc);
		return new SVGVariation(name, doc, getPull(), getScale(), getMovement());
	}

	@Override
	public int getNumParameters() {
		return PARAMETER_NAMES.length;
	}

	@Override
	public Number getMinimum(int index) {
		return 0;
	}

	@Override
	public Number getMaximum(int index) {
		if (index == 0) {
			return 1;
		}
		return Double.MAX_VALUE;
	}
	
	@Override
	public Object accept(VariationVisitor visitor) {
		return visitor.visit(this);
	}
	
	
}
