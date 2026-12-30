package edu.uky.cs.acta225.flame.variation;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.concurrent.ThreadLocalRandom;

import javax.imageio.ImageIO;

import edu.uky.cs.acta225.flame.Distribution;
import edu.uky.cs.acta225.flame.Point;
import edu.uky.cs.acta225.imageutils.ImageUtilities;

public class RasterVariation extends ImageVariation {
	public final static String NAME = "Image";
	private final static String[] PARAMETER_NAMES = {"Pull", "Scale", "Noise", "Neighborhood", "Locality"};

	
	private BufferedImage image;
//	private UnionFind<Point> components;
	private Distribution<ImageLocation> locDistr;
	private ImageLocation last;
	
	private static int PULL = 0;
	private static int SCALE = 1;
	private static int NOISE = 2;
	private static int NEIGHBORHOOD = 3;
	private static int LOCALITY = 4;
	
//	private static ArrayList<Point> neighbors()
	
	private static Number[] makeParamArray(double pl, double scl, double nse, double neigh, double loc) {
		Number[] values = new Number[PARAMETER_NAMES.length];
		values[PULL] = pl;
		values[SCALE] = scl;
		values[NOISE] = nse;
		values[NEIGHBORHOOD] = neigh;
		values[LOCALITY] = loc;
		return values;
	}

	public RasterVariation(String n, BufferedImage img, double pl, double scl, double nse, double neigh, double loc) {
		super(n, makeParamArray(pl, scl, nse, neigh, loc));
		setImage(img);
//		components = new UnionFind<Point>();
//		for (int x = 0; x < img.getWidth(); x++) {
//			for (int y = 0; y < img.getWidth(); y++) {
//				int alpha = ImageUtilities.getAlphaComponent(image.getRGB(x, y));
//				if (alpha > 0) {
//					if (x > 0) {
//						
//					}
//				}
//
//			}
//		}
	}
	
	public RasterVariation(String n) {
		super(n, makeParamArray(0.9, 100, 0.01, 0.25, 0.99));
	}
	
	public RasterVariation() {
		this(NAME);
	}
	
	public static Distribution<ImageLocation> imageToDistribution(BufferedImage img) {
		Distribution<ImageLocation> distr = new Distribution<ImageLocation>();
		for (int x = 0; x < img.getWidth(); x++) {
			for (int y = 0; y < img.getHeight(); y++) {
				ImageLocation p = new ImageLocation(x, y);
//				System.out.println("Point: " + p.toString());
				int rgb = img.getRGB(x, y);
				int alpha = ImageUtilities.getAlphaComponent(rgb);
//				System.out.println("Alpha: " + alpha);
				if (alpha > 0) {
					distr.put(p, alpha);
				}
			}
		}
		return distr;
	}
	
//	public Distribution<ImageLocation> getNeighborDistribution(ImageLocation loc, int radius) {
//		Distribution<ImageLocation> distr = new Distribution<ImageLocation>();
//		Deque<ImageLocation> locs = new ArrayDeque<ImageLocation>();
//		locs.push(loc);
//		while (!locs.isEmpty()) {
//			ImageLocation curr = locs.pop();
//			int alpha = ImageUtilities.getAlphaComponent(image.getRGB(curr.getX(), curr.getY()));
//			if (alpha > 0) {
//				distr.put(curr, alpha);
//			}
//		}
//		
//	}
	
	private ArrayList<ImageLocation> getNeighbors(ImageLocation loc) {
		ArrayList<ImageLocation> locs = new ArrayList<ImageLocation>();
		if (loc.getX() > 0) {
			locs.add(new ImageLocation(loc.getX() - 1, loc.getY()));
		}
		if (loc.getY() > 0) {
			locs.add(new ImageLocation(loc.getX(), loc.getY() - 1));
		}
		if (loc.getX() < image.getWidth() - 1) {
			locs.add(new ImageLocation(loc.getX() + 1, loc.getY()));
		}
		if (loc.getY() < image.getHeight() - 1) {
			locs.add(new ImageLocation(loc.getX(), loc.getY() + 1));
		}
		return locs;
	}
	
	private ImageLocation selectNeighbor(ImageLocation loc, double prob) {
		HashSet<ImageLocation> seen = new HashSet<ImageLocation>();
		boolean flag = true;
		while (flag) {
			seen.add(loc);
			ArrayList<ImageLocation> neighbors = getNeighbors(loc);
			Distribution<ImageLocation> neighborDist = new Distribution<ImageLocation>();
			for (ImageLocation neighbor: neighbors) {
				if (seen.contains(neighbor)) {
					continue;
				}
				int alpha = ImageUtilities.getAlphaComponent(image.getRGB(neighbor.getX(), neighbor.getY()));
				neighborDist.put(neighbor, alpha);
			}
			if ((neighborDist.size() == 0) || ThreadLocalRandom.current().nextDouble() > prob) {
				flag = false;
			}
			else {
				loc = neighborDist.sample();
			}
		}
		return loc;
	}
	
	public double getPull() {
		return parameters[PULL].doubleValue();
	}
	
	public double getNoise() {
		return parameters[NOISE].doubleValue();
	}
	
	public double getScale() {
		return parameters[SCALE].doubleValue();
	}
	
	public double getLocality() {
		return parameters[LOCALITY].doubleValue();
	}
	
	public double getNeighborhood() {
		return parameters[NEIGHBORHOOD].doubleValue();
	}

	@Override
	public Point calculate(double x, double y) {
		if (image == null)
			return null;
		ImageLocation loc;
		if (last == null) {
			loc = locDistr.sample();
		}
		else {
			if (ThreadLocalRandom.current().nextDouble() < getLocality()) {
				loc = selectNeighbor(last, getNeighborhood());
			}
			else {
				loc = locDistr.sample();
			}
		}
//		Point point = image.sample();
//		if (last != null) {
//			while (point.distance(last) > 2) {
//				point = image.sample();
//			}
//		}
		
		last = loc;
		Point point = loc.toNormalizedPoint(image.getWidth(), image.getHeight(), getScale());
		Point point2 = new Point(point.getX() + Math.random()*getNoise()*getScale(), point.getY() + Math.random()*getNoise()*getScale());
		Point point3 = new Point(point2.getX() + x, point2.getY() + y);
//		Point point2 = point;
////		System.out.println("Point:" + point.toString());
		return new Point((1-getPull())*x + getPull()*point3.getX(), (1-getPull())*y + getPull()*point3.getY());
	}

	@Override
	public String getVariationTypeName() {
		return NAME;
	}

	@Override
	public NamedVariation cloneVariation() {
		return new RasterVariation(name, image, getPull(), getScale(), getNoise(), getNeighborhood(), getLocality());
	}
	
	public void setImage(BufferedImage img) {
		image = img;
		if (img != null)
			locDistr = imageToDistribution(img);
	}
	
	public void setImage(File imageFile) throws IOException {
		BufferedImage img = ImageIO.read(imageFile);
		setImage(img);
	}
	

	@Override
	public int getNumParameters() {
		// TODO Auto-generated method stub
		return PARAMETER_NAMES.length;
	}

	@Override
	public Number getMinimum(int index) {
		return 0;
	}

	@Override
	public Number getMaximum(int index) {
		if (index == 1) {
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
