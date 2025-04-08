package br.com.lcoutinho;

public class CarroSuv extends Carro {
    private int capacidadeCarga;

    
    public CarroSuv(String marca, String modelo, int capacidadeCarga) {
        super(modelo, marca);  
        this.capacidadeCarga = capacidadeCarga;
    }

    
    @Override
    public void exibirDetalhes() {
        System.out.println("Carro SUV - Capacidade de Carga: " + capacidadeCarga + " kg");
    }

    
    @Override
    public String toString() {
        return super.toString() + ", Capacidade de Carga: " + capacidadeCarga + " kg";
    }
}
