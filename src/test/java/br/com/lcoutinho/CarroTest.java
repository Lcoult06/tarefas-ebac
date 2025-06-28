package br.com.lcoutinho;

import static org.junit.Assert.*;

import java.util.List;

import org.junit.Test;

import br.com.lcoutinho.dao.CarroDao;
import br.com.lcoutinho.dao.ICarroDao;
import br.com.lcoutinho.domain.Acessorio;
import br.com.lcoutinho.domain.Carro;
import br.com.lcoutinho.domain.Marca;

public class CarroTest {

    private ICarroDao carroDao = new CarroDao();

    @Test
    public void testCadastrarEBuscar() {
        Marca marca = new Marca();
        marca.setCodigo("M01");
        marca.setNome("Marca Teste");

        Acessorio a1 = new Acessorio();
        a1.setNome("Ar Condicionado");

        Acessorio a2 = new Acessorio();
        a2.setNome("Vidro Elétrico");

        Carro carro = new Carro();
        carro.setCodigo("C01");
        carro.setModelo("Modelo Teste");
        carro.setMarca(marca);
        carro.addAcessorio(a1);
        carro.addAcessorio(a2);

        carroDao.cadastrar(carro);

        Carro carroBuscado = carroDao.buscarPorCodigo("C01");
        assertNotNull(carroBuscado);
        assertEquals("C01", carroBuscado.getCodigo());
        assertEquals("Marca Teste", carroBuscado.getMarca().getNome());
        assertEquals(2, carroBuscado.getAcessorios().size());

        List<Carro> carrosPorMarca = carroDao.buscarPorMarca("M01");
        assertFalse(carrosPorMarca.isEmpty());

        List<Carro> carrosPorAcessorio = carroDao.buscarPorAcessorio("Ar Condicionado");
        assertFalse(carrosPorAcessorio.isEmpty());
    }
}
