package edu.uky.cs.acta225.flame.svg;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

import org.apache.batik.anim.dom.SVGOMElement;
import org.apache.batik.bridge.BridgeContext;
import org.apache.batik.bridge.SVGShapeElementBridge;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.svg.SVGPoint;
import org.w3c.dom.svg.SVGRect;


public abstract class SVGElementProxy<T extends SVGOMElement> {
	protected T element;
	private ArrayList<SVGElementProxy<?>> children;
	private static Map<String, Function<SVGOMElement, SVGElementProxy<?>>> elementMap = Map.ofEntries(
			Map.entry("path", SVGPathProxy::new)
	);
	
	protected SVGElementProxy(T elem) {
		element = elem;
		children = new ArrayList<SVGElementProxy<?>>();
	}
	
	public List<SVGElementProxy<?>> getChildren() {
		return Collections.unmodifiableList(children); 
	}
	
	public static SVGElementProxy<?> createProxy(SVGOMElement elem) {
		SVGElementProxy<?> proxy;
		if (elementMap.containsKey(elem.getElement().getTagName())) {
			proxy = elementMap.get(elem.getElement().getTagName()).apply(elem);
		}
		else {
			proxy = new DefaultSVGElementProxy(elem);
		}
		NodeList childNodes = elem.getChildNodes();
		for (int i =  0; i < childNodes.getLength(); i++) {
			Node child = childNodes.item(i);
			if (child instanceof SVGOMElement) {
				proxy.children.add(createProxy((SVGOMElement)child));
			}
		}
		return proxy;
	}
	
	public String toString() {
		StringBuilder builder = new StringBuilder();
		ArrayList<String> tags = new ArrayList<String>();
		builder.append(element.getTagName());
		if (element.getId() != null) {
			tags.add(String.format("id = %s", element.getId()));
		}
		String cls = element.getAttribute("class");
		if ((cls != null) && !cls.isEmpty()) {
			tags.add(String.format("class = %s", cls));
		}
		if (!tags.isEmpty()) {
			builder.append(String.format(" [%s]", String.join(";", tags)));
		}
		return builder.toString();
	}

	public SVGOMElement getElement() {
		return element;
	}
	
	public abstract boolean isGeometry();
	
	public abstract float getTotalLength();
	
	public abstract SVGPoint getPointAtLength(float dist);
	
	public abstract void prepareForGraphics(SVGShapeElementBridge bridge, BridgeContext ctx);
	
	public abstract SVGRect getBBox();
}