/**
 * 
 */
package br.com.lcoutinho.services;

import br.com.lcoutinho.domain.Cliente;
import br.com.lcoutinho.exceptions.TipoChaveNaoEncontradaException;



/**
 * @author leonardo.coutinho
 *
 */
public interface IClienteService {

	Boolean salvar(Cliente cliente) throws TipoChaveNaoEncontradaException;

	Cliente buscarporCPF(Long cpf);

	void excluir(Long cpf);

	void alterar(Cliente cliente) throws TipoChaveNaoEncontradaException;

}
