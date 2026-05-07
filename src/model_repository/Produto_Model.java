package model_repository;


import java.math.BigDecimal;

//Classe extendida
public class Produto_Model extends Produto {
	
	public Produto_Model(String nome, String categoria, int quantidade, BigDecimal valor, String descricao) {
		super(nome, categoria, quantidade, valor);
		this.descricao = descricao;
	}
	
	private String descricao;
	
	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	
	}


	



