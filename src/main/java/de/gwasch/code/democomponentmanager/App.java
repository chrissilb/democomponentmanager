package de.gwasch.code.democomponentmanager;


import java.io.IOException;

import org.jdom2.JDOMException;

import de.gwasch.code.escframework.node.LifecycleState;
import de.gwasch.code.escframework.node.NodeManager;
import de.gwasch.code.escframework.node.Server;
import de.gwasch.code.escframework.states.utils.MaskPool;

public class App {
    public static void main(String[] args) throws JDOMException, IOException {
    	
 
    	    	
    	MaskPool.getInstance().addMaskPair(LifecycleState.class, LifecycleState.Active);

    	NodeManager nm = NodeManager.getInstance();
    	nm.loadConfig();
    	nm.resolveDependencies();
    	nm.doAutostart();
    	   	
    	int port = nm.getNode().getPort();
    	
    	if (args.length > 0) {
    		try {
    			port = Integer.parseInt(args[0]);
    		}
    		catch (NumberFormatException ex) {
    			throw new IllegalArgumentException("Illegal Port value: " + args[0]);
    		}
    	}
    	
    	Server server = new Server(port);
    	server.start();
    	
    	server.main();
    }
}
