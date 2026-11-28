package de.gwasch.code.democomponentmanager.application;

import de.gwasch.code.escframework.node.IComponent;

public class C implements IComponent {
	
	public boolean activate() {
		System.out.println("C active");
		return true;
	}

}
