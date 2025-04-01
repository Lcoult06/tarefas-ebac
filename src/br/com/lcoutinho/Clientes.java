package br.com.lcoutinho;

public class Clientes {

	    private FactoryCar factory;

	    public Clientes(FactoryCar factory) {
	        this.factory = factory; 
	    }

	    public void driveSUV() {
	        Car suv = factory.createSUV(); 
	        suv.drive(); 
	        suv.fuel();
	    }

	    public void driveSedan() {
	        Car sedan = factory.createSedan(); 
	        sedan.drive(); 
	        sedan.fuel();
	    }
	}

