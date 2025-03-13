package br.com.lcoutinho;

import java.util.Scanner;

public class MediaNotas {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		  System.out.println("Digite sua nota 1: ");
		     int nota1 = s.nextInt();
		     System.out.println("Digite sua nota 2: ");
		     int nota2 = s.nextInt();
		     System.out.println("Digite sua nota 3: ");
		     int nota3= s.nextInt();
		     System.out.println("Digite sua nota 4: ");
		     int nota4= s.nextInt();
		     
		     int media = (nota1 + nota2 + nota3 + nota4) / 4;
		     System.out.println("Sua média é:" + media);
		       
		        String mediaResultado = getMedia(media);
		 
		        System.out.println(mediaResultado);
	}

	private static String getMedia(int media) {
		 if (media >= 7) {
			 return "Aprovado";
	        } else if (media >= 5) {
	        	 return "Recuperacao";
	        } else {
	            return "Reprovado";
	        }
	
	}

}
