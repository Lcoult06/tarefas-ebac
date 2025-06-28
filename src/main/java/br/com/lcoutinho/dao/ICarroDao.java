package br.com.lcoutinho.dao;

import java.util.List;
import br.com.lcoutinho.domain.Carro;
import br.com.lcoutinho.domain.Marca;

public interface ICarroDao {

    Carro cadastrar(Carro carro);

    Carro buscarPorCodigo(String codigo);

    List<Carro> buscarPorMarca(String codigoMarca);

    List<Carro> buscarPorAcessorio(String nomeAcessorio);

    List<Carro> buscarPorMarcaCriteria(Marca marca);

    List<Carro> buscarPorAcessorioCriteria(String nomeAcessorio);

}
