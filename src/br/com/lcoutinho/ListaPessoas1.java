package br.com.lcoutinho;

import java.util.Scanner;


public class ListaPessoas1 {
    
	public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        System.out.println("Digite os nomes separados por vírgula:");

        String resposta = s.nextLine();  
        String[] vetStr = resposta.split(",");
        String[] vet = convert(vetStr); 
        String aux;  

        for (int i = 0; i < vet.length; i++) {
            for (int j = 0; j < vet.length - 1; j++) {
               
                if (vet[j].compareTo(vet[j + 1]) > 0) {
                    aux = vet[j];
                    vet[j] = vet[j + 1];
                    vet[j + 1] = aux;
                }
            }
        }

        System.out.println("\nNomes organizados:");
        for (int i = 0; i < vet.length; i++) {
            System.out.print(vet[i] + ", ");
        }
    }

   
    private static String[] convert(String[] vetStr) {
        return vetStr;
    }
}
