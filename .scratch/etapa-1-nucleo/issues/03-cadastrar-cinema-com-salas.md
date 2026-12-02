# 03: Cadastrar Cinema com Salas

Plano: `../spec.md` (histórias 3 a 8)

**What to build:** os Cinemas do Rio e suas Salas são cadastrados no código, passando pelo Serviço, toda vez que o programa abre. Cada Cinema tem nome com a unidade, endereço, cidade, latitude e longitude; cada Sala tem o nome que o cinema dá e zero, um ou mais Tipos de sala de uma lista fixa. Pelo menu, a pessoa lista os Cinemas e as Salas de cada um.

Decisão (01/12/2026): não há opção de cadastrar Cinema ou Sala no menu, porque na etapa 1 só a Camila cadastra, direto no código. O cadastro existe no Serviço (com regras e testes) para ser reaproveitado quando usuários ou a API puderem cadastrar.

**Blocked by:** 01 (Preparar o projeto)

**Status:** ready-for-agent

- [ ] Cinema guarda nome, endereço, cidade, latitude e longitude
- [ ] Nome de Cinema não pode ficar vazio nem repetir (ignorando maiúsculas e espaços)
- [ ] Uma Sala pertence a exatamente um Cinema; um Cinema tem várias Salas
- [ ] Nome de Sala não pode ficar vazio nem repetir dentro do mesmo Cinema (pode repetir em Cinemas diferentes)
- [ ] Tipo de sala é uma lista fixa (ex.: IMAX, XD, VIP), sem 3D; uma Sala pode ter vários ou nenhum (nenhum = comum)
- [ ] Alguns Cinemas do Rio, com Salas, são cadastrados pelo Serviço ao abrir o programa
- [ ] Pelo menu, listar Cinemas mostra as Salas e os Tipos de cada uma
- [ ] Testes pelo Serviço cobrem cadastrar Cinema, Sala, Tipos, as regras e listar
