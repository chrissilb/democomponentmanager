package de.gwasch.code.democomponentmanager.application;

import de.gwasch.code.escframework.node.IComponent;

public class A implements IComponent {
	
	public boolean activate() {
		System.out.println("A active");
		return true;
	}
}
