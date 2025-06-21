package br.com.lcoutinho;

import static org.junit.Assert.assertNotNull;

import org.junit.AfterClass;
import org.junit.Test;

import br.com.lcoutinho.dao.ProdutoDao;
import br.com.lcoutinho.dao.IProdutoDao;
import br.com.lcoutinho.domain.Produto;

public class ProdutoTest {

    private IProdutoDao produtoDao = new ProdutoDao();

    @Test
    public void cadastrar() {
        Produto produto = new Produto();
        produto.setCodigo("P123");
        produto.setNome("Notebook");
        produto.setDescricao("Notebook Dell i7");
        produto.setValor(4500L);
        produto.setCategoria("Informática");

        produto = produtoDao.cadastrar(produto);

        assertNotNull(produto);
        assertNotNull(produto.getId());
    }

    @AfterClass
    public static void fecharRecursos() {
        ProdutoDao.closeFactory();
    }
}
