package br.com.lcoutinho;

import java.util.ArrayList;

import java.util.List;

public class Demo {

	public static void main(String[] args) {
		List<Carro> carros = new ArrayList<>();
		carros.add(new CarroEsportivo("Ferrari", "F8", 340));
        carros.add(new CarroSuv("Toyota", "SW4", 575));
        
        imprimirCarros(carros);
	}
	
	public static void imprimirCarros(List<? extends Carro> lista) {
        for (Carro carro : lista) {
            System.out.println(carro);  
            carro.exibirDetalhes();     
            System.out.println("---------------");
        }
    }
}
