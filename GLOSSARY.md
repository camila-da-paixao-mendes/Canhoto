# Glossário: Canhoto

O código é em inglês: cada termo traz entre parênteses o nome usado no código.

**Cinema** (`Cinema`): um local de exibição, identificado pelo nome com a unidade ("Kinoplex São Luiz"). Guarda endereço, cidade, latitude e longitude (para o pino no mapa). Tem uma ou mais Salas.

**Sala** (`Auditorium`): uma sala de um Cinema, com o nome que o cinema dá ("Sala 4"). Pertence a exatamente um Cinema. Pode ter um ou mais Tipos de sala. No futuro: sistema de som e formato de tela.

**Tipo de sala** (`AuditoriumType`): valor de uma lista fixa (IMAX, XD, VIP...). Sala sem tipo é sala comum. 3D não é tipo de sala.

**Filme** (`Movie`): título e ano. Na etapa 1 é digitado à mão.

**Sessão** (`Screening`): uma exibição de um Filme em uma Sala, numa data e hora de início. É compartilhada: todos que estavam lá estão na mesma Sessão. Identificada por Sala + data e hora de início. Só existem as Sessões que alguém registrou, e só no passado. No futuro: 2D/3D, tecnologia de projeção, dublado/legendado.
_Evitar_: usar "sessão" para a ida pessoal de alguém (isso é Registro).

**Registro** (`Entry`): a participação de um Usuário em uma Sessão. Guarda assento (`seat`, texto, ex. "F12"), nota (`rating`) e comentário (`comment`), todos opcionais. Cada Usuário tem no máximo um Registro por Sessão.

**Nota** (`rating`): de 0,5 a 5, em meias estrelas. Avalia a experiência na sala, não o filme.

**Nota da sala** (`auditorium rating`): média das Notas de todos os Registros nas Sessões daquela Sala. É calculada, nunca digitada.

**Usuário** (`User`): quem faz Registros. Na etapa 1 tem só um nome (`name`), que não pode ficar vazio nem repetir (a comparação ignora maiúsculas e espaços nas pontas; o nome é mostrado como foi digitado). Senha e login na etapa 5.
