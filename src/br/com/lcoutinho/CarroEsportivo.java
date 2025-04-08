package br.com.lcoutinho;

public class CarroEsportivo extends Carro {
	
	private int velocidadeMaxima;
	
	public CarroEsportivo(String marca, String modelo, int velocidadeMaxima) {
        super(modelo, marca);
        this.velocidadeMaxima = velocidadeMaxima;
    }

	@Override
    public void exibirDetalhes() {
        System.out.println("Carro Esportivo - Velocidade Máxima: " + velocidadeMaxima + " km/h");
    }

 
    @Override
    public String toString() {
        return super.toString() + ", Velocidade Máxima: " + velocidadeMaxima + " km/h";
    }
}
