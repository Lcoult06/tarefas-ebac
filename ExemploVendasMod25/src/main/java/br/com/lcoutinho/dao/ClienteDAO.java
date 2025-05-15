/**
 * 
 */
package br.com.lcoutinho.dao;

import br.com.lcoutinho.domain.Cliente;
import br.com.lcoutinho.reflections.anotacao.cadastro.dao.generic.GenericDAO;

/**
 * @author leonardo.coutinho
 *
 */
public class ClienteDAO extends GenericDAO<Cliente>  implements IClienteDAO {
	
	public ClienteDAO() {
		super();
	}

	@Override
	public Class<Cliente> getTipoClasse() {
		// TODO Auto-generated method stub
		return Cliente.class;
	}

	@Override
	public void atualiarDados(Cliente entity, Cliente entityCadastrado) {
		// TODO Auto-generated method stub
		
	}

//	@Override
//	public Boolean salvar(Cliente cliente) {
//		// TODO Auto-generated method stub
//		return true;
//	}
//
//	@Override
//	public Cliente buscarporCPF(Long cpf) {
//		// TODO Auto-generated method stub
//		return null;
//	}
//
//	@Override
//	public void excluir(Long cpf) {
//		// TODO Auto-generated method stub
//		
//	}
//
//	@Override
//	public void alterar(Cliente cliente) {
//		// TODO Auto-generated method stub
//		
//	}


}
