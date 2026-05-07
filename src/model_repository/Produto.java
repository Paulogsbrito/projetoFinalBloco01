package model_repository;

import java.math.BigDecimal;


public class Produto {

	
	private String nome;
	private String categoria;
	private int quantidade;
	private BigDecimal valor;


	public Produto(String nome,String categoria, int quantidade, BigDecimal valor) {
		this.nome = nome;
		this.categoria = categoria;
		this.quantidade = quantidade;
		this.valor = valor;

	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}

	public BigDecimal getValor() {
		return valor;
	}

	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}
	
	public String getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		this.categoria = categoria;
		
	}


}
