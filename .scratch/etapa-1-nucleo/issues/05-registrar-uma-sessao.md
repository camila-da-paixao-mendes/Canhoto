# 05: Registrar uma Sessão

Plano: `../spec.md` (histórias 10 a 15, 19 e 27). Ver ADR 0001.

**What to build:** pelo menu, um Usuário faz um Registro escolhendo Sala, Filme e data e hora de início, e opcionalmente o assento (texto, ex. "F12"). Se a Sessão daquela Sala e horário já existe, o Registro entra nela; se não, a Sessão é criada. Um segundo Usuário que registra a mesma Sala e horário entra na mesma Sessão.

Decisão (02/12/2026): ao registrar, a pessoa digita título e ano do Filme. Se ele já existe, o Registro usa esse Filme; se não, o Filme é criado ali mesmo (pelo MovieService, com as mesmas regras). As opções de filme já saíram do menu; o código do ano (parseInt + dois catch) volta aqui.

Ideia opcional (02/12/2026): se o Cinema tem uma Sala só, o programa escolhe essa Sala sozinho. Ver Further Notes do spec.

**Blocked by:** 02 (Cadastrar Usuário), 03 (Cadastrar Cinema com Salas), 04 (Cadastrar Filme)

**Status:** ready-for-agent

- [ ] Data e hora usam um tipo de data e hora do Java, não texto
- [ ] Sessão é identificada por Sala + data e hora de início; o Registro procura antes de criar
- [ ] Dois Usuários na mesma Sala e horário ficam na mesma Sessão
- [ ] Sessão no futuro é recusada com aviso
- [ ] Mesma Sala e horário com outro Filme é recusado com aviso, mostrando a Sessão que já existe
- [ ] Um Usuário não consegue ter dois Registros na mesma Sessão
- [ ] Assento é opcional
- [ ] Testes pelo Serviço cobrem cada regra acima
