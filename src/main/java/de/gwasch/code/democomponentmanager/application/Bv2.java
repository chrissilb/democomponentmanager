package de.gwasch.code.democomponentmanager.application;

import de.gwasch.code.escframework.node.IComponent;

public class Bv2 implements IComponent {
	
	public boolean activate() {
		System.out.println("B active");
		return true;
	}

}
