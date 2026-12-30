package edu.uky.cs.acta225.flame.svg;

import edu.uky.cs.acta225.flame.Point;

public class CubicBezier {
	private Point a, b, c, d;
	
	public CubicBezier(Point aa, Point bb, Point cc, Point dd) {
		a = aa;
		b = bb;
		c = cc;
		d = dd;
	}
}
