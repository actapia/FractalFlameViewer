package edu.uky.cs.acta225.flameviewer;

import java.util.ArrayList;

import javax.swing.event.TreeModelListener;
import javax.swing.tree.TreeModel;
import javax.swing.tree.TreePath;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class DocumentTreeModel implements TreeModel  {
	private Document document;
	private ArrayList<TreeModelListener> listeners;
	
	public DocumentTreeModel(Document doc) {
		document = doc;
		listeners = new ArrayList<TreeModelListener>();
	}

	@Override
	public Object getRoot() {
		return document;
	}

	@Override
	public Object getChild(Object parent, int index) {
		return ((Node)parent).getChildNodes().item(index);
	}

	@Override
	public int getChildCount(Object parent) {
		return ((Node)parent).getChildNodes().getLength();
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
		Node node = (Node)parent;
		if (!node.getOwnerDocument().equals(document)) {
			return -1;
		}
		NodeList children = node.getChildNodes();
		for (int i = 0; i < children.getLength(); i++) {
			if (children.item(i).equals(child)) {
				return i;
			}
		}
		return -1;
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
