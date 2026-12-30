package edu.uky.cs.acta225.flame.variation;

import java.io.File;
import java.io.IOException;

public abstract class ImageVariation extends ParameterizedVariation {
	public ImageVariation(String n, Number[] params) {
		super(n, params);
	}

	public abstract void setImage(File imageFile) throws IOException;
	
	@Override
	public Object accept(VariationVisitor visitor) {
		return visitor.visit(this);
	}
}
