package br.com.camila.sessoes;

import br.com.camila.sessoes.repository.UsuarioRepositoryEmMemoria;
import br.com.camila.sessoes.service.UsuarioService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        boolean rodando = true;
        UsuarioService service = new UsuarioService(new UsuarioRepositoryEmMemoria());

        while (rodando) {
            System.out.println("=== Canhoto ===");
            System.out.println("Digite uma opção para prosseguir: \n [1] Cadastrar Usuário \n [0] Sair");
            String opcao = entrada.nextLine().trim();

            switch (opcao) {
                case "0" -> {
                    rodando = false;
                }
                case "1" -> {
                    System.out.println("Qual o nome do usuário?");
                    String nome = entrada.nextLine();
                    try {
                        service.cadastrar(nome);
                        System.out.println("Usuário cadastrado!");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
                default -> {
                    System.out.println("Opção inválida");
                }
            }
        }
        entrada.close();
        System.out.println("Até a próxima");


    }


}
