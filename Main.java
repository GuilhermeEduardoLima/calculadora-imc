import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SistemaIMC sistema = new SistemaIMC();
        int opcao = -1;

        System.out.println("=======================================");
        System.out.println("  BEM-VINDO À CALCULADORA DE IMC OO ");
        System.out.println("=======================================");

        while (opcao != 0) {
            try {
                System.out.println("\n--- MENU PRINCIPAL ---");
                System.out.println("1. Cadastrar e Calcular IMC (Pessoa Comum)");
                System.out.println("2. Cadastrar e Calcular IMC (Atleta)");
                System.out.println("3. Exibir Histórico de Cálculos");
                System.out.println("0. Sair do Sistema");
                System.out.print("Escolha uma opção: ");
                
                opcao = Integer.parseInt(scanner.nextLine());

                if (opcao == 1 || opcao == 2) {
                    System.out.print("Digite o nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Digite a idade: ");
                    int idade = Integer.parseInt(scanner.nextLine());

                    System.out.print("Digite o peso (kg) - Ex: 70.5: ");
                    double peso = Double.parseDouble(scanner.nextLine());

                    System.out.print("Digite a altura (m) - Ex: 1.75: ");
                    double altura = Double.parseDouble(scanner.nextLine());

                    if (opcao == 1) {
                        Pessoa p = new Pessoa(nome, idade, 1.0, altura);
                        p.setPeso(peso);
                        sistema.processar(p);
                    } else {
                        System.out.print("Digite a modalidade esportiva: ");
                        String modalidade = scanner.nextLine();
                        Atleta a = new Atleta(nome, idade, 1.0, altura, modalidade);
                        a.setPeso(peso);
                        sistema.processar(a);
                    }

                } else if (opcao == 3) {
                    sistema.exibirHistorico();
                } else if (opcao == 0) {
                    System.out.println("\nSistema encerrado. Até logo!");
                } else {
                    System.out.println("\n[Erro] Opção inválida! Escolha um número do menu.");
                }

            } catch (NumberFormatException e) {
                System.out.println("\n[Erro Entrada] Por favor, digite apenas números válidos.");
            } catch (IllegalArgumentException e) {
                System.out.println("\n[Erro Validação] " + e.getMessage());
            }
        }
        scanner.close();
    }
}