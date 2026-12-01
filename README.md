# 🎟️ Canhoto

🇧🇷 [Leia em português](README.pt-BR.md)

**A diary of your trips to the movies, focused on the auditorium, not just the movie.**

*Canhoto* is Portuguese for "ticket stub": the piece of the ticket you keep after the screening. Every trip to the movies becomes a memory.

![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white)
![JUnit](https://img.shields.io/badge/JUnit-5-25A162?logo=junit5&logoColor=white)
![Status](https://img.shields.io/badge/status-in%20development-yellow)

> "Today I caught the 10 a.m. screening in Auditorium 2 at Kinoplex São Luiz."

Movie apps log **the movie**. Canhoto logs **the experience**: which cinema, which auditorium, which seat, and what it was like to be there. Think of it as Letterboxd for movie theaters.

## ✨ Features

- **Log screenings**: cinema, auditorium, movie, date and time, seat, rating and comment.
- **Shared screenings**: if you and a friend went to the same showing, you are in the same Screening.
- **History** of all your trips to the movies.
- **Stats**: most visited cinema, favorite seat and more.
- **Auditorium ratings**: each auditorium's rating is the average of everyone who has been there.
- **Map** with a pin on every cinema you have visited. *(coming soon)*
- **Cinephile details**: auditorium type (IMAX, XD, VIP...), sound, projection (digital, 35 mm...). *(coming soon)*
- Built for commercial cinemas **and** non-commercial ones, like cinematheques and cultural centers.

## 🗺️ Roadmap

| Stage | Delivers | Status |
|---|---|---|
| 1 | Pure Java core, used from the terminal | 🚧 in progress |
| 2 | Database on Supabase (PostgreSQL) | ⏳ |
| 3 | Web API | ⏳ |
| 4 | Web interface (HTML, CSS and JS) + map | ⏳ |
| 5 | Multiple users, with login | ⏳ |
| 6 | Deploy | ⏳ |

## 🛠️ Tech stack

- **Now:** Java 21, Maven, JUnit 5
- **Planned:** Supabase (PostgreSQL), HTML, CSS, JavaScript, Leaflet + OpenStreetMap

## 🧱 Architecture

The code is split into layers:

- **model**: the domain concepts (`User`, `Cinema`, `Auditorium`, `Screening`, `Entry`...)
- **service**: the app's rules
- **repository**: where data is stored, behind interfaces

The core depends on no database or framework, so changing how data is stored does not touch the rules. The app is built with **TDD** (tests first).

## 📚 Documentation

Planning documents are in Portuguese:

- [Glossary](GLOSSARY.md): the project's vocabulary, with the English term used in the code
- [Data model](docs/modelo-de-dados.png): the tables and how they relate
- [Architecture decisions (ADRs)](docs/adr/)
- [Stage 1 spec](.scratch/etapa-1-nucleo/spec.md) and its [tickets](.scratch/etapa-1-nucleo/issues/)

## ▶️ Running

Requirements: **JDK 21** and **Maven** (IntelliJ ships with Maven).

```bash
git clone https://github.com/camila-da-paixao-mendes/DiarioSessoes.git
cd DiarioSessoes
mvn test
```

## 👩‍💻 Author

Built by **Camila da Paixão Mendes** as a study and portfolio project.
