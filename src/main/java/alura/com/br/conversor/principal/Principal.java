package alura.com.br.conversor.principal;

import alura.com.br.conversor.model.Moeda;
import alura.com.br.conversor.service.ConversorMoeda;

import java.util.Scanner;

public class Principal {

    private Scanner scanner = new Scanner(System.in);
    private ConversorMoeda conversorMoeda = new ConversorMoeda();

    public void exibirMenu() {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("""
                    ************************************
                    *   Bem-vindo ao Conversor de Moedas!   *
                    ************************************
                    
                    Escolha uma opção:
                    
                    1) Dólar (USD) => Real Brasileiro (BRL)
                    2) Real Brasileiro (BRL) => Dólar (USD)
                    3) Dólar (USD) => Euro (EUR)
                    4) Euro (EUR) => Dólar (USD)
                    5) Dólar (USD) => Peso Argentino (ARS)
                    6) Peso Argentino (ARS) => Dólar (USD)
                    7) Outras moedas
                    
                    0) Sair
                    """);

            System.out.print("Opção: ");
            opcao = scanner.nextInt();

            if (opcao == 0) {
                System.out.println("Encerrando o conversor. Até logo!");
                break;
            }

            String origem;
            String destino;

            switch (opcao) {
                case 1 -> { origem = "USD"; destino = "BRL"; }
                case 2 -> { origem = "BRL"; destino = "USD"; }
                case 3 -> { origem = "USD"; destino = "EUR"; }
                case 4 -> { origem = "EUR"; destino = "USD"; }
                case 5 -> { origem = "USD"; destino = "ARS"; }
                case 6 -> { origem = "ARS"; destino = "USD"; }
                case 7 -> {
                    System.out.print("Digite o código da moeda de origem (ex: USD): ");
                    origem = scanner.next().toUpperCase();
                    System.out.print("Digite o código da moeda de destino (ex: BRL): ");
                    destino = scanner.next().toUpperCase();
                }
                default -> {
                    System.out.println("Opção inválida! Tente novamente.");
                    continue;
                }
            }

            System.out.print("Digite o valor a converter: ");
            double valor = scanner.nextDouble();

            Moeda moeda = conversorMoeda.consultarConversao(origem, destino);
            double resultado = valor * moeda.conversion_rate();

            System.out.printf("%n%.2f %s = %.2f %s (taxa: %.4f)%n%n",
                    valor, moeda.base_code(), resultado, moeda.target_code(), moeda.conversion_rate());
        }

        scanner.close();
    }
}