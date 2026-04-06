package app;

import java.util.Scanner;
import model.Produto;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Produto produto = new Produto();
        int opcao;

        do {
            System.out.println("\nMENU");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Mostrar produto");
            System.out.println("3 - Adicionar quantidade");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Código: ");
                    int codigo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Preço: ");
                    double preco = sc.nextDouble();

                    System.out.print("Quantidade: ");
                    int quantidade = sc.nextInt();

                    produto = new Produto(codigo, nome, preco, quantidade);
                    System.out.println("Produto cadastrado com sucesso.");
                    break;

                case 2:
                    System.out.println("\nDados do produto:");
                    System.out.println(produto);
                    break;

                case 3:
                    System.out.print("Digite a quantidade para adicionar: ");
                    int valor = sc.nextInt();
                    produto.adicionarQuantidade(valor);
                    System.out.println("Quantidade atualizada.");
                    break;

                case 0:
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        sc.close();
    }
}