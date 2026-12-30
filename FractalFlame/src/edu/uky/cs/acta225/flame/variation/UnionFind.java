package edu.uky.cs.acta225.flame.variation;

import java.util.HashMap;

public class UnionFind<T> {
	private HashMap<T, T> parent;
	private HashMap<T, Integer> rank;
	
 	public UnionFind() {
		parent = new HashMap<T, T>();
		rank = new HashMap<T, Integer>();
	}
 	
 	public int getRank(T element) {
 		rank.putIfAbsent(element, Integer.valueOf(0));
 		return rank.get(element);
 	}
 	
 	public void union(T a, T b) {
 		T aSet = find(a);
 		T bSet = find(b);
 		if (aSet == bSet) {
 			return;
 		}
 		if (getRank(bSet) < getRank(aSet)) {
 			parent.put(bSet, aSet);
 		}
 		else {
 			parent.put(aSet, bSet);
 			if (getRank(aSet) == getRank(bSet)) {
 				rank.put(bSet, getRank(bSet) + 1);
 			}
 		}
 	}
 	
 	public T find(T element) {
 		parent.putIfAbsent(element, element);
 		if (!parent.get(element).equals(element)) {
 			parent.put(element, find(parent.get(element)));
 		}
 		return parent.get(element);
 	}
}
