package edu.uky.cs.acta225.flame.svg;

import java.util.ArrayList;
import java.util.Collection;

import edu.uky.cs.acta225.flame.Point;

public class CompoundCurve implements Curve {
	private ArrayList<Curve> curves;
	
	public CompoundCurve(Collection<Curve> c) {
		curves = new ArrayList<Curve>();
		curves.addAll(c);
	}

	@Override
	public Point pointAtLength(double p) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public double totalLength() {
		// TODO Auto-generated method stub
		return 0;
	}
}
