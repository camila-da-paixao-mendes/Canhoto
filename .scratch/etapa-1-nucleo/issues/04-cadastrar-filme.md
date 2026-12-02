# 04: Cadastrar Filme

Plano: `../spec.md` (história 9)

**What to build:** pelo menu, a pessoa cadastra um Filme com título e ano, e consegue listar os Filmes cadastrados. Dois Filmes com o mesmo título e anos diferentes são Filmes diferentes.

**Blocked by:** 01 (Preparar o projeto)

**Status:** done

- [x] Filme guarda título e ano
- [x] Cadastrar e listar Filmes funciona
- [x] Mesmo título com anos diferentes são dois Filmes
- [x] Testes pelo Serviço cobrem cadastrar e listar

Decisões (02/12/2026): título não pode ficar vazio; mesmo título e mesmo ano é proibido (ignorando maiúsculas); ano entre 1888 e o ano atual.
Mudança (02/12/2026): as opções "Cadastrar filme" e "Listar filmes" saíram do menu, porque no produto o Filme é cadastrado ao registrar a Sessão (ticket 05). O MovieService e os testes continuam.
