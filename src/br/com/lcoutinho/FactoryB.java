package br.com.lcoutinho;

public class FactoryB extends FactoryCar {

	 @Override
	    public Car createSUV() {
	        return new SUV_B();
	    }

	    @Override
	    public Car createSedan() {
	        return new Sedan_B();
	    }

}
