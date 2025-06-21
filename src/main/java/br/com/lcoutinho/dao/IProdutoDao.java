package br.com.lcoutinho.dao;

import java.util.List;
import br.com.lcoutinho.domain.Produto;

public interface IProdutoDao {
	
    public Produto cadastrar(Produto produto);
    public void excluir(Produto produto);
    public List<Produto> buscarTodos();
}

