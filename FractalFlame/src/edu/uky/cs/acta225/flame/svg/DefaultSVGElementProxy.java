package edu.uky.cs.acta225.flame.svg;

import org.apache.batik.anim.dom.SVGOMElement;
import org.apache.batik.bridge.BridgeContext;
import org.apache.batik.bridge.SVGShapeElementBridge;
import org.w3c.dom.svg.SVGPoint;
import org.w3c.dom.svg.SVGRect;

public class DefaultSVGElementProxy extends SVGElementProxy<SVGOMElement> {
	protected DefaultSVGElementProxy(SVGOMElement elem) {
		super(elem);
	}

	@Override
	public boolean isGeometry() {
		return false;
	}

	@Override
	public float getTotalLength() {
		throw new UnsupportedOperationException();
	}

	@Override
	public SVGPoint getPointAtLength(float dist) {
		throw new UnsupportedOperationException();
	}

	@Override
	public void prepareForGraphics(SVGShapeElementBridge bridge, BridgeContext ctx) {}

	@Override
	public SVGRect getBBox() {
		throw new UnsupportedOperationException();
	}
	
	
}
