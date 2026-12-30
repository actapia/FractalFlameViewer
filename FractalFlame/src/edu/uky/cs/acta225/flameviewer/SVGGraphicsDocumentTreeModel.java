package edu.uky.cs.acta225.flameviewer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.event.TreeModelListener;
import javax.swing.tree.TreeModel;
import javax.swing.tree.TreePath;

import org.apache.batik.anim.dom.SVGOMElement;
import org.apache.batik.anim.dom.SVGOMSVGElement;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.svg.SVGDocument;
import org.w3c.dom.svg.SVGElement;

import edu.uky.cs.acta225.flame.svg.SVGElementProxy;

public class SVGGraphicsDocumentTreeModel implements TreeModel {
//	private SVGDocument document;
	SVGElementProxy<?> root;
	ArrayList<TreeModelListener> listeners;
	
	public SVGGraphicsDocumentTreeModel(SVGDocument doc) {
		listeners = new ArrayList<TreeModelListener>();
		if (doc == null) {
			return;
		}
		SVGOMSVGElement rootElement = null;
		NodeList childNodes = doc.getChildNodes();
		for (int i = 0; i < childNodes.getLength(); i++) {
			Node elem = childNodes.item(i);
			if (elem instanceof SVGOMSVGElement) {
				rootElement = (SVGOMSVGElement)elem;
				break;
			}
		}
		root = SVGElementProxy.createProxy(rootElement);
		
	}

	@Override
	public Object getRoot() {
		return root;
	}

	@Override
	public Object getChild(Object parent, int index) {
		return ((SVGElementProxy)parent).getChildren().get(index);
	}

	@Override
	public int getChildCount(Object parent) {
		return ((SVGElementProxy)parent).getChildren().size();
	}

	@Override
	public boolean isLeaf(Object node) {
		return getChildCount(node) == 0;
	}

	@Override
	public void valueForPathChanged(TreePath path, Object newValue) {
		throw new UnsupportedOperationException();
	}

	@Override
	public int getIndexOfChild(Object parent, Object child) {
		return ((SVGElementProxy)parent).getChildren().indexOf(child);
	}

	@Override
	public void addTreeModelListener(TreeModelListener l) {
		listeners.add(l);
	}

	@Override
	public void removeTreeModelListener(TreeModelListener l) {
		listeners.remove(l);
	}

}
