package projeto_final_bloco_01;

import java.util.Scanner;

public class Menu {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);

		int opcao;


			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("                Loja do Paulo                        ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("            1 - Cadastrar Produto                    ");
			System.out.println("            2 - Listar Produtos                      ");
			System.out.println("            3 - Atualizar Produto                    ");
			System.out.println("            4 - Deletar Produto                      ");
			System.out.println("            0 - Sair                                 ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("Por gentileza digite a opção desejada:               ");
			System.out.println("                                                     ");

			opcao = leia.nextInt();

			if (opcao == 0) {
				System.out.println("\nLoja do Paulo - Obrigado pela preferencia! Até Breve!");
				sobre();
				leia.close();
				System.exit(0);

			}

			switch (opcao) {
			case 1:
				System.out.println("Cadastrar Produto\n\n");
				break;

			case 2:
				System.out.println("Listar Produtos\n\n");
				break;

			case 3:
				System.out.println("Atualizar Produto\n\n");

				break;

			case 4:
				System.out.println("Deletar Produto\n\n");

				break;
			default:
				System.out.println("Opção Invalida, Tente novamente!\n");
				break;

			}
		

	}

	public static void sobre() {
		System.out.println("\n*********************************************************");
		System.out.println("Projeto Desenvolvido por: Paulo Gustavo Brito");
		System.out.println("Generation Brasil - paulogsbrito@gmail.com");
		System.out.println("https://github.com/Paulogsbrito");
		System.out.println("***********************************************************");
	}

}
