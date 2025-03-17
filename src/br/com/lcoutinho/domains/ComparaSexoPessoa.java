package br.com.lcoutinho.domains;

import java.util.Comparator;

public class ComparaSexoPessoa implements Comparator<Pessoa> {

	@Override
	public int compare(Pessoa o1, Pessoa o2) {
		return o1.getSexo().compareTo(o2.getSexo());
	}

}
