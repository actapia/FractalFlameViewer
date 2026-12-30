package edu.uky.cs.acta225.flameviewer;

import java.awt.Component;
import java.awt.Dimension;
import java.io.File;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.TreeCellRenderer;

import edu.uky.cs.acta225.flame.svg.SVGElementProxy;
import edu.uky.cs.acta225.flame.variation.ImageVariation;
import edu.uky.cs.acta225.flame.variation.SVGVariation;

public class SVGVariationControlPanel extends ImageVariationControlPanel {
	private JTree svgTree;
	
	private static ImageIcon groupIcon = new ImageIcon("shape_group.png");
	private static ImageIcon pathIcon = new ImageIcon("vector.png");
	private static ImageIcon documentIcon = new ImageIcon("page.png");
	private static ImageIcon linkIcon = new ImageIcon("link.png");
	private static ImageIcon animateIcon = new ImageIcon("lightning.png");
	private static ImageIcon animateMotionIcon = new ImageIcon("lightning_go.png");
	private static ImageIcon circleIcon = new ImageIcon("circle.png");
	private static ImageIcon defsIcon = new ImageIcon("book.png");
	private static ImageIcon descIcon = new ImageIcon("textfield_rename.png");
	private static ImageIcon filterIcon = new ImageIcon("wand.png");
	private static ImageIcon imageIcon = new ImageIcon("image.png");
	private static ImageIcon lineIcon = new ImageIcon("single_line.png");
	private static ImageIcon polylineIcon = new ImageIcon("line.png");
	private static ImageIcon gradientIcon = new ImageIcon("gradient.png");
	private static ImageIcon markerIcon = new ImageIcon("bullet_blue.png");
	private static ImageIcon metadataIcon = new ImageIcon("page_white_text.png");
	private static ImageIcon mpathIcon = new ImageIcon("page_link.png");
	private static ImageIcon patternIcon = new ImageIcon("shading.png");
	private static ImageIcon polygonIcon = new ImageIcon("shape.png");
	private static ImageIcon radialGradientIcon = new ImageIcon("radial_gradient.png");
	private static ImageIcon rectIcon = new ImageIcon("shape_square.png");
	private static ImageIcon scriptIcon = new ImageIcon("script.png");
	private static ImageIcon setIcon = new ImageIcon("tag_blue.png");
	private static ImageIcon stopIcon = new ImageIcon("stop.png");
	private static ImageIcon styleIcon = new ImageIcon("css.png");
	private static ImageIcon switchIcon = new ImageIcon("arrow_divide.png");
	private static ImageIcon symbolIcon = new ImageIcon("asterisk_yellow.png");
	private static ImageIcon textIcon = new ImageIcon("style.png");
	private static ImageIcon tspanIcon = new ImageIcon("tspan.png");
	private static ImageIcon viewIcon = new ImageIcon("magnifier.png");
	
	private static Map<String, ImageIcon> iconMap = Map.ofEntries(
			Map.entry("g", groupIcon),
			Map.entry("svg", documentIcon),
			Map.entry("path", pathIcon),
			Map.entry("a", linkIcon),
			Map.entry("animate", animateIcon),
			Map.entry("animateMotion", animateMotionIcon),
			Map.entry("circle", circleIcon),
			Map.entry("clipPath", pathIcon),
			Map.entry("defs", defsIcon),
			Map.entry("desc", descIcon),
			Map.entry("ellipse", circleIcon),
			Map.entry("filter", filterIcon),
			// Missing fe tags.
			Map.entry("foreignObject", documentIcon),
			Map.entry("image", imageIcon),
			Map.entry("linearGradient", gradientIcon),
			Map.entry("line", lineIcon),
			Map.entry("marker", markerIcon),
			// Missing mask.
			Map.entry("metadata", metadataIcon),
			Map.entry("mpath", mpathIcon),
			Map.entry("pattern", patternIcon),
			Map.entry("polygon", polygonIcon),
			Map.entry("polyline", polylineIcon),
			Map.entry("radialGradient", radialGradientIcon),
			Map.entry("rect", rectIcon),
			Map.entry("script", scriptIcon),
			Map.entry("set", setIcon),
			Map.entry("stop", stopIcon),
			Map.entry("style", styleIcon),
			Map.entry("switch", switchIcon),
			Map.entry("symbol", symbolIcon),
			Map.entry("text", textIcon),
			Map.entry("textPath", mpathIcon),
			Map.entry("title", descIcon),
			Map.entry("tspan", tspanIcon),
			Map.entry("use", mpathIcon),
			Map.entry("view", viewIcon)
	);
			

	public SVGVariationControlPanel(SVGVariation vari) {
		super(vari);
		JPanel svgOptionsPanel = new JPanel();
		svgOptionsPanel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createTitledBorder("SVG options"), BorderFactory.createEmptyBorder(10,10,10,10)));
		svgTree = new JTree();
		JScrollPane scrollPane = new JScrollPane(svgTree);
		scrollPane.setPreferredSize(new Dimension(200, 200));
		svgTree.setModel(new SVGGraphicsDocumentTreeModel(vari.getDocument()));
		svgTree.setCellRenderer(new DefaultTreeCellRenderer() {

			@Override
			public Component getTreeCellRendererComponent(JTree tree, Object value, boolean selected, boolean expanded,
					boolean leaf, int row, boolean hasFocus) {
				super.getTreeCellRendererComponent(tree, value, selected, expanded, leaf, row, hasFocus);
				SVGElementProxy node = (SVGElementProxy)value;
				String tagName = node.getElement().getTagName();
				if (iconMap.containsKey(tagName)) {
					setIcon(iconMap.get(tagName));
				}
				return this;
			}
			
		});
		svgOptionsPanel.add(scrollPane);
		this.add(svgOptionsPanel);
	}

	@Override
	public void onImageLoad(File f) {
		super.onImageLoad(f);
		svgTree.setModel(new SVGGraphicsDocumentTreeModel(((SVGVariation)variation).getDocument()));
	}
}
