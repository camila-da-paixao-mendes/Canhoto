package br.com.camila.canhoto;

import br.com.camila.canhoto.model.Auditorium;
import br.com.camila.canhoto.model.AuditoriumType;
import br.com.camila.canhoto.model.Cinema;
import br.com.camila.canhoto.model.Movie;
import br.com.camila.canhoto.repository.InMemoryAuditoriumRepository;
import br.com.camila.canhoto.repository.InMemoryCinemaRepository;
import br.com.camila.canhoto.repository.InMemoryMovieRepository;
import br.com.camila.canhoto.repository.InMemoryUserRepository;
import br.com.camila.canhoto.service.AuditoriumService;
import br.com.camila.canhoto.service.CinemaService;
import br.com.camila.canhoto.service.MovieService;
import br.com.camila.canhoto.service.UserService;

import java.util.Scanner;
import java.util.Set;

public class Main {
    private static void seedCinemas(CinemaService cinemaService, AuditoriumService auditoriumService) {
        Cinema cinemateca = cinemaService.register("Cinemateca do MAM", "Av. Infante Dom Henrique, 85", "Rio de Janeiro", -22.9137, -43.1715);
        auditoriumService.register("Auditório Cosme Alves Netto", cinemateca, Set.of());

        Cinema cinesystem = cinemaService.register("Cinesystem Botafogo", "Praia de Botafogo, 316", "Rio de Janeiro", -22.9475, -43.1830);
        auditoriumService.register("Sala 1", cinesystem, Set.of());
        auditoriumService.register("Sala 2", cinesystem, Set.of());
        auditoriumService.register("Sala 3", cinesystem, Set.of());
        auditoriumService.register("Sala 4", cinesystem, Set.of());
        auditoriumService.register("Sala 5", cinesystem, Set.of());
        auditoriumService.register("Sala 6", cinesystem, Set.of());

        Cinema plaza = cinemaService.register("Cinemark Plaza Shopping Niterói", "Rua Quinze de Novembro, 8", "Niterói", -22.8955, -43.1240);
        auditoriumService.register("Sala 1", plaza, Set.of());
        auditoriumService.register("Sala 2", plaza, Set.of());
        auditoriumService.register("Sala 3", plaza, Set.of());
        auditoriumService.register("Sala 4", plaza, Set.of());
        auditoriumService.register("Sala 5", plaza, Set.of(AuditoriumType.XD));
        auditoriumService.register("Sala 6", plaza, Set.of());
        auditoriumService.register("Sala 7", plaza, Set.of());
        auditoriumService.register("Sala 8", plaza, Set.of());
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean running = true;
        UserService userService = new UserService(new InMemoryUserRepository());
        CinemaService cinemaService = new CinemaService(new InMemoryCinemaRepository());
        AuditoriumService auditoriumService = new AuditoriumService(new InMemoryAuditoriumRepository());
        seedCinemas(cinemaService, auditoriumService);
        MovieService movieService = new MovieService(new InMemoryMovieRepository());

        while (running) {
            System.out.println("=== Canhoto ===");
            System.out.println("Digite uma opção para prosseguir: \n [1] Cadastrar Usuário \n [2] Listar cinemas \n [3] Cadastrar filme \n [4] Listar filmes \n [0] Sair");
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
                case "2" -> {
                    for (Cinema cinema : cinemaService.listAll()) {
                        System.out.println(cinema.getName() + " (" + cinema.getCity() + ")");
                        for (Auditorium auditorium : auditoriumService.listByCinema(cinema)) {
                            System.out.println("- " + auditorium.getName() + ": " + (auditorium.getTypes().isEmpty() ? "Comum" : auditorium.getTypes()));
                        }
                    }
                }
                case "3" -> {
                    System.out.println("Qual o título do filme?");
                    String title = input.nextLine();
                    System.out.println("Qual o ano do filme?");
                    String yearText = input.nextLine().trim();
                    try {
                        int year = Integer.parseInt(yearText);
                        movieService.register(title, year);
                        System.out.println("Filme cadastrado!");
                    } catch (NumberFormatException e) {
                        System.out.println("O ano precisa ser um número, como 2021.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case "4" -> {
                    if (movieService.listAll().isEmpty()) {
                        System.out.println("Nenhum filme cadastrado ainda.");
                    }
                    for (Movie movie : movieService.listAll()) {
                        System.out.println("- " + movie.getTitle() + " (" + movie.getYear() + ")");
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
