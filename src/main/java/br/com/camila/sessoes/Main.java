package br.com.camila.sessoes;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        boolean rodando = true;

        while (rodando) {
            System.out.println("=== Canhoto ===");
            System.out.println("Digite uma opção para prosseguir: \n [1] \n [0] Sair");
            String opcao = entrada.nextLine().trim();

            switch (opcao) {
                case "0" -> rodando = false;
                default -> System.out.println("Opção inválida");
            }
        }
        entrada.close();
        System.out.println("Até a próxima");


    }


}
