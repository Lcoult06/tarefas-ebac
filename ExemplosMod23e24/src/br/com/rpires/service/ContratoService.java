package br.com.rpires.service;

import br.com.rpires.dao.IContratoDao;

/**
 * @author rodrigo.pires
 */
public class ContratoService implements IContratoService {

    private IContratoDao contratoDao;

    public ContratoService(IContratoDao dao) {
        this.contratoDao = dao;
    }

    @Override
    public String salvar() {
        contratoDao.salvar();
        return "Sucesso";
    }
    
    @Override
    public String buscar() {
        contratoDao.salvar();
        return "Sucesso";
    }
    
    @Override
    public String excluir() {
        contratoDao.salvar();
        return "Sucesso";
    }
    
    @Override
    public String atualizar() {
        contratoDao.salvar();
        return "Sucesso";
    }
}
