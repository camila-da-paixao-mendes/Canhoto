# Etapa 1: núcleo do Diário de Sessões pelo terminal

Status: ready-for-agent

Vocabulário: ver `GLOSSARY.md`. Decisões de fundo: `docs/adr/0001-sessao-compartilhada.md` e `docs/adr/0002-repositorio-em-interface.md`.

## Problem Statement

A Camila vai ao cinema com frequência e conversa com os amigos sobre as Sessões que "pegou": em qual Cinema, em qual Sala, qual assento. Os apps que existem registram o Filme, não a experiência na Sala. Ela não tem onde guardar o histórico das idas nem saber, por exemplo, qual Cinema mais frequenta ou qual Sala é a melhor.

Nesta etapa o problema é menor: provar que as regras do app funcionam, em Java puro, antes de existir banco, API ou tela.

## Solution

Um programa em Java que roda no terminal. Pelo menu, o Usuário cadastra Cinemas com suas Salas e Tipos de sala, cadastra Filmes, faz Registros de Sessões e vê o histórico e as estatísticas. Os dados ficam em memória e se perdem ao fechar o programa; alguns Cinemas do Rio e de Niterói já vêm cadastrados no código.

## User Stories

1. Como usuária, quero cadastrar um Usuário com um nome, para que meus Registros fiquem ligados a mim.
2. Como usuária, quero ser avisada quando tento cadastrar um nome de Usuário que já existe, para que cada pessoa seja identificada sem confusão.
3. Como usuária, quero cadastrar um Cinema com nome da unidade, endereço, cidade, latitude e longitude, para que ele possa virar um pino no mapa no futuro.
4. Como usuária, quero cadastrar Salas dentro de um Cinema, com o nome que o cinema dá ("Sala 4"), para registrar exatamente onde assisti.
5. Como usuária, quero marcar zero, um ou mais Tipos de sala (IMAX, XD, VIP...) numa Sala, para saber que tipo de experiência ela oferece.
6. Como usuária, quero escolher o Tipo de sala de uma lista fixa, para que "IMAX" não apareça escrito de três jeitos diferentes.
7. Como usuária, quero ver a lista de Cinemas cadastrados e as Salas de cada um, para escolher onde registrar.
8. Como usuária, quero que o programa já abra com alguns Cinemas do Rio e de Niterói cadastrados, para testar sem digitar tudo de novo toda vez.
9. Como usuária, quero cadastrar um Filme com título e ano, para diferenciar filmes com o mesmo nome.
10. Como usuária, quero fazer um Registro informando Sala, Filme e data e hora de início, para guardar que fui àquela Sessão.
11. Como usuária, quero que, ao registrar, o app use a Sessão que já existe naquela Sala e horário (se alguém já registrou), para que eu e meu amigo fiquemos na mesma Sessão.
12. Como usuária, quero que o app crie a Sessão quando ela ainda não existe, para não precisar cadastrar a Sessão separado.
13. Como usuária, quero ser avisada se tento registrar uma Sessão no futuro, porque o diário é só do que já aconteceu.
14. Como usuária, quero ser avisada se tento registrar uma Sala e horário já ocupados por outro Filme, vendo qual Sessão já existe, para não criar Sessões contraditórias. (Na etapa 1 só existe um Usuário real, então o aviso pega um erro de digitação dela mesma. Decidir quem está certo quando dois Usuários discordam é a validação futura descrita em Further Notes.)
15. Como usuária, quero informar meu assento como texto ("F12"), opcionalmente, para lembrar onde sentei.
16. Como usuária, quero dar uma Nota de 0,5 a 5, em meias estrelas, opcionalmente, para avaliar a experiência na Sala.
17. Como usuária, quero ser avisada se a Nota estiver fora da escala ou não for múltipla de 0,5.
18. Como usuária, quero escrever um comentário opcional sobre o local, para lembrar detalhes da experiência.
19. Como usuária, quero ser impedida de fazer dois Registros na mesma Sessão, porque fui a ela uma vez só.
20. Como usuária, quero editar o assento, a Nota e o comentário de um Registro meu, para corrigir ou dar a nota depois.
21. Como usuária, quero ver meu histórico de Registros, do mais recente para o mais antigo, com Cinema, Sala, Filme, data e hora, assento e Nota.
22. Como usuária, quero ver qual é o Cinema que mais frequento, para conhecer meus hábitos.
23. Como usuária, quero ver qual é o meu assento preferido (o que mais se repete), para conhecer meus hábitos.
24. Como usuária, quero ver a Nota da sala, calculada pela média das Notas de todos os Registros nas Sessões daquela Sala, para saber quais Salas são as melhores.
25. Como usuária, quero que Registros sem Nota não entrem na média da Sala, para que a média não seja puxada para baixo por quem não avaliou.
26. Como usuária, quero que uma Sala sem nenhuma Nota apareça como "sem avaliação", e não como zero.
27. Como usuária, quero que um segundo Usuário consiga registrar a mesma Sessão que eu, para que a Sessão seja compartilhada.

## Implementation Decisions

- **Camadas** (ver ADR 0002): `model` (as classes do Glossário), `service` (as regras), `repository` (interfaces + implementação em memória) e o menu do terminal, que só lê a entrada e chama o Serviço.
- **Model**: Usuario, Cinema, Sala, TipoSala (lista fixa), Filme, Sessao, Registro. Java puro, sem dependência de framework.
- **Relações**: 1 Cinema : N Salas; Sala : N Tipos de sala; 1 Sala : N Sessões; 1 Filme : N Sessões; 1 Sessão : N Registros; 1 Usuário : N Registros; no máximo 1 Registro por (Usuário, Sessão).
- **Identidade da Sessão**: Sala + data e hora de início. Registrar procura por essa chave antes de criar.
- **Data e hora**: tipo de data e hora do próprio Java (sem fuso), nunca texto.
- **Nota**: de 0,5 a 5 em passos de 0,5; opcional. A representação no Java deve evitar erro de arredondamento.
- **Nota da sala**: sempre calculada a partir dos Registros, nunca guardada.
- **Repositórios**: uma interface por agregado (ex.: Cinemas, Filmes, Sessões, Registros, Usuários), com implementação em memória nesta etapa.
- **Dados iniciais**: alguns Cinemas do Rio e de Niterói com Salas, carregados ao iniciar.
- **Erros de regra** (nome repetido, Sessão no futuro, Registro duplicado, Nota inválida) são avisados ao Usuário com mensagem clara, sem derrubar o programa.

## Testing Decisions

- **Um único ponto de encaixe: o Serviço.** Os testes chamam só o Serviço, usando os repositórios em memória de verdade (sem simular nada).
- Um bom teste verifica **comportamento visível**: "registrar duas vezes a mesma Sessão dá erro", "o cinema mais frequentado é X". Não verifica detalhes internos, como quais listas existem por dentro.
- O menu do terminal não tem teste automático; é testado na mão, usando o programa.
- Ferramenta: JUnit 5, que ainda precisa ser adicionado ao projeto.
- Não há testes anteriores no projeto para seguir de exemplo; estes serão os primeiros.

## Out of Scope

- Banco de dados / Supabase (etapa 2).
- API web e framework (etapa 3).
- Front, mapa e Leaflet (etapa 4).
- Login, senha e vários usuários de verdade (etapa 5); aqui o Usuário tem só nome.
- Deploy (etapa 6).
- Ligar os Filmes à base do TMDB (etapa posterior).
- Validar dados compartilhados: confirmar que um Cinema, uma Sala ou uma Sessão cadastrados existem de verdade.
- Ver as Sessões dos amigos (rede social).
- Escolher o idioma da interface (português ou inglês). A interface é construída primeiro em português; o código já é em inglês.
- Detalhes técnicos: sistema de som e formato de tela da Sala; 2D/3D, tecnologia de projeção e dublado/legendado da Sessão. Estão no Glossário, para uma etapa futura.
- Sessões futuras ("vou ver").
- Usuários cadastrando Cinemas e evitando Cinemas repetidos.
- Assento separado em fila e número ("prefere o meio da sala").

## Further Notes

- A Camila escreve o código. Agentes guiam com perguntas e revisam; não escrevem o código do app por ela.
- **Validação futura (pergunta em aberto, não é desta etapa):** quando houver vários Usuários, quem garante que um Cinema, uma Sala ou uma Sessão foram cadastrados certo? A primeira pessoa também pode ter errado. Ideias da Camila: confirmar pelo ingresso (ex.: Ingresso.com para cinemas comerciais), mas o app também deve aceitar cinemas não comerciais (Cinemateca do MAM, CCBB), que não vendem por essas plataformas. Precisa de uma entrevista própria antes da etapa 5.
- **Cinema cadastrado por usuários (futuro):** a Camila lembrou que um usuário pode não saber a latitude e a longitude. Quando usuários puderem cadastrar Cinemas, decidir se a coordenada vira opcional (no Java, `Double` que aceita `null`, nunca `0.0`, que é um ponto real no oceano) e como evitar Cinemas repetidos. Na etapa 1 só ela cadastra, então todos os campos são obrigatórios.
- **Cinema com uma Sala só (ideia da Camila, 02/12/2026):** ao registrar, se o Cinema escolhido tem uma única Sala (ex.: Cinemateca do MAM), o programa escolhe essa Sala sozinho, sem perguntar. Não é obrigatório na etapa 1; pode entrar no ticket 05 se for simples.
- **Mais detalhes da Sala (futuro):** além de sistema de som e formato de tela, a Camila quer guardar o tamanho da tela e informações dos assentos (quantidade, disposição), quando conseguir descobrir esses dados.
- **Buscas no repositório (decidido 06/12/2026):** para aguentar muitos dados, o Service não deve procurar percorrendo `listAll()`. As buscas viram métodos do repositório que devolvem `Optional` (ex.: `MovieRepository.findByTitleAndYear`, já feito no ticket 05). Na etapa 2 eles viram consultas SQL com índice; os outros repositórios (Usuário, Cinema, Sala, Sessão, Registro) passam pelo mesmo ajuste.
- **Editar Registro sem gravar no repositório (revisão do ticket 06, 10/12/2026):** `EntryService.edit` altera o `Entry` com setters e não chama o repositório; funciona em memória porque a lista guarda o mesmo objeto. Na troca para banco, o `edit` precisa pedir ao repositório para gravar a alteração, para o Serviço continuar independente do armazenamento (ADR 0002).
- **Ordem de `listByUser` (ticket 07):** hoje devolve na ordem de cadastro. O histórico pede do mais recente para o mais antigo.
- **Futuro social:** ver as Sessões dos amigos, como uma rede social. A Sessão compartilhada (ADR 0001) já prepara isso.
- O núcleo precisa ficar independente de banco e framework, para que a etapa 2 só troque a implementação dos repositórios.
