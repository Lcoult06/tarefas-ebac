package br.com.lcoutinho;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import br.com.lcoutinho.domains.ComparaSexoPessoa;
import br.com.lcoutinho.domains.Pessoa;


public class Grupos {
	
	public static void main(String args[]) {
		exemploListaSimplesOrdenadaComparatorPessoa();
	}
	
    private static void exemploListaSimplesOrdenadaComparatorPessoa() {
    
        List<Pessoa> lista = new ArrayList<Pessoa>();
        
        Pessoa a = new Pessoa("Mariana Silva", "Feminino");
        Pessoa b = new Pessoa("Antonio Souza", "Masculino");
        Pessoa c = new Pessoa("Pedro Lima", "Masculino");
        Pessoa d = new Pessoa("Lucia Fontes", "Feminino");
        
        lista.add(a);
        lista.add(b);
        lista.add(c);
        lista.add(d);
        
        Collections.sort(lista);
        System.out.println("Lista com ordenação" + lista);

        ComparaSexoPessoa comparaSexo = new ComparaSexoPessoa();
        Collections.sort(lista, comparaSexo);
        System.out.println("Lista com ordenação por sexo" + lista);

        List<Pessoa> listaMasculino = new ArrayList<>();
        List<Pessoa> listaFeminino = new ArrayList<>();

        for (Pessoa pessoa : lista) {
            if (pessoa.getSexo().equals("Masculino")) {
                listaMasculino.add(pessoa);
            } else {
                listaFeminino.add(pessoa);
            }
        }
        
        System.out.println("Lista de pessoas do sexo Masculino:" + listaMasculino);
        System.out.println("Lista de pessoas do sexo Feminino:"  + listaFeminino);
    }
    

}


