/**
 * 
 */
package br.com.lcoutinho;

/**
 *  Classe que representa um funcionário dentro da empresa.
 */
public class Funcionario {
	
	 /**
     * Construtor da classe Funcionario.
     * 
     * @param nome    Nome do funcionário.
     * @param salario Salário do funcionário.
     */
	
	private String nome;
	
	private int salario;
	 
	 public String getNome() {
	        return nome;
	    }

	    public void setNome(String nome) {
	        this.nome = nome;
	    }

	 public int getSalario() {
	        return salario;
	    }

	    public void setSalario(int salario) {
	        this.salario = salario;
	    }
	    
	    
	    public void cadastrarFuncionario(String nome) {
	        setNome(nome);
	    }

	    public void imprimirNomeFuncionario() {
	        System.out.println(this.nome);
	    }
	    
	    
	    /**
	     * Aumenta o salário do funcionário por um percentual.
	     *
	     * @param percentual Percentual de aumento (exemplo: 10 para 10%).
	     */
	    public void aumentarSalario(int percentual) {
	        if (percentual > 0) {
	            this.salario += (this.salario * percentual / 100);
	        } else {
	            System.out.println("O percentual de aumento deve ser positivo!");
	        }
	    }

	}


