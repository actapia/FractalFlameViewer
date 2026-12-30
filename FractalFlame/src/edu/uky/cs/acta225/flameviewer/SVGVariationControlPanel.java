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
	public SVGVariationControlPanel(SVGVariation vari) {
		super(vari);
	}
}
