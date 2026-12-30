package edu.uky.cs.acta225.flame.svg;

import org.apache.batik.anim.dom.SVGOMElement;
import org.apache.batik.anim.dom.SVGOMPathElement;
import org.apache.batik.bridge.BridgeContext;
import org.apache.batik.bridge.SVGShapeElementBridge;
import org.w3c.dom.svg.SVGPoint;
import org.w3c.dom.svg.SVGRect;

public class SVGPathProxy extends SVGElementProxy<SVGOMPathElement> {
	public SVGPathProxy(SVGOMElement path) {
		super((SVGOMPathElement)path);
	}
	
	@Override
	public float getTotalLength() {
		return element.getTotalLength();
	}
	
	
	@Override
	public void prepareForGraphics(SVGShapeElementBridge bridge, BridgeContext ctx) {
		bridge.createGraphicsNode(ctx, element);
		element.setSVGContext(bridge);
	}

	@Override
	public boolean isGeometry() {
		return true;
	}

	@Override
	public SVGPoint getPointAtLength(float dist) {
		return element.getPointAtLength(dist);
	}

	@Override
	public SVGRect getBBox() {
		return element.getBBox();
	}
}
