package edu.uky.cs.acta225.flame.variation;

import edu.uky.cs.acta225.flame.Point;

public class LissajousVariation extends ParameterizedVariation {
	private static String NAME = "Lissajous";
	private static String[] PARAMETER_NAMES = {"Pull", "Radius", "Movement", "a", "b"};
	
	private static int PULL = 0;
	private static int RADIUS = 1;
	private static int MOVEMENT = 2;
	private static int A = 3;
	private static int B = 4;
	

	private double last;
	
	private static Number[] makeParamArray(double pl, double rad, double mov, int a, int b) {
		Number[] values = new Number[PARAMETER_NAMES.length];
		values[PULL] = pl;
		values[RADIUS] = rad;
		values[MOVEMENT] = mov;
		values[A] = a;
		values[B] = b;
		return values;
	}
	
	public LissajousVariation(String n, double pl, double rad, double mov, int a, int b) {
		super(n, makeParamArray(pl, rad, mov, a, b));
	}
	
	public LissajousVariation() {
		super(NAME, makeParamArray(0.9, 1, 0.1, 1, 1));
	}
	
	public double getRadius() {
		return parameters[RADIUS].doubleValue();
	}

	public double getPull() {
		return parameters[PULL].doubleValue();
	}
	
	public double getMovement() {
		return parameters[MOVEMENT].doubleValue();
	}
	
	public int getA() {
		return parameters[A].intValue();
	}
	
	public int getB() {
		return parameters[B].intValue();
	}

	@Override
	public Point calculate(double x, double y) {
		double theta = last + 2*Math.random()*getMovement() - getMovement();
		Point point2 = new Point(getRadius()*Math.cos(getA()*theta), getRadius()*Math.sin(getB()*theta));
		last = theta;
		return new Point(getPull()*point2.getX() + (1-getPull())*x, getPull()*point2.getY() + (1-getPull())*y);
	}

	@Override
	public String getVariationTypeName() {
		return NAME;
	}

	@Override
	public NamedVariation cloneVariation() {
		return new LissajousVariation(name, getPull(), getRadius(), getMovement(), getA(), getB());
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
		if (index == 1) {
			return Double.MAX_VALUE;
		}
		if (index == 2) {
			return 2 * Math.PI;
		}
		if (index >= 3) {
			return Integer.MAX_VALUE;
		}
		return 1;
	}
	
	@Override
	public String[] getParameterNames() {
		return PARAMETER_NAMES;
	}
	
	@Override
	public String getParameterName(int index) {
		return PARAMETER_NAMES[index];
	}
}
