/**
 * 
 */
package br.com.lcoutinho;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import br.com.lcoutinho.dao.ClienteDAOMock;
import br.com.lcoutinho.dao.IClienteDAO;
import br.com.lcoutinho.domain.Cliente;
import br.com.lcoutinho.exceptions.TipoChaveNaoEncontradaException;

/**
 *  @author leonardo.coutinho
 */
public class ClienteDAOTest {
	
	private IClienteDAO clienteDao;
	
	private Cliente cliente;
	
	public ClienteDAOTest() {
		clienteDao = new ClienteDAOMock();
	}
	
	@Before
	public void init() throws TipoChaveNaoEncontradaException {
		
		cliente = new Cliente();
		cliente.setCpf(12312312312L);
		cliente.setNome("Leonardo");
		cliente.setCidade("Juiz de Fora");
		cliente.setEnd("End");
		cliente.setEstado("MG");
		cliente.setNumero(10);
		cliente.setTel(1199999999L);
		
		clienteDao.cadastrar(cliente);
	}
	
	
	@Test
	public void pesquisarCliente() {
		Cliente clienteConsultado = clienteDao.consultar(cliente.getCpf());
		
		Assert.assertNotNull(clienteConsultado);	
		
	}
	
	@Test
	public void salvarCliente() throws TipoChaveNaoEncontradaException {
		Boolean retorno = clienteDao.cadastrar(cliente);
		
		Assert.assertTrue(retorno);
	}

	@Test
	public void excluirCliente() {
		 clienteDao.excluir(cliente.getCpf());
		
	}
	
	@Test
	public void alterarCliente() throws TipoChaveNaoEncontradaException {
		cliente.setNome("Leonardo Coutinho");
		clienteDao.alterar(cliente);
		 
		 Assert.assertEquals("Leonardo Coutinho", cliente.getNome());
		
	}
}
