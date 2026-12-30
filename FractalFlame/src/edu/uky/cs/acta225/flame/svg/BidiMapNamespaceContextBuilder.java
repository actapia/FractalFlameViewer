package edu.uky.cs.acta225.flame.svg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

import javax.xml.namespace.NamespaceContext;

import org.apache.commons.collections4.BidiMap;
import org.apache.commons.collections4.bidimap.DualHashBidiMap;

public class BidiMapNamespaceContextBuilder {
	private BidiMap<String, String> namespaces;
	
	private static class BidiMapNamespaceContext implements NamespaceContext {
		private BidiMap<String, String> namespaces;
		
		public BidiMapNamespaceContext(BidiMap<String, String> map) {
			namespaces = new DualHashBidiMap<String, String>(map);
		}
		
		@Override
		public String getNamespaceURI(String prefix) {
			if (namespaces.containsKey(prefix)) {
				return namespaces.get(prefix);
			}
			return null;
		}

		@Override
		public String getPrefix(String namespaceURI) {
			var inv = namespaces.inverseBidiMap();
			if (inv.containsKey(namespaceURI)) {
				return inv.get(namespaceURI);
			}
			return null;
		}

		@Override
		public Iterator<String> getPrefixes(String namespaceURI) {
			ArrayList<String> prefixes = new ArrayList<String>();
			prefixes.add(getPrefix(namespaceURI));
			return prefixes.iterator();
		}
	}
	
	public BidiMapNamespaceContextBuilder(Map<String, String> ns) {
		namespaces = new DualHashBidiMap<String, String>(ns);
	}
	
	public BidiMapNamespaceContextBuilder() {
		namespaces = new DualHashBidiMap<String, String>();
	}
	
	public void put(String prefix, String namespaceURI) {
		namespaces.put(prefix, namespaceURI);
	}
	
	public NamespaceContext buildContext() {
		return new BidiMapNamespaceContext(namespaces);
	}
}
