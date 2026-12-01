# 🎟️ Canhoto

🇬🇧 [Read in English](README.md)

**Um diário das suas idas ao cinema, focado na sala, não só no filme.**

Como o canhoto do ingresso que a gente guarda depois da sessão: cada ida ao cinema vira uma lembrança.

![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white)
![JUnit](https://img.shields.io/badge/JUnit-5-25A162?logo=junit5&logoColor=white)
![Status](https://img.shields.io/badge/status-em%20desenvolvimento-yellow)

> "Hoje peguei a sessão das 10h na Sala 2 do Kinoplex São Luiz."

Os apps de cinema registram **o filme**. O Canhoto registra **a experiência**: em qual cinema, em qual sala, em qual assento, e como foi estar lá. É como um Letterboxd das salas de cinema.

## ✨ Funcionalidades

- **Registrar Sessões**: cinema, sala, filme, data e hora, assento, nota e comentário.
- **Sessões compartilhadas**: se você e um amigo foram à mesma exibição, vocês estão na mesma Sessão.
- **Histórico** de todas as suas idas ao cinema.
- **Estatísticas**: cinema mais frequentado, assento preferido e mais.
- **Avaliação das salas**: a nota de cada sala é a média das notas de todo mundo que esteve lá.
- **Mapa** com um pino em cada cinema visitado. *(em breve)*
- **Detalhes de cinéfilo**: tipo de sala (IMAX, XD, VIP...), som, projeção (digital, 35 mm...). *(em breve)*
- Feito para cinemas comerciais **e** não comerciais, como cinematecas e centros culturais.

## 🗺️ Roadmap

| Etapa | O que entrega | Status |
|---|---|---|
| 1 | Núcleo em Java puro, usado pelo terminal | 🚧 em andamento |
| 2 | Banco de dados no Supabase (PostgreSQL) | ⏳ |
| 3 | API web | ⏳ |
| 4 | Interface web (HTML, CSS e JS) + mapa | ⏳ |
| 5 | Vários usuários, com login | ⏳ |
| 6 | Deploy | ⏳ |

## 🛠️ Tecnologias

- **Agora:** Java 21, Maven, JUnit 5
- **Planejado:** Supabase (PostgreSQL), HTML, CSS, JavaScript, Leaflet + OpenStreetMap

## 🧱 Como o projeto é organizado

O código é dividido em camadas:

- **model**: as coisas do domínio (no código, em inglês: `User`, `Cinema`, `Auditorium`, `Screening`, `Entry`...)
- **service**: as regras do app
- **repository**: onde os dados ficam guardados

O núcleo não depende de banco nem de framework, então trocar a forma de guardar os dados não mexe nas regras. O app é desenvolvido com **TDD** (testes primeiro).

## 📚 Documentação

- [Glossário](GLOSSARY.md): o vocabulário do projeto (o que é uma Sessão, um Registro...)
- [Modelo de dados](docs/modelo-de-dados.png): as tabelas e como elas se relacionam
- [Apostila](docs/apostila.md): o que aprendi construindo o projeto
- [Decisões de arquitetura (ADRs)](docs/adr/): o que foi decidido e por quê
- [Plano da etapa 1](.scratch/etapa-1-nucleo/spec.md) e suas [tarefas](.scratch/etapa-1-nucleo/issues/)

## ▶️ Como rodar

Requisitos: **JDK 21** e **Maven** (o IntelliJ já traz o Maven).

```bash
git clone https://github.com/camila-da-paixao-mendes/DiarioSessoes.git
cd DiarioSessoes
mvn test
```

## 👩‍💻 Autora

Feito por **Camila da Paixão Mendes**, como projeto de estudo e portfólio.
