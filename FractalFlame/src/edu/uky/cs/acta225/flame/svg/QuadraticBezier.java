package edu.uky.cs.acta225.flame.svg;

import edu.uky.cs.acta225.flame.Point;

public class QuadraticBezier {
	private Point a, b, c, d, e;
	
	public QuadraticBezier(Point aa, Point bb, Point cc, Point dd, Point ee) {
		a = aa;
		b = bb;
		c = cc;
		d = dd;
		e = ee;
	}
}
