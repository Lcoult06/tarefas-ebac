package br.com.lcoutinho.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import br.com.lcoutinho.dao.jdbc.ConnectionFactory;
import br.com.lcoutinho.domain.Cliente;
import br.com.lcoutinho.domain.Produto;

public class ProdutoDAO implements IProdutoDAO {
	 
	@Override
	public Integer cadastrar(Produto produto) throws Exception {
	    Connection connection = null;
	    PreparedStatement stm = null;
	    try {
	        connection = ConnectionFactory.getConnection();
	        String sql = "INSERT INTO TB_PRODUTO_2 (ID, CODIGO, NOME) VALUES (nextval('SQ_PRODUTO_2'),?,?)";
	        stm = connection.prepareStatement(sql);
	        stm.setString(1, produto.getCodigo());
	        stm.setString(2, produto.getNome());
	        return stm.executeUpdate();
	    } catch(Exception e) {
	        throw e;
	    } finally {
	        if (stm != null && !stm.isClosed()) {
	            stm.close();
	        }
	        if (connection != null && !connection.isClosed()) {
	            connection.close();
	        }
	    }
	}
	
	
	@Override
	public Produto consultar(String codigo) throws Exception {
	    Connection connection = null;
	    PreparedStatement stm = null;
	    ResultSet rs = null;
	    Produto produto = null;
	    try {
	        connection = ConnectionFactory.getConnection();
	        String sql = "SELECT * FROM TB_PRODUTO_2 WHERE CODIGO = ?";
	        stm = connection.prepareStatement(sql);
	        stm.setString(1, codigo);
	        rs = stm.executeQuery();
	        if (rs.next()) {
	            produto = new Produto();
	            produto.setId(rs.getLong("id"));
	            produto.setCodigo(rs.getString("codigo"));
	            produto.setNome(rs.getString("nome"));
	        }
	        return produto;
	    } catch(Exception e) {
	        throw e;
	    } finally {
	        if (rs != null && !rs.isClosed()) {
	            rs.close();
	        }
	        if (stm != null && !stm.isClosed()) {
	            stm.close();
	        }
	        if (connection != null && !connection.isClosed()) {
	            connection.close();
	        }
	    }
	}
	
	
	@Override
	public Integer excluir(Produto produto) throws Exception {
	    Connection connection = null;
	    PreparedStatement stm = null;
	    try {
	        connection = ConnectionFactory.getConnection();
	        String sql = "DELETE FROM TB_PRODUTO_2 WHERE CODIGO = ?";
	        stm = connection.prepareStatement(sql);
	        stm.setString(1, produto.getCodigo());
	        return stm.executeUpdate();
	    } catch(Exception e) {
	        throw e;
	    } finally {
	        if (stm != null && !stm.isClosed()) {
	            stm.close();
	        }
	        if (connection != null && !connection.isClosed()) {
	            connection.close();
	        }
	    }
	}


}
