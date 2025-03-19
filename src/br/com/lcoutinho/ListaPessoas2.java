package br.com.lcoutinho;

import java.util.*;

public class ListaPessoas2 {

    static class Pessoa {
        String nome;
        String sexo;
        Pessoa(String nome, String sexo) {
            this.nome = nome;
            this.sexo = sexo;
        }
    }

    public static void main(String[] args) {
 
        List<String> pessoasStrings = new ArrayList<>();
        pessoasStrings.add("Ana,Feminino");
        pessoasStrings.add("Carlos,Masculino");
        pessoasStrings.add("Maria,Feminino");
        pessoasStrings.add("João,Masculino");
        pessoasStrings.add("Luana,Feminino");
        pessoasStrings.add("Roberto,Masculino");

        List<String> feminino = new ArrayList<>();
        List<String> masculino = new ArrayList<>();

    
        for (String pessoaStr : pessoasStrings) {
            String[] dados = pessoaStr.split(","); 
            String nome = dados[0];
            String sexo = dados[1];

           
            if (sexo.equalsIgnoreCase("Feminino")) {
                feminino.add(nome);
            } else if (sexo.equalsIgnoreCase("Masculino")) {
                masculino.add(nome);
            }
        }

      
        System.out.println("Grupo Feminino: " + String.join(", ", feminino));
        System.out.println("Grupo Masculino: " + String.join(", ", masculino));
    }
}
