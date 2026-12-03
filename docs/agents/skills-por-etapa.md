# Skills por etapa

Quais skills e plugins do Claude Code fazem sentido em cada etapa do roadmap do [README](../../README.pt-BR.md).
Fonte: curadoria do prof. Gustavo Pires — https://skills.gustavopires.dev (repo: https://github.com/GusSaucer/skills-index). Revisado em 03/12/2026.

**Regras de bolso**

- Skill parada pesa pouco (só nome e descrição entram na sessão). Output style e hook agem o tempo todo. **MCP pesa em toda sessão**: instale só no escopo deste projeto e só quando for usar.
- Uma linha de método só. Já uso as skills do Matt Pocock (`tdd`, `grilling`, `to-spec`, `to-tickets`, `implement`, `diagnosing-bugs`, `code-review`), então `superpowers`, `feature-dev` e `tdd-workflows` ficam de fora: repetem o mesmo papel.
- Skill da comunidade pode rodar código: ler o `SKILL.md` e os scripts antes de instalar.
- Na dúvida entre "simples" e "padrão de mercado", prefiro aprender o padrão de mercado — com o trade-off explicado.

## Já tenho

| Skill | Pra quê |
| --- | --- |
| Skills do Matt Pocock (`~/.claude/skills`) | TDD, spec, tickets, depuração, revisão |
| `/code-review`, `/simplify`, `/security-review` | Revisar antes de commitar |
| `deep-research` | Pesquisa com fontes antes de um ADR |
| `/skill-creator` | Criar uma skill própria |

## Etapa 1 — Núcleo em Java puro (agora)

| Skill | Pra quê | Instalar |
| --- | --- | --- |
| `learning-output-style` | O Claude pede para eu escrever a parte que ensina | `/plugin install learning-output-style@claude-plugins-official` |
| `andrej-karpathy-skills` | Quatro regras: pensar antes, sem excesso, mudança cirúrgica, objetivo verificável | `/plugin marketplace add forrestchang/andrej-karpathy-skills` ; `/plugin install andrej-karpathy-skills@karpathy-skills` |
| `claude-automation-recommender` | Diz quais hooks/skills/MCPs valem neste repo (uso uma vez) | `/plugin install claude-code-setup@claude-plugins-official` |
| `jvm-languages` | Agentes especialistas em Java/JVM (ler antes: é da comunidade) | `/plugin marketplace add wshobson/agents` ; `/plugin install jvm-languages@claude-code-workflows` |

Opcionais: `commit-commands` (`/commit` escreve a mensagem), `discernment-nudge` (perguntas para eu checar a resposta).

## Etapa 2 — Banco no Supabase (PostgreSQL)

| Skill | Pra quê | Instalar |
| --- | --- | --- |
| `database-design` | Modelar as tabelas do Postgres | `/plugin install database-design@claude-code-workflows` |
| `context7` (MCP) | Documentação da versão certa do Supabase, sem API inventada | `/plugin install context7@claude-plugins-official` |

## Etapa 3 — API web

| Skill | Pra quê | Instalar |
| --- | --- | --- |
| `security-guidance` | Avisa na hora em que escrevo código inseguro (SQL concatenado, segredo no código) | `/plugin install security-guidance@claude-plugins-official` |
| `trailofbits` static-analysis | Auditoria com Semgrep/CodeQL, como no mercado | `/plugin marketplace add trailofbits/skills` ; `/plugin install static-analysis@trailofbits` |

## Etapa 4 — Interface web + mapa

| Skill | Pra quê | Instalar |
| --- | --- | --- |
| `frontend-design` ★ | Interface com cara de produto, não tela genérica | `/plugin install frontend-design@claude-plugins-official` |
| `playwright` (MCP) | O Claude abre o navegador e testa o que fez | `/plugin install playwright@claude-plugins-official` |
| `webapp-testing` | Testes de interface escritos e rodados pelo Claude | `/plugin marketplace add anthropics/skills` ; `/plugin install example-skills@anthropic-agent-skills` |

`context7` também serve aqui (Leaflet). Escolher `playwright` **ou** `chrome-devtools-mcp`, não os dois.

## Etapa 5 — Vários usuários, com login

| Skill | Pra quê | Instalar |
| --- | --- | --- |
| `claude-security` | Agentes caçam falhas e trazem o patch verificado | `/plugin install claude-security@claude-plugins-official` |

## Etapa 6 — Deploy e entrega

| Skill | Pra quê | Instalar |
| --- | --- | --- |
| `web-asset-generator` | Favicon, ícone e prévia social | `/plugin marketplace add alonw0/web-asset-generator` ; `/plugin install web-asset-generator@web-asset-generator-marketplace` |
| `frontend-slides` | Apresentação do projeto no navegador | `/plugin marketplace add zarazhangrui/frontend-slides` ; `/plugin install frontend-slides@frontend-slides` |
| `pr-review-toolkit` | Só se eu passar a trabalhar com PRs | `/plugin install pr-review-toolkit@claude-plugins-official` |

## Fora do Canhoto

`algorithmic-art`, `canvas-design`, `remotion`, `voltagent-core-dev`, `mcp-builder`, `react-best-practices` (o front será HTML/CSS/JS puro).
