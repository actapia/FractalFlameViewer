package edu.uky.cs.acta225.flame.svg;

import edu.uky.cs.acta225.flame.Point;

public class Line implements Curve {
	private Point a, b;
	
	public Line(Point aa, Point bb) {
		a = aa;
		b = bb;
	}
	
	private Point pointAt(double t) {
		return new Point((1-t)*a.getX() + t*b.getX(), (1-t)*a.getY() + t*b.getY());
	}

	@Override
	public Point pointAtLength(double p) {
		return pointAt(p/totalLength());
	}

	@Override
	public double totalLength() {
		// TODO Auto-generated method stub
		return a.distance(b);
	}
}
