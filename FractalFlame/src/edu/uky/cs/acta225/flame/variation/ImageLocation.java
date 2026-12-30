package edu.uky.cs.acta225.flame.variation;

import edu.uky.cs.acta225.flame.Point;

public class ImageLocation {
	private int x, y;
	
	public ImageLocation(int xx, int yy) {
		x = xx;
		y = yy;
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}
	
	public Point toPoint() {
		return new Point(x, y);
	}
	
	public Point toNormalizedPoint(int imageWidth, int imageHeight, double scale) {
		double dx = x;
		double dy = y;
		double dWidth = imageWidth;
		double dHeight = imageHeight;
		double divDim = Math.max(dWidth, dHeight);
		return new Point(2*scale*(dx-dWidth/2)/divDim, 2*scale*(dy-dHeight/2)/divDim);
	}
}
