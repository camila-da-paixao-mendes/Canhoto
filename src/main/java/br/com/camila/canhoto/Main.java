package br.com.camila.canhoto;

import br.com.camila.canhoto.repository.InMemoryUserRepository;
import br.com.camila.canhoto.service.UserService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean running = true;
        UserService userService = new UserService(new InMemoryUserRepository());

        while (running) {
            System.out.println("=== Canhoto ===");
            System.out.println("Digite uma opção para prosseguir: \n [1] Cadastrar Usuário \n [0] Sair");
            String option = input.nextLine().trim();

            switch (option) {
                case "0" -> {
                    running = false;
                }
                case "1" -> {
                    System.out.println("Qual o nome do usuário?");
                    String name = input.nextLine();
                    try {
                        userService.register(name);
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
        input.close();
        System.out.println("Até a próxima");
    }
}
