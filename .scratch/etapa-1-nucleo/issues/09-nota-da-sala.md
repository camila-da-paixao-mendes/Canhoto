# 09: Nota da sala

Plano: `../spec.md` (histórias 24 a 26)

**What to build:** pelo menu, a pessoa vê a Nota da sala de cada Sala: a média das Notas de todos os Registros, de todos os Usuários, nas Sessões daquela Sala.

**Blocked by:** 06 (Nota e comentário)

**Status:** ready-for-agent

- [ ] Nota da sala é calculada na hora, nunca guardada
- [ ] Registros sem Nota não entram na média
- [ ] Sala sem nenhuma Nota aparece como "sem avaliação", e não zero
- [ ] Registros de Usuários diferentes entram na mesma média
- [ ] Testes pelo Serviço cobrem a média, os Registros sem Nota e a Sala sem avaliação
