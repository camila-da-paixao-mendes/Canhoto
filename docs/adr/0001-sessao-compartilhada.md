# 0001. A Sessão é compartilhada; a parte pessoal é o Registro

Data: 2026-11-27 · Status: aceita

## Contexto
No app, a pessoa conta que "pegou a sessão das 10h do Homem-Aranha no Plaza". Se um amigo estava lá, os dois foram à mesma exibição.

## Decisão
- **Sessão** é a exibição: um Filme numa Sala, numa data e hora de início. Ela é a mesma para todos que estavam lá e é identificada por Sala + data e hora de início.
- **Registro** é a participação de um Usuário numa Sessão: assento, nota e comentário. Uma Sessão tem vários Registros; cada Usuário tem no máximo um Registro por Sessão.
- Ao registrar, o app procura a Sessão antes de criar outra.

## Alternativa descartada
Guardar só a ida de cada pessoa, sem uma Sessão em comum. Seria mais simples, mas o app não saberia que duas pessoas viram a mesma exibição, e perderia o vocabulário que a Camila usa com os amigos.

## Consequências
- O modelo tem uma entidade a mais (Sessão entre Sala e Registro).
- Abre espaço para recursos sociais no futuro ("quem estava na mesma sessão que eu").
