package br.com.lcoutinho;

public class Demo {
	
	 public static void main(String[] args) {
	        
	        FactoryCar factoryA = new FactoryA();
	        Clientes clientA = new Clientes(factoryA);
	        clientA.driveSUV();
	        clientA.driveSedan();

	   
	        FactoryCar factoryB = new FactoryB();
	        Clientes clientB = new Clientes(factoryB);
	        clientB.driveSUV();
	        clientB.driveSedan();
	    }
}
