package br.com.lcoutinho;

public abstract class Carro {
	
	private String marca;
	
	private String modelo;
	
	
	public Carro(String modelo, String marca) {
		this.marca = marca;
		this.modelo = modelo;
	}
	


	@Override
    public String toString() {
		return "Carro marca: " + marca + ", modelo: " + modelo;
    }
	
	public abstract void exibirDetalhes();

}
