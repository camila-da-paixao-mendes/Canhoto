# 0002. Acesso a dados atrás de uma interface de repositório

Data: 2026-11-27 · Status: aceita

## Contexto
O projeto é feito em etapas. A etapa 1 é o núcleo em Java puro pelo terminal; o banco (Supabase, via JDBC) só chega na etapa 2.

## Decisão
- O código que salva e busca dados fica atrás de **interfaces de repositório** (ex.: "salvar Sessão", "buscar Sessão por Sala e horário"), sem dizer onde os dados ficam.
- Na etapa 1, a implementação guarda os dados **em memória** (listas). Os dados se perdem ao fechar o programa; alguns cinemas do Rio podem vir cadastrados no código para testar.
- Na etapa 2, uma nova implementação guarda no Supabase. O núcleo (`model` e `service`) não muda.

## Alternativa descartada
Usar o banco desde o começo. Obrigaria aprender as regras do app e o banco ao mesmo tempo, e prenderia o núcleo ao banco.

## Consequências
- Perder os dados ao fechar o programa é esperado na etapa 1.
- Trocar o banco ou o framework no futuro mexe só na implementação do repositório.
