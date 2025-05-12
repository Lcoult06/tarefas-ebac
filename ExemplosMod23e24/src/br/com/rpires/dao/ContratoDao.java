package br.com.rpires.dao;

/**
 * @author rodrigo.pires
 */
public class ContratoDao implements IContratoDao {

    @Override
    public void salvar() {
        throw new UnsupportedOperationException("Não funciona com o banco");
    }
    
    @Override
    public void buscar() {
        throw new UnsupportedOperationException("Operação 'buscar' não pode ser realizada sem conexão com o banco.");
    }
    
    @Override
    public void excluir() {
        throw new UnsupportedOperationException("Operação 'excluir' não pode ser realizada sem conexão com o banco.");
    }
    
    @Override
    public void atualizar() {
        throw new UnsupportedOperationException("Operação 'atualizar' não pode ser realizada sem conexão com o banco.");
    }
}
