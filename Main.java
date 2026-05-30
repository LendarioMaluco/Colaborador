package Trabalho;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            ArrayList<Colaborador> listaColaboradores = new ArrayList<>();
            int opcao;
            
            do {
                System.out.println("\n=== Menu ===");
                System.out.println("1 - Cadastrar Funcionário Padrão");
                System.out.println("2 - Cadastrar Funcionário Comissionado");
                System.out.println("3 - Cadastrar Funcionário Produção");
                System.out.println("4 - Gerar Folha de Pagamento");
                System.out.println("0 - Sair do Programa");
                System.out.print("Digite a sua opção: ");
                
                opcao = scanner.nextInt();
                scanner.nextLine(); 
                
                switch (opcao) {
                    case 1 -> {
                        System.out.println("\n--- 1. Cadastrar Padrão ---");
                        System.out.print("Nome: ");
                        String nome1 = scanner.nextLine();
                        System.out.print("Matrícula: ");
                        int mat1 = scanner.nextInt();
                        
                       
                        listaColaboradores.add(new Colaborador(1, nome1, mat1, 0, 0, 0, 0));
                        System.out.println("✅ Sucesso!");
                    }
                        
                    case 2 -> {
                        System.out.println("\n--- 2. Cadastrar Comissionado ---");
                        System.out.print("Nome: ");
                        String nome2 = scanner.nextLine();
                        System.out.print("Matrícula: ");
                        int mat2 = scanner.nextInt();
                        System.out.print("Informe valor das vendas: ");
                        double vendas = scanner.nextDouble();
                        System.out.print("Informe comissão percentual: ");
                        double comissao = scanner.nextDouble();
                        
                        listaColaboradores.add(new Colaborador(2, nome2, mat2, vendas, comissao, 0, 0));
                        System.out.println("✅ Sucesso!");
                    }
                        
                    case 3 -> {
                        System.out.println("\n--- 3. Cadastrar Produção ---");
                        System.out.print("Nome: ");
                        String nome3 = scanner.nextLine();
                        System.out.print("Matrícula: ");
                        int mat3 = scanner.nextInt();
                        System.out.print("Informe qtde de peças: ");
                        int pecas = scanner.nextInt();
                        System.out.print("Informe valor da peça: ");
                        double valorPeca = scanner.nextDouble();
                        
                        listaColaboradores.add(new Colaborador(3, nome3, mat3, 0, 0, pecas, valorPeca));
                        System.out.println("✅ Sucesso!");
                    }
                        
                    case 4 -> {
                        System.out.println("\n--- 4. Folha de Pagamento ---");
                        System.out.println("Total de pessoas cadastradas: " + listaColaboradores.size() + "\n");
                        
                        for (int i = 0; i < listaColaboradores.size(); i++) {
                            Colaborador colab = listaColaboradores.get(i);
                            colab.exibirFolha();
                            System.out.println("-------------------------");
                        }
                    }
                        
                    case 0 -> System.out.println("\nEncerrando o processamento...");
                        
                    default -> System.out.println("\nOpção inválida! Tente novamente.");
                }
            } while (opcao != 0);
        }
    }
}