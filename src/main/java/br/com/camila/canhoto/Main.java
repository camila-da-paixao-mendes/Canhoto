package br.com.camila.canhoto;

import br.com.camila.canhoto.model.Auditorium;
import br.com.camila.canhoto.model.AuditoriumType;
import br.com.camila.canhoto.model.Cinema;
import br.com.camila.canhoto.model.Entry;
import br.com.camila.canhoto.model.Movie;
import br.com.camila.canhoto.model.Screening;
import br.com.camila.canhoto.model.User;
import br.com.camila.canhoto.repository.InMemoryAuditoriumRepository;
import br.com.camila.canhoto.repository.InMemoryCinemaRepository;
import br.com.camila.canhoto.repository.InMemoryEntryRepository;
import br.com.camila.canhoto.repository.InMemoryMovieRepository;
import br.com.camila.canhoto.repository.InMemoryScreeningRepository;
import br.com.camila.canhoto.repository.InMemoryUserRepository;
import br.com.camila.canhoto.service.AuditoriumService;
import br.com.camila.canhoto.service.CinemaService;
import br.com.camila.canhoto.service.EntryService;
import br.com.camila.canhoto.service.MovieService;
import br.com.camila.canhoto.service.UserService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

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

    private static BigDecimal readRating(Scanner input) {
        while (true) {
            System.out.println("Qual a nota da sala, de 0,5 a 5? (Enter para pular)");
            String text = input.nextLine().trim();
            if (text.isEmpty()) {
                return null;
            }
            try {
                return new BigDecimal(text.replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Digite só o número, por exemplo 4 ou 3,5");
            }
        }
    }

    private static String describeEntry(Entry entry) {
        Screening screening = entry.getScreening();
        Auditorium auditorium = screening.getAuditorium();
        String date = screening.getStartTime().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        String seat = entry.getSeat() != null ? entry.getSeat() : "sem assento";
        String rating = entry.getRating() != null ? entry.getRating().toPlainString().replace(".", ",") : "sem nota";

        return screening.getMovie().getTitle()
                + " | " + auditorium.getCinema().getName() + ", " + auditorium.getName()
                + " | " + date
                + " | assento: " + seat
                + " | nota: " + rating;
    }

    private static String describeTypes(Auditorium auditorium) {
        if (auditorium.getTypes().isEmpty()) {
            return "Comum";
        }
        return auditorium.getTypes().stream()
                .sorted()
                .map(AuditoriumType::getLabel)
                .collect(Collectors.joining(", "));
    }

    private static int readChoice(Scanner input, int max) {
        while (true) {
            try {
                int choice = Integer.parseInt(input.nextLine().trim());
                if (choice >= 1 && choice <= max) {
                    return choice;
                }
            } catch (NumberFormatException e) {
                // not a number: falls through to the warning below
            }
            System.out.println("Opção inválida, digite de novo");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean running = true;
        UserService userService = new UserService(new InMemoryUserRepository());
        CinemaService cinemaService = new CinemaService(new InMemoryCinemaRepository());
        AuditoriumService auditoriumService = new AuditoriumService(new InMemoryAuditoriumRepository());
        MovieService movieService = new MovieService(new InMemoryMovieRepository());
        EntryService entryService = new EntryService(new InMemoryEntryRepository(), new InMemoryScreeningRepository());
        seedCinemas(cinemaService, auditoriumService);

        while (running) {
            System.out.println("=== Canhoto ===");
            System.out.println("Digite uma opção para prosseguir: \n [1] Cadastrar Usuário \n [2] Listar cinemas \n [3] Registrar Sessão\n [4] Editar Registro\n [0] Sair");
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
                            System.out.println("- " + auditorium.getName() + ": " + describeTypes(auditorium));
                        }
                    }
                }
                case "3" -> {
                    try {
                        List<User> users = userService.listAll();
                        if (users.isEmpty()) {
                            System.out.println("Nenhum usuário cadastrado");
                            break;
                        }

                        System.out.println("Qual usuário, digite o número.");

                        for (int i = 0; i < users.size(); i++) {
                            System.out.println((i + 1) + " - " + users.get(i).getName());
                        }

                        int choice = readChoice(input, users.size());
                        User user = users.get(choice - 1);

                        List<Cinema> cinemas = cinemaService.listAll();
                        System.out.println("Qual cinema?");

                        for (int i = 0; i < cinemas.size(); i++) {
                            System.out.println((i + 1) + " - " + cinemas.get(i).getName());
                        }

                        choice = readChoice(input, cinemas.size());
                        Cinema cinema = cinemas.get(choice - 1);

                        List<Auditorium> auditoriums = auditoriumService.listByCinema(cinema);
                        Auditorium auditorium;
                        if (auditoriums.size() == 1) {
                            auditorium = auditoriums.get(0);
                        } else {
                            System.out.println("Qual sala?");

                            for (int i = 0; i < auditoriums.size(); i++) {
                                System.out.println((i + 1) + " - " + auditoriums.get(i).getName());
                            }

                            choice = readChoice(input, auditoriums.size());
                            auditorium = auditoriums.get(choice - 1);
                        }

                        System.out.println("Qual filme?");
                        String movieTitle = input.nextLine();
                        int year;

                        while (true) {
                            try {
                                System.out.print("Digite o ano do filme: ");
                                year = Integer.parseInt(input.nextLine().trim());
                                break;
                            } catch (NumberFormatException e) {
                                System.out.println("Ano inválido. Por favor, digite apenas números.");
                            }
                        }

                        Movie movie = movieService.findOrRegister(movieTitle, year);

                        System.out.println("Data e hora da sessão (dd/MM/aaaa HH:mm):");
                        String text = input.nextLine();
                        LocalDateTime startTime = LocalDateTime.parse(text, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

                        System.out.println("Qual o assento? (Enter para pular)");
                        String seat = input.nextLine().trim();

                        System.out.println("Quer escrever um comentário? (Enter para pular)");
                        String comment = input.nextLine().trim();


                        BigDecimal rating = readRating(input);


                        entryService.register(user, auditorium, movie, startTime, seat, rating, comment);
                        System.out.println("Sessão registrada");
                    }
                    catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    } catch (DateTimeParseException e) {
                        System.out.println("Use o formato dd/MM/aaaa HH:mm");  
                    }

                }
                case "4" -> {
                    List<User> users = userService.listAll();
                    if (users.isEmpty()) {
                        System.out.println("Nenhum usuário cadastrado");
                        break;
                    }

                    System.out.println("Qual usuário, digite o número.");

                    for (int i = 0; i < users.size(); i++) {
                        System.out.println((i + 1) + " - " + users.get(i).getName());
                    }

                    int choice = readChoice(input, users.size());
                    User user = users.get(choice - 1);



                    List<Entry> entriesByUser = entryService.listByUser(user);
                    if (entriesByUser.isEmpty()) {
                        System.out.println("Nenhuma sessão cadastrada");
                        break;
                    }

                    System.out.println("Qual sessão deseja alterar, digite o número.");
                    for (int i = 0; i < entriesByUser.size(); i++) {
                        System.out.println((i + 1) + " - " + describeEntry(entriesByUser.get(i)));
                    }

                    choice = readChoice(input, entriesByUser.size());
                    Entry entry = entriesByUser.get(choice - 1);


                    System.out.println("O que voce deseja alterar?\n [1] Assento [2] Comentário [3] Nota [4]Sair ");
                    choice = readChoice(input, 4);
                    if (choice == 4) {
                        break;
                    }

                    String seat = entry.getSeat();
                    BigDecimal rating = entry.getRating();
                    String comment = entry.getComment();

                    switch (choice) {
                        case 1 -> {
                            System.out.println("Digite um novo assento (Enter para manter):");
                            String text = input.nextLine().trim();
                            if (!text.isEmpty()) {
                                seat = text;
                            }
                        }
                        case 2 -> {
                            System.out.println("Digite um novo comentário (Enter para manter):");
                            String text = input.nextLine().trim();
                            if (!text.isEmpty()) {
                                comment = text;
                            }
                        }
                        case 3 -> {
                            BigDecimal newRating = readRating(input);
                            if (newRating != null) {
                                rating = newRating;
                            }
                        }
                    }

                    try {
                        entryService.edit(user, entry, seat, rating, comment);
                        System.out.println("Registro alterado");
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
