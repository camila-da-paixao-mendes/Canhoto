# 03: Cadastrar Cinema com Salas

Plano: `../spec.md` (histórias 3 a 8)

**What to build:** pelo menu, a pessoa cadastra um Cinema (nome com a unidade, endereço, cidade, latitude e longitude), cadastra Salas dentro dele (com o nome que o cinema dá) e marca zero, um ou mais Tipos de sala de uma lista fixa. Ela consegue listar os Cinemas e as Salas de cada um. O programa já abre com alguns Cinemas do Rio cadastrados.

**Blocked by:** 01 (Preparar o projeto)

**Status:** ready-for-agent

- [ ] Cinema guarda nome, endereço, cidade, latitude e longitude
- [ ] Uma Sala pertence a exatamente um Cinema; um Cinema tem várias Salas
- [ ] Tipo de sala é uma lista fixa (ex.: IMAX, XD, VIP), sem 3D; uma Sala pode ter vários ou nenhum
- [ ] Listar Cinemas mostra as Salas e os Tipos de cada uma
- [ ] Alguns Cinemas do Rio aparecem ao abrir o programa
- [ ] Testes pelo Serviço cobrem cadastrar Cinema, Sala, Tipos e listar
