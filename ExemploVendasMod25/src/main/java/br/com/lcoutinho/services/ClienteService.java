/**
 * 
 */
package br.com.lcoutinho.services;



import br.com.lcoutinho.dao.IClienteDAO;
import br.com.lcoutinho.domain.Cliente;
import br.com.lcoutinho.exceptions.TipoChaveNaoEncontradaException;

/**
 * @author leonardo.coutinho
 *
 */
public class ClienteService  implements IClienteService {
	
	private IClienteDAO clienteDAO;
	
	public ClienteService(IClienteDAO clienteDAO) {
		this.clienteDAO = clienteDAO;
	}

	@Override
	public Boolean salvar(Cliente cliente) throws TipoChaveNaoEncontradaException {
		return clienteDAO.cadastrar(cliente);
	}

	@Override
	public Cliente buscarporCPF(Long cpf) {
		return clienteDAO.consultar(cpf);
	}

	@Override
	public void excluir(Long cpf) {
		clienteDAO.excluir(cpf);
		
	}

	@Override
	public void alterar(Cliente cliente) throws TipoChaveNaoEncontradaException {
		clienteDAO.alterar(cliente);
		
	}



}
