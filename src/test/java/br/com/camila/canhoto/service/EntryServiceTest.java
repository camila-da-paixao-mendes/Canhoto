package br.com.camila.canhoto.service;

import br.com.camila.canhoto.model.Auditorium;
import br.com.camila.canhoto.model.Cinema;
import br.com.camila.canhoto.model.Entry;
import br.com.camila.canhoto.model.Movie;
import br.com.camila.canhoto.model.Screening;
import br.com.camila.canhoto.model.User;
import br.com.camila.canhoto.repository.InMemoryEntryRepository;
import br.com.camila.canhoto.repository.InMemoryScreeningRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EntryServiceTest {

    @Test
    void registersEntry() {
        User user = new User("camila");
        Cinema cinemateca = new Cinema("cinemateca do mam", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);
        Auditorium auditorium = new Auditorium("sala cosme velho", cinemateca,Set.of());
        Movie movie = new Movie("Cerrar los Ojos", 2023);

        EntryService entryService = new EntryService(new InMemoryEntryRepository(), new InMemoryScreeningRepository());

        entryService.register(user, auditorium, movie, LocalDateTime.of(2026, 11, 30, 19, 30), "", null, null);

        List<Entry> entries = entryService.listAllEntries();

        assertEquals(1, entries.size());

    }

    @Test
    void twoUsersInSameAuditoriumAndTimeShareTheScreening() {
        User camila = new User("camila");
        Cinema cinemateca = new Cinema("cinemateca do mam", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);
        Auditorium auditorium = new Auditorium("sala cosme velho", cinemateca,Set.of());
        Movie movie = new Movie("Cerrar los Ojos", 2023);

        User pedro = new User("pedro");

        EntryService entryService = new EntryService(new InMemoryEntryRepository(), new InMemoryScreeningRepository());

        entryService.register(camila, auditorium, movie, LocalDateTime.of(2026, 11, 30, 19, 30), "", null, null);
        entryService.register(pedro, auditorium, movie, LocalDateTime.of(2026, 11, 30, 19, 30), "", null, null);

        List<Screening> screenings = entryService.listAllScreenings();

        assertEquals(1, screenings.size());

    }

    @Test
    void rejectsScreeningInTheFuture() {
        User camila = new User("camila");
        Cinema cinemateca = new Cinema("cinemateca do mam", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);
        Auditorium auditorium = new Auditorium("sala cosme velho", cinemateca,Set.of());
        Movie movie = new Movie("Cerrar los Ojos", 2023);

        EntryService entryService = new EntryService(new InMemoryEntryRepository(), new InMemoryScreeningRepository());

        assertThrows(IllegalArgumentException.class, () -> entryService.register(camila, auditorium, movie, LocalDateTime.now().plusDays(1), "", null, null));
    }

    @Test
    void rejectsSameAuditoriumAndTimeWithAnotherMovie() {
        User camila = new User("camila");
        Cinema cinemateca = new Cinema("cinemateca do mam", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);
        Auditorium cosmeVelho = new Auditorium("sala cosme velho", cinemateca,Set.of());
        Movie cerrarLosOjos = new Movie("Cerrar los Ojos", 2023);

        User pedro = new User("pedro");
        Movie minhaMaeEUmaPeca = new Movie("Minha mae é uma peça", 2010);

        EntryService entryService = new EntryService(new InMemoryEntryRepository(), new InMemoryScreeningRepository());

        entryService.register(camila, cosmeVelho, cerrarLosOjos, LocalDateTime.of(2026, 11, 30, 19, 30), "", null, null);

        assertThrows(IllegalArgumentException.class, ()-> entryService.register(pedro, cosmeVelho, minhaMaeEUmaPeca, LocalDateTime.of(2026, 11, 30, 19, 30), "", null, null));

    }

    @Test
    void rejectsSecondEntryOfSameUserInSameScreening() {
        User camila = new User("camila");
        Cinema cinemateca = new Cinema("cinemateca do mam", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);
        Auditorium cosmeVelho = new Auditorium("sala cosme velho", cinemateca,Set.of());
        Movie cerrarLosOjos = new Movie("Cerrar los Ojos", 2023);

        EntryService entryService = new EntryService(new InMemoryEntryRepository(), new InMemoryScreeningRepository());
        entryService.register(camila, cosmeVelho, cerrarLosOjos, LocalDateTime.of(2026, 11, 30, 19, 30), "", null, null);

        assertThrows(IllegalArgumentException.class, () -> entryService.register(camila, cosmeVelho, cerrarLosOjos, LocalDateTime.of(2026, 11, 30, 19, 30), "", null, null));

    }

    @Test
    void allowsEntryWithoutSeat() {
        User camila = new User("camila");
        Cinema cinemateca = new Cinema("cinemateca do mam", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);
        Auditorium cosmeVelho = new Auditorium("sala cosme velho", cinemateca,Set.of());
        Movie cerrarLosOjos = new Movie("Cerrar los Ojos", 2023);

        EntryService entryService = new EntryService(new InMemoryEntryRepository(), new InMemoryScreeningRepository());
        entryService.register(camila, cosmeVelho, cerrarLosOjos, LocalDateTime.of(2026, 11, 30, 19, 30), null, null, null);

        List<Entry> entries = entryService.listAllEntries();
        assertEquals(1, entries.size());
        assertNull(entries.get(0).getSeat());

    }

    @Test
    void treatsBlankSeatAsNoSeat() {
        User camila = new User("camila");
        Cinema cinemateca = new Cinema("cinemateca do mam", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);
        Auditorium cosmeVelho = new Auditorium("sala cosme velho", cinemateca, Set.of());
        Movie cerrarLosOjos = new Movie("Cerrar los Ojos", 2023);

        EntryService entryService = new EntryService(new InMemoryEntryRepository(), new InMemoryScreeningRepository());
        entryService.register(camila, cosmeVelho, cerrarLosOjos, LocalDateTime.of(2026, 11, 30, 19, 30), "   ", null, null);

        assertNull(entryService.listAllEntries().get(0).getSeat());
    }

    @Test
    void  allowsSameUserInDifferentScreenings(){
        User camila = new User("camila");
        Cinema cinemateca = new Cinema("cinemateca do mam", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);
        Auditorium cosmeVelho = new Auditorium("sala cosme velho", cinemateca,Set.of());
        Movie cerrarLosOjos = new Movie("Cerrar los Ojos", 2023);

        EntryService entryService = new EntryService(new InMemoryEntryRepository(), new InMemoryScreeningRepository());
        entryService.register(camila, cosmeVelho, cerrarLosOjos, LocalDateTime.of(2026, 11, 30, 19, 30), null, null, null);

        entryService.register(camila, cosmeVelho, cerrarLosOjos, LocalDateTime.of(2026, 11, 30, 22, 30), null, null, null);

        assertEquals(2, entryService.listAllEntries().size());

    }

    @Test
    void registersEntryWithRatingAndComment() {
        User camila = new User("camila");
        Cinema cinemateca = new Cinema("cinemateca do mam", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);
        Auditorium cosmeVelho = new Auditorium("sala cosme velho", cinemateca,Set.of());
        Movie cerrarLosOjos = new Movie("Cerrar los Ojos", 2023);

        EntryService entryService = new EntryService(new InMemoryEntryRepository(), new InMemoryScreeningRepository());
        entryService.register(camila, cosmeVelho, cerrarLosOjos, LocalDateTime.of(2026, 11, 30, 19, 30), null, new BigDecimal("4.5"), "Sessão linda muito marcante, as cadeiras fizeram muito barulho");

        assertEquals(new BigDecimal("4.5"), entryService.listAllEntries().get(0).getRating());
        assertEquals("Sessão linda muito marcante, as cadeiras fizeram muito barulho", entryService.listAllEntries().get(0).getComment());

    }

    @Test
    void rejectsRatingAboveFive(){
        User camila = new User("camila");
        Cinema cinemateca = new Cinema("cinemateca do mam", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);
        Auditorium auditorium = new Auditorium("sala cosme velho", cinemateca,Set.of());
        Movie movie = new Movie("Cerrar los Ojos", 2023);

        EntryService entryService = new EntryService(new InMemoryEntryRepository(), new InMemoryScreeningRepository());

        assertThrows(IllegalArgumentException.class, () -> entryService.register(camila, auditorium, movie, LocalDateTime.now(), "", new BigDecimal("5.5"), null));
    }

    @Test
    void rejectsRatingBelowHalf(){
        User camila = new User("camila");
        Cinema cinemateca = new Cinema("cinemateca do mam", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);
        Auditorium auditorium = new Auditorium("sala cosme velho", cinemateca,Set.of());
        Movie movie = new Movie("Cerrar los Ojos", 2023);

        EntryService entryService = new EntryService(new InMemoryEntryRepository(), new InMemoryScreeningRepository());

        assertThrows(IllegalArgumentException.class, () -> entryService.register(camila, auditorium, movie, LocalDateTime.now(), "", new BigDecimal("0"), null));
    }

    @Test
    void rejectsRatingOutsideHalfSteps(){
        User camila = new User("camila");
        Cinema cinemateca = new Cinema("cinemateca do mam", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);
        Auditorium auditorium = new Auditorium("sala cosme velho", cinemateca,Set.of());
        Movie movie = new Movie("Cerrar los Ojos", 2023);

        EntryService entryService = new EntryService(new InMemoryEntryRepository(), new InMemoryScreeningRepository());

        assertThrows(IllegalArgumentException.class, () -> entryService.register(camila, auditorium, movie, LocalDateTime.now(), "", new BigDecimal("4.3"), null));
    }

    @Test
    void acceptsRatingLimits (){
        User camila = new User("camila");
        Cinema cinemateca = new Cinema("cinemateca do mam", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);
        Auditorium auditorium = new Auditorium("sala cosme velho", cinemateca,Set.of());
        Movie movie = new Movie("Cerrar los Ojos", 2023);

        EntryService entryService = new EntryService(new InMemoryEntryRepository(), new InMemoryScreeningRepository());

        entryService.register(camila, auditorium, movie, LocalDateTime.now(), "", new BigDecimal("0.5"), null);
        entryService.register(camila, auditorium, movie, LocalDateTime.of(2026, 11, 30, 19, 30), null, new BigDecimal("5"), "Sessão linda muito marcante, as cadeiras fizeram muito barulho");

        assertEquals(2, entryService.listAllEntries().size());
        assertEquals(new BigDecimal("0.5"), entryService.listAllEntries().get(0).getRating());
        assertEquals(new BigDecimal("5"), entryService.listAllEntries().get(1).getRating());

    }

    @Test
    void treatsBlankCommentAsNoComment(){
        User camila = new User("camila");
        Cinema cinemateca = new Cinema("cinemateca do mam", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);
        Auditorium auditorium = new Auditorium("sala cosme velho", cinemateca,Set.of());
        Movie movie = new Movie("Cerrar los Ojos", 2023);

        EntryService entryService = new EntryService(new InMemoryEntryRepository(), new InMemoryScreeningRepository());

        entryService.register(camila, auditorium, movie, LocalDateTime.now(), "", new BigDecimal("0.5"), "");
        assertNull(entryService.listAllEntries().get(0).getComment());

    }

    @Test
    void editsSeatRatingAndComment() {
        User camila = new User("camila");
        Cinema cinemateca = new Cinema("cinemateca do mam", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);
        Auditorium auditorium = new Auditorium("sala cosme velho", cinemateca, Set.of());
        Movie movie = new Movie("Cerrar los Ojos", 2023);

        EntryService entryService = new EntryService(new InMemoryEntryRepository(), new InMemoryScreeningRepository());

        Entry firstEntry = entryService.register(camila, auditorium, movie, LocalDateTime.now(), "", null, "");

        entryService.edit(camila, firstEntry, "F12", new BigDecimal("3"), "mediana");

        assertEquals("mediana", entryService.listAllEntries().get(0).getComment());
        assertEquals("F12", entryService.listAllEntries().get(0).getSeat());
        assertEquals(new BigDecimal("3"), entryService.listAllEntries().get(0).getRating());
    }

    @Test
    void rejectsInvalidRatingOnEdit() {
        User camila = new User("camila");
        Cinema cinemateca = new Cinema("cinemateca do mam", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);
        Auditorium auditorium = new Auditorium("sala cosme velho", cinemateca, Set.of());
        Movie movie = new Movie("Cerrar los Ojos", 2023);

        EntryService entryService = new EntryService(new InMemoryEntryRepository(), new InMemoryScreeningRepository());

        Entry firstEntry = entryService.register(camila, auditorium, movie, LocalDateTime.now(), "", new BigDecimal("3"), "");

        assertThrows(IllegalArgumentException.class, () -> entryService.edit(camila, firstEntry, "F12", new BigDecimal("5.5"), "mediana"));
        assertEquals(new BigDecimal("3"), entryService.listAllEntries().get(0).getRating());
        assertNull(entryService.listAllEntries().get(0).getSeat());

    }

    @Test
    void rejectsEditingAnotherUsersEntry() {
        User camila = new User("camila");
        User pedro = new User("pedro");
        Cinema cinemateca = new Cinema("cinemateca do mam", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);
        Auditorium auditorium = new Auditorium("sala cosme velho", cinemateca, Set.of());
        Movie movie = new Movie("Cerrar los Ojos", 2023);

        EntryService entryService = new EntryService(new InMemoryEntryRepository(), new InMemoryScreeningRepository());

        Entry firstEntry = entryService.register(camila, auditorium, movie, LocalDateTime.now(), "", null, "");

        assertThrows(IllegalArgumentException.class, () -> entryService.edit(pedro, firstEntry, "F12", new BigDecimal("4"), "mediana"));
        assertNull(entryService.listAllEntries().get(0).getSeat());
        assertNull(entryService.listAllEntries().get(0).getRating());

    }

    @Test
    void listsOnlyEntriesOfTheUser() {
        User camila = new User("camila");
        User pedro = new User("pedro");
        Cinema cinemateca = new Cinema("cinemateca do mam", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);
        Auditorium auditorium = new Auditorium("sala cosme velho", cinemateca, Set.of());
        Movie movie = new Movie("Cerrar los Ojos", 2023);

        EntryService entryService = new EntryService(new InMemoryEntryRepository(), new InMemoryScreeningRepository());

        Entry camilasEntry = entryService.register(camila, auditorium, movie, LocalDateTime.of(2026, 11, 30, 19, 30), "F12", null, null);
        entryService.register(pedro, auditorium, movie, LocalDateTime.of(2026, 11, 30, 19, 30), "F13", null, null);

        assertEquals(List.of(camilasEntry), entryService.listByUser(camila));
    }
}
