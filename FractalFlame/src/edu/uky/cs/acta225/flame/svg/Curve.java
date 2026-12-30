package edu.uky.cs.acta225.flame.svg;

import edu.uky.cs.acta225.flame.Point;

public interface Curve {
	public Point pointAtLength(double p);
	public double totalLength();
}
