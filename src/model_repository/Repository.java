package model_repository;

import java.util.ArrayList;
import java.util.List;


public interface Repository {
	
	private static List<Produto_Model> listaProdutos = new ArrayList<>();
	
	// Métodos
	public void cadastrarProduto() {
		listaProdutos.add(this);
		System.out.println("Produto '" + getNome() + "Cadastrado com sucesso!");

	}

	// mostra os produtos na lista
	public void listarProdutos() {
		


	}

	// atualiza carateristicas as atribuições como por exemplo o valor do produto
	public void atualizarProduto() {

	 }


	public void deletarProduto() {
		listaProdutos.remove(this);
        System.out.println("Produto '" + getNome() + "' removido do sistema.");
		

	}

}
