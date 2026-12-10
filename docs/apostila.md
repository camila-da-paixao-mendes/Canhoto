# Apostila do Canhoto

Resumo do que aprendi construindo o Canhoto. Atualizado em 01/12/2026.

> **Atenção:** em 01/12/2026 o código passou para o inglês (ver a seção 11). Os exemplos desta apostila escritos antes disso usam os nomes antigos em português: `Usuario` agora é `User`, `UsuarioService` é `UserService`, `cadastrar` é `register`, e assim por diante.

---

## 1. O jeito de trabalhar (skills do Matt Pocock)

As skills são roteiros que o Claude segue. A ordem que usamos:

| Skill | Para que serve | O que gerou |
|---|---|---|
| `ask-matt` | Mapa: diz qual skill usar em cada momento | A escolha do caminho |
| `grill-with-docs` | Entrevista em rodadas para tomar as decisões do app | `GLOSSARY.md` e `docs/adr/` |
| `to-spec` | Junta as decisões num plano | `.scratch/etapa-1-nucleo/spec.md` |
| `to-tickets` | Quebra o plano em tarefas pequenas | `.scratch/etapa-1-nucleo/issues/` |
| `tdd` | Roteiro para programar com testes primeiro | O código |

- **Glossário**: o vocabulário do app. Todo mundo (eu, o Claude, outro dev) usa as mesmas palavras com o mesmo sentido.
- **ADR**: uma "ata de decisão". Registra o que foi decidido, por quê e o que ficou de fora. Só para decisões difíceis de desfazer.
- **Tarefa em fatia vertical**: cada tarefa atravessa todas as camadas (menu, Serviço, repositório, testes), mas é pequena. Ao terminar, já dá para usar e mostrar.

---

## 2. Git e GitHub

- **Commit**: guarda uma versão do projeto no histórico do meu computador, com uma mensagem dizendo o que mudou.
- **Push**: envia os commits para o GitHub.
- **Pull**: traz para o meu computador o que está no GitHub.
- **Clone**: baixa o projeto inteiro do GitHub pela primeira vez (IntelliJ: File → New → Project from Version Control).
- Regra de ouro trabalhando em dois computadores: **push antes de sair, pull antes de começar**.
- O Git **ignora pastas vazias**: um pacote sem nenhuma classe não vai para o GitHub.
- Não colocar o projeto no OneDrive: a sincronização pode corromper a pasta `.git`. O GitHub já faz esse papel.
- Mensagens de commit com prefixo (escolhi escrever em inglês):
  - `feat:` funcionalidade nova
  - `docs:` documentação
  - `build:` configuração de build e dependências
  - `chore:` manutenção geral

---

## 3. Maven e o `pom.xml`

O `pom.xml` é escrito em **XML**: etiquetas que abrem e fecham (`<caixa>` ... `</caixa>`), uma dentro da outra.

Para usar uma biblioteca, declaro ela em `<dependencies>` e o Maven baixa sozinho:

```xml
<dependencies>
    <dependency>
        <groupId>org.junit.jupiter</groupId>   <!-- quem fez -->
        <artifactId>junit-jupiter</artifactId> <!-- o nome -->
        <version>5.13.4</version>               <!-- a versão -->
        <scope>test</scope>                     <!-- só usado nos testes -->
    </dependency>
</dependencies>
```

- Depois de mudar o `pom.xml`: aba **Maven** → botão de recarregar. Até baixar, o IntelliJ marca a dependência como "not found".
- **`mvn test`** (aba Maven → Lifecycle → test): compila o código e os testes e roda **todos** os testes. `BUILD SUCCESS` = tudo passou. É o mesmo comando que qualquer computador usa, não depende do IntelliJ.

---

## 4. JDK

- O **JDK** é o kit que compila e roda Java. O projeto usa o **Java 21** (versão LTS, de suporte longo), porque é o que o `pom.xml` diz.
- O IntelliJ guarda um "cadastro" de cada JDK. O aviso *"Project JDK is misconfigured"* apareceu porque o cadastro do JDK 21 estava vazio por dentro. Solução: em File → Project Structure → SDKs, remover e adicionar de novo apontando para a pasta do JDK.

---

## 5. Organização das pastas e pacotes

- `src/main/java`: o código do programa.
- `src/test/java`: o código dos testes. Não vai para o programa final.
- **Pacote** = pasta de classes. `br.com.camila.sessoes.model` = pastas `br/com/camila/sessoes/model`.
- O nome começa com um domínio ao contrário (`br.com.camila`) para não colidir com o de outras pessoas.
- O teste fica no mesmo pacote da classe que ele testa, só que em `src/test/java`.

---

## 6. Arquitetura em camadas

Muito comum no mercado (no Spring Boot é *Controller → Service → Repository*).

| Camada | Pacote | O que faz | O que NÃO faz |
|---|---|---|---|
| Menu do terminal | (raiz) | Lê o que a pessoa digita e chama o Service | Não decide regra |
| Service | `service` | As **regras** do app (nome não pode repetir, etc.) | Não sabe onde os dados ficam |
| Repository | `repository` | **Guarda e busca** dados | Não sabe regra nenhuma |
| Model | `model` | As classes do glossário (Usuario, Cinema, Sala...) | |

Vantagem: na etapa 2 troco o repositório da memória pelo Supabase, e na etapa 3 troco o menu por uma API. O Service continua igual.

### Injeção de dependência

```java
UsuarioRepositoryEmMemoria repositorio = new UsuarioRepositoryEmMemoria();
UsuarioService service = new UsuarioService(repositorio);
```

O `UsuarioService` **recebe** o repositório pelo construtor, em vez de criar um lá dentro. Assim quem usa o Service escolhe qual repositório ele usa: o teste passa o de memória, a etapa 2 vai passar o do Supabase.

### Interface

```java
public interface UsuarioRepository {
    void salvar(Usuario usuario);
    List<Usuario> listarTodos();
}
```

- Uma interface lista métodos **sem corpo**: diz **o que** fazer, não **como**.
- Uma classe assina com `implements UsuarioRepository` e é obrigada a implementar todos os métodos.
- O atributo do Service tem o **tipo da interface**, para aceitar qualquer implementação.

---

## 7. Testes e TDD

### O ciclo

1. 🔴 Escrevo um teste para algo que ainda não existe. Ele falha (em Java, às vezes nem compila: isso também é vermelho).
2. 🟢 Escrevo **só** o código necessário para ele passar.
3. Repito, uma coisa por vez.

### Por que começar pelo teste

- Me obriga a decidir **o que** quero (o que peço e o que espero receber) antes de **como** fazer.
- Sei quando acabei: ficou verde, acabou.
- Vira uma rede de segurança: se eu quebrar uma regra no futuro, o teste avisa.
- É importante ver o teste falhar pelo menos uma vez. Se nunca vi vermelho, não sei se ele é capaz de pegar um erro.

### Onde testar

- Os testes chamam **só o Service**, usando o repositório em memória de verdade.
- Testam **comportamento** ("cadastrar duas vezes o mesmo nome dá erro"), não detalhes internos ("o dado está na posição 3 da lista"). Assim posso reorganizar o código por dentro sem quebrar os testes.
- O menu é testado na mão, usando o programa.

### JUnit

```java
class UsuarioServiceTest {

    @Test
    void cadastraUsuarioComNomeNovo() {
        // Preparar
        UsuarioService service = new UsuarioService(new UsuarioRepositoryEmMemoria());

        // Agir
        service.cadastrar("Camila");

        // Conferir
        List<Usuario> usuarios = service.listar();
        assertEquals(1, usuarios.size());
        assertEquals("Camila", usuarios.get(0).getNome());
    }
}
```

- `@Test`: marca o método como teste. Sem ela, o JUnit ignora.
- `assertEquals(esperado, obtido)`: sempre **primeiro o esperado**, depois o que o código produziu.
- Nome da classe termina em `Test`; nome do método descreve o comportamento testado.
- Formato **Preparar, Agir, Conferir**, separado por linhas em branco.

---

## 8. Java que usei

### Ler o teclado

```java
Scanner entrada = new Scanner(System.in);
String opcao = entrada.nextLine().trim();
// ...
entrada.close();
```

- `nextLine()` lê a linha inteira como **texto**. Melhor que ler número direto: se a pessoa digitar uma letra, não quebra o programa.
- `trim()` tira os espaços do começo e do fim (`" 0 "` vira `"0"`).
- `close()` fecha o Scanner quando não vou mais usar. Boa prática para qualquer "recurso" aberto.

### `switch`

Forma clássica: **precisa de `break`**. Sem ele, o Java continua executando os `case` de baixo (isso se chama *fall-through*).

```java
switch (opcao) {
    case "0":
        rodando = false;
        break;
    default:
        System.out.println("Opção inválida");
}
```

Forma com seta (Java 14+): **não tem fall-through**, não precisa de `break`. Mais de uma linha vai entre `{ }`.

```java
switch (opcao) {
    case "0" -> rodando = false;
    default -> System.out.println("Opção inválida");
}
```

### Encapsulamento e `final`

```java
public class Usuario {
    private final String nome;

    public Usuario(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
```

- `private`: só a própria classe mexe no atributo.
- O nome é obrigatório na criação (vem no construtor).
- Só tem `get`, sem `set`: o nome não muda.
- `final`: o compilador **proíbe** mudar o atributo depois do construtor.

### Listas

- `List<Usuario>`: uma lista que só aceita `Usuario`. O `<...>` diz o tipo do conteúdo.
- `new ArrayList<>()`: cria uma lista de verdade.
- `size()` dá o tamanho; `get(0)` pega o primeiro (a contagem começa no 0).

### Comparar textos: `.equals()`, nunca `==`

```java
if (item.getNome().equals(nome)) { ... }
```

`==` em objetos (e `String` é objeto) confere se é **o mesmo objeto na memória**, não se o conteúdo é igual. Às vezes funciona por acaso, e o erro fica difícil de achar. Para comparar conteúdo, sempre `.equals()`.

### Exceções: `throw` e `try/catch`

Lançar (no Service, quando uma regra é quebrada):

```java
throw new IllegalArgumentException("Já existe um usuário com esse nome.");
```

- `throw` interrompe o método na hora: nada depois dele roda.
- `IllegalArgumentException` já vem no Java e quer dizer "o argumento passado não é válido".

Pegar (no menu, para o programa não quebrar):

```java
try {
    service.cadastrar(nome);
    System.out.println("Usuário cadastrado!");
} catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
}
```

- Se der tudo certo no `try`, o `catch` é ignorado.
- Se a exceção for lançada, o Java pula direto para o `catch` e o programa continua.
- `e.getMessage()` devolve o texto escrito no `throw`: a mensagem fica num lugar só, no Service.

### Testar que uma exceção acontece

```java
assertThrows(IllegalArgumentException.class, () -> service.cadastrar("Camila"));
```

- `assertThrows` passa se o código lançar aquela exceção, e falha se não lançar.
- `() -> ...` é uma **lambda**: um pedaço de código guardado para rodar depois. O `assertThrows` precisa dela para ele mesmo rodar o código e ver se a exceção aparece.

### Polimorfismo

```java
private final UsuarioRepository repositorio; // tipo da interface
```

Uma variável do tipo de uma interface aceita objetos de **qualquer classe que a implemente**. Hoje o Service recebe o `UsuarioRepositoryEmMemoria`; na etapa 2 vai receber um repositório do Supabase, sem mudar nada no Service. Se o tipo fosse a classe de memória, a do Supabase não seria aceita.

### Devolver cópia da lista

```java
return List.copyOf(usuarios);
```

Devolver a lista do atributo deixaria quem recebe fazer `.add()` ou `.clear()` nela por fora. `List.copyOf` devolve uma cópia que não pode ser alterada.

### Onde criar objetos que precisam durar

O `UsuarioService` é criado **antes** do `while` do menu. Se fosse dentro, cada volta do laço criaria um repositório novo e vazio, e os cadastros sumiriam.

### Boas práticas

- Não mostrar no menu opções que ainda não funcionam.
- **Ctrl + Alt + L** no IntelliJ arruma recuos e espaços.
- Linha em branco entre o `package` e os `import`.

---

## 9. Modelagem de dados

### Os três níveis

1. **Conceitual** (DER): quais coisas existem e como se relacionam. Feito na entrevista.
2. **Lógico**: tabelas, colunas, chaves. Desenhado no drawDB: [modelo-de-dados.png](modelo-de-dados.png).
3. **Físico**: o SQL de verdade (`CREATE TABLE`). Etapa 2.

### Relacionamentos em tabelas

- **1 : N**: o lado N ganha uma coluna com o `id` do lado 1, a **chave estrangeira** (FK). Ex.: `sala.cinema_id`.
- **N : N**: vira uma **tabela no meio** com as duas FKs. Ex.: `sala_tipo_de_sala` (`sala_id`, `tipo_sala_id`). A chave primária dela é o **par** das duas colunas, então a mesma sala não recebe o mesmo tipo duas vezes.
- **Índice único**: garante que um valor (ou par de valores) não se repita. Ex.: `usuario.nome`; o par `usuario_id` + `sessao_id` no registro; o par `sala_id` + `data_hora` na sessão.
- **Herança de tabelas** (opção "Herda" do drawDB): uma tabela ganha as colunas de outra, como herança na POO. Não usamos: no Canhoto nada "é um tipo de" outra coisa.

### Tipos de coluna

| Tipo | Para que | Exemplo |
|---|---|---|
| `INTEGER` | Número inteiro | `id`, `ano` |
| `VARCHAR(n)` | Texto curto, até n letras | `nome`, `cidade` |
| `CHAR(1)` | **Uma letra só** (cuidado!) | |
| `TEXT` | Texto longo, sem limite | `comentario` |
| `DECIMAL` | Número com vírgula | `latitude`, `nota` (3,5) |
| `TIMESTAMP` | Data e hora juntas | `data_hora` |

- Coluna **nullable** (o "?" no drawDB) = pode ficar vazia. Só para o que é opcional.
- Nomes em minúsculo com `_`, sem espaço e sem acento (`tipo_de_sala`, `endereco`).
- Senha **nunca** se guarda pura: só o hash (`senha_hash`).

---

## 10. O vocabulário do Canhoto

Detalhes em [GLOSSARY.md](../GLOSSARY.md). O mais importante:

- **Sessão** é a exibição: um Filme numa Sala, numa data e hora. É **compartilhada**: eu e meu amigo na mesma exibição estamos na mesma Sessão.
- **Registro** é a **minha** participação numa Sessão: meu assento, minha nota, meu comentário.
- A **nota da sala** é a média das notas de todos os Registros. É calculada, nunca digitada.

---

## 11. Código em inglês

Decidi escrever o código em inglês porque é o padrão no mercado, inclusive fora do Brasil: qualquer dev do mundo lê `UserService.register()`. Os documentos de planejamento continuam em português, e o [glossário](../GLOSSARY.md) mostra o nome em inglês de cada termo.

| Português | No código |
|---|---|
| Usuário | `User` |
| Cinema | `Cinema` |
| Sala | `Auditorium` |
| Tipo de sala | `AuditoriumType` |
| Filme | `Movie` |
| Sessão | `Screening` |
| Registro | `Entry` |
| cadastrar / listar | `register` / `listAll` |
| salvar / listar todos (repositório) | `save` / `findAll` |
| repositório em memória | `InMemoryUserRepository` |

Por que esses nomes:

- **`Movie`** e não *film*: é o nome que a API do TMDB usa (`/movie/{id}`), e o app vai se ligar a ela no futuro.
- **`Auditorium`** e não *theater*: nos EUA, *theater* é o **prédio inteiro** (a rede AMC se chama "AMC Theatres"), ou seja, o nosso `Cinema`. A sala, a AMC chama de *auditorium*. E ainda se parece com "auditório".
- **`Screening`**: é exatamente "a exibição de um filme num horário", o sentido da nossa Sessão.
- **`save`** e **`findAll`**: são os nomes que o Spring usa nos repositórios.
- Em inglês, o adjetivo vem antes: `InMemoryUserRepository`, e não *UserRepositoryInMemory*.
- Os textos que aparecem na tela continuam em português. No futuro, eles saem do código para arquivos de tradução, e a pessoa escolhe o idioma.

Para renomear no IntelliJ sem quebrar nada: clicar no nome e apertar **Shift + F6**. Ele troca em todos os arquivos de uma vez. Depois, rodar os testes: se continuam verdes, a troca não quebrou nada.

---

## 12. Ticket 03: Cinema com Salas

### `enum`: lista fixa de valores

```java
public enum AuditoriumType { IMAX, XD, VIP, FOUR_DX }
```

Um `enum` é um tipo que só aceita os valores da lista. Não dá para escrever `"imax"` ou `"Imax"` errado: ou é `AuditoriumType.IMAX`, ou não compila. Nome de valor não pode começar com número, por isso `FOUR_DX` e não *4DX*.

### `Set`: coleção sem repetição

- `Set.of(AuditoriumType.IMAX, AuditoriumType.VIP)` cria um Set com esses valores. `Set.of()` cria um Set vazio (sala comum).
- Um `Set` não guarda o mesmo valor duas vezes e não tem ordem. Serve para os tipos da sala: XD duas vezes não faz sentido.
- `Set.copyOf(types)` no construtor da `Auditorium` guarda uma cópia que não pode ser alterada, igual ao `List.copyOf` do repositório.
- `isEmpty()` devolve `true` quando não tem nada dentro.

### Variável de objeto guarda o endereço

`Cinema saoLuiz = new Cinema(...)`: o `new` cria o cinema na memória e a variável guarda **onde** ele está, não uma cópia. Quando a lista do repositório recebe esse cinema, ela guarda o mesmo endereço. Por isso o `listByCinema` compara com `==`: a pergunta é "é o mesmo cinema?".

### Método que devolve o que criou

```java
public Cinema register(...) {
    Cinema cinema = new Cinema(...);
    repository.save(cinema);
    return cinema;
}
```

Com `void`, quem chama fica sem o objeto. Devolvendo o cinema, dá para guardar numa variável e cadastrar as salas dele logo em seguida. Quem não precisa do retorno simplesmente ignora.

### Filtrar uma lista

```java
List<Auditorium> byCinema = new ArrayList<>();   // antes do for: uma lista só
for (Auditorium auditorium : listAll()) {
    if (auditorium.getCinema() == cinema) {
        byCinema.add(auditorium);
    }
}
return byCinema;                                 // depois do for
```

Erro que cometi: criar a lista **dentro** do `for`. Assim cada volta cria uma lista nova e vazia, e nada se acumula.

### Não guardar a lista num atributo

Chamar `listAll()` dentro de cada método garante a lista atual. Se ela fosse um atributo, seria lida uma vez e ficaria velha.

### Método `static` no `Main`

O `seedCinemas` é `static` porque é chamado de dentro do `main`, que é `static`. Ele recebe os Services pelos parênteses porque eles foram criados dentro do `main` e só existem lá. Dados iniciais (*seed*) não têm try/catch: se derem erro, é engano no código, e o programa parar mostra na hora.

### Operador ternário

```java
auditorium.getTypes().isEmpty() ? "Comum" : auditorium.getTypes()
```

`condição ? valorSeSim : valorSeNão` é um `if/else` que devolve um valor. Bom para escolher entre dois valores numa linha. Para coisas maiores, `if/else` normal fica mais fácil de ler.

### Testes

- Um teste, um comportamento. O nome diz qual: `rejectsDuplicateAuditoriumNameInSameCinema`.
- Comparar o que tem o mesmo tipo: `assertEquals(1, lista.size())`, e não `assertEquals(1, lista)`.
- Às vezes é preciso dois asserts: `size()` igual a 1 prova que veio **só** uma sala; `get(0).getName()` prova que é a certa.
- Teste sem `assert` também vale: `allowsSameAuditoriumNameInDifferentCinemas` passa se nenhuma exceção acontecer.
- No teste, o objeto que não é o foco pode ser criado direto (`new Cinema(...)`), sem passar pelo Service dele.

---

## 13. Ticket 04: Filme

Neste ticket o código foi escrito pelo Claude, a pedido meu, porque é o mesmo molde do Usuário e do Cinema. O que apareceu de novo:

### Transformar texto em número

```java
int year = Integer.parseInt(yearText);
```

O `nextLine()` sempre devolve texto. O `Integer.parseInt` transforma `"2021"` em `2021`. Se a pessoa digitar `"abc"`, ele lança `NumberFormatException`.

### Dois `catch` e a ordem deles (esse trecho saiu do menu e volta no ticket 05)

```java
try {
    int year = Integer.parseInt(yearText);
    movieService.register(title, year);
} catch (NumberFormatException e) {
    System.out.println("O ano precisa ser um número, como 2021.");
} catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
}
```

O `NumberFormatException` é um tipo **especial** de `IllegalArgumentException` (ele herda dela). O Java testa os `catch` de cima para baixo e usa o primeiro que serve. Por isso o mais específico vem primeiro: se o `IllegalArgumentException` viesse antes, ele pegaria os dois erros, e a mensagem do ano em letras sairia em inglês ("For input string: abc").

### Constante: `static final`

```java
private static final int FIRST_MOVIE_YEAR = 1888;
```

- `final`: o valor nunca muda.
- `static`: pertence à classe, não a cada objeto; existe uma só.
- Nome em MAIÚSCULAS com `_`: é o costume do Java para constantes.

Dar nome ao número explica o que ele é. Um `1888` solto no `if` obriga quem lê a adivinhar.

### Ano atual

`Year.now().getValue()` (de `java.time.Year`) devolve o ano de hoje como `int`. Assim a regra "não pode ser no futuro" continua certa no ano que vem, sem mexer no código.

### Comparar duas coisas ao mesmo tempo

```java
if (movie.getTitle().equalsIgnoreCase(title) && movie.getYear() == year)
```

Filme repetido é **título e ano** iguais. Para `int`, o `==` compara o valor (números não são objetos, então não existe o problema de endereço).

## 14. Ticket 05: Registrar uma Sessão

Eu escrevi o `EntryService` com /tdd e o menu `[3]`. O Claude fez a troca para buscas no repositório e me explicou linha por linha. O que apareceu de novo:

### Sessão compartilhada: procurar antes de criar

```java
Screening screening;
Optional<Screening> existing = screeningRepository.findByAuditoriumAndStartTime(auditorium, startTime);
if (existing.isPresent()) {
    screening = existing.get();
    if (screening.getMovie() != movie) {
        throw new IllegalArgumentException("Nessa sala e horário já existe uma sessão de " + screening.getMovie().getTitle() + ".");
    }
} else {
    screening = new Screening(auditorium, movie, startTime);
    screeningRepository.save(screening);
}
```

- A Sessão é identificada por **Sala + data e hora** (ADR 0001). Se já existe, o Registro entra nela; se não, ela é criada e salva.
- `Screening screening;` sem valor: o compilador garante que os dois caminhos do `if/else` dão um valor antes de ela ser usada.
- `get()` só depois de `isPresent()`: num `Optional` vazio, `get()` lança `NoSuchElementException`.
- O objeto `Screening` nasce **dentro do Service**, quando o `Main` chama `entryService.register(...)`. O `Main` só junta o que foi digitado.

### Buscas ficam no repositório (para escalar)

O Service não percorre `findAll()`. Ele pede ao repositório o que precisa:

- `MovieRepository.findByTitleAndYear` → `Optional<Movie>`
- `ScreeningRepository.findByAuditoriumAndStartTime` → `Optional<Screening>`
- `EntryRepository.existsByUserAndScreening` → `boolean` (só preciso saber **se** existe)

Hoje o repositório em memória percorre a lista. Na etapa 2, o do banco faz uma consulta com índice, e o Service não muda.

### Achar ou cadastrar: `findOrRegister`

Ao registrar, a pessoa digita título e ano. Se o Filme já existe, ele é reaproveitado; se não, é cadastrado ali mesmo, com as mesmas regras do `register`.

### Data e hora: `LocalDateTime`

```java
LocalDateTime startTime = LocalDateTime.parse(text, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
```

- `MM` maiúsculo é mês, `mm` minúsculo é minuto, `HH` é hora de 0 a 23.
- Texto fora do formato lança `DateTimeParseException` (não é `IllegalArgumentException`, precisa de `catch` próprio).
- `startTime.isAfter(LocalDateTime.now())` recusa sessão no futuro.

### Ler escolhas no terminal sem quebrar

- `nextInt()` deixa o Enter guardado no `Scanner`, e o próximo `nextLine()` lê vazio. Por isso uso sempre `nextLine().trim()` + `Integer.parseInt`.
- `readChoice(input, max)` repete a pergunta até vir um número entre 1 e `max`. O aviso fica **depois** do `try/catch`, para aparecer tanto com letra quanto com número fora da lista.
- `break` sai do laço ou `switch` **mais próximo**: dentro do `while` do ano, sai só do `while`; num `case`, sai do `switch` e volta ao menu.
- Assento vazio vira `null` **no Service** (`seat != null && seat.isBlank()`: o teste de `null` vem primeiro, senão `isBlank()` dá `NullPointerException`). Regra no Service vale para qualquer tela.

### Enum com texto de exibição

```java
FOUR_DX("4DX");
private final String label;
AuditoriumType(String label) { this.label = label; }
```

Cada valor do enum chama o construtor com o seu texto. O menu mostra `getLabel()` em vez do nome Java.

### Revisão no fim do ticket

O /code-review olha dois lados separados: **Padrões** (o código segue as regras do projeto?) e **Spec** (faz o que o ticket pede?).

## 15. Ticket 06: Nota e comentário

Eu escrevi os testes e o `edit` com /tdd. O Claude me passou pronto o que era novo (`BigDecimal`, `readRating`, `describeEntry`) e corrigiu o `blankToNull` e a opção `[4]` do menu. O que apareceu de novo:

### `BigDecimal`: número decimal sem erro de arredondamento

O `double` guarda números em base 2, e muitas frações decimais não cabem exatas nele (`0.1 + 0.2` dá `0.30000000000000004`). O `BigDecimal` guarda o número decimal exato.

- Criar **a partir de texto**: `new BigDecimal("4.5")`. Com `new BigDecimal(4.5)` ele herda a imprecisão do `double`.
- Não usa `<`, `>` nem `%`: usa `compareTo` (negativo se menor, zero se igual, positivo se maior) e `remainder` (o resto da divisão).
- Comparar com `compareTo(...) == 0`, não com `equals`: para o `BigDecimal`, `0.0` e `0` têm número de casas diferente, e o `equals` diz que são diferentes.
- Nota opcional: `null` quer dizer "sem Nota", igual ao assento.

```java
private void validateRating(BigDecimal rating) {
    if (rating == null) {
        return;
    }
    if (rating.compareTo(MIN_RATING) < 0 || rating.compareTo(MAX_RATING) > 0) {
        throw new IllegalArgumentException("A nota vai de 0,5 a 5.");
    }
    if (rating.remainder(RATING_STEP).compareTo(BigDecimal.ZERO) != 0) {
        throw new IllegalArgumentException("A nota vai de meia em meia estrela (ex.: 3, 3,5, 4).");
    }
}
```

`4,5 / 0,5` dá 9 com resto 0; `4,3 / 0,5` dá 8 com resto 0,3. Resto diferente de zero = fora dos passos de meia estrela.

### Validar antes de mudar qualquer coisa

O `validateRating` é a **primeira** linha do `register`. Se ficasse depois, o `register` já teria salvo uma Sessão nova antes de recusar a Nota. No `edit`, a checagem de dono e a da Nota vêm antes dos setters: se algo der erro, o Registro fica como estava.

### Campos, constantes e onde eles ficam

- Todo campo e todo método fica **dentro** das chaves da classe. Fora delas, o Java 21 dá o erro "Compact source files are not supported".
- `user` e `screening` continuam `final` (não mudam depois de criados); `seat`, `rating` e `comment` deixaram de ser `final` e ganharam setters, porque o `edit` muda os três.

### Método que devolve o resultado

```java
private String blankToNull(String text) {
    if (text != null && text.isBlank()) {
        return null;
    }
    return text;
}
```

Meu primeiro jeito era `void` e fazia `parameter = null` lá dentro. Não funciona: o método recebe uma **cópia** da referência, e trocar o parâmetro não muda a variável de quem chamou. Por isso ele **devolve** o texto e quem chama guarda: `seat = blankToNull(seat);`.

### O menu não muda o modelo direto

Na opção `[4]`, eu tinha feito `entry.setRating(...)` direto no `Main`. Isso pulava o `EntryService`, e Nota 6 era gravada. Agora o menu sempre chama `entryService.edit(...)`, dentro de `try/catch`, e quem garante a regra é o Serviço. Mesmo com um dropdown numa tela futura, a regra continua no Serviço, porque alguém pode mandar dados sem passar pela tela.

### Listar os Registros de um Usuário

`EntryRepository.findByUser(user)` e `EntryService.listByUser(user)`, no mesmo esquema das buscas do ticket 05: o menu não filtra `listAllEntries()`. Esse método volta no ticket 07 (histórico).

### Nota com vírgula no terminal

`new BigDecimal(text.replace(",", "."))`: o `BigDecimal` só entende ponto. Texto que não é número lança `NumberFormatException`, igual ao `Integer.parseInt`. A faixa de 0,5 a 5 **não** é conferida no menu, só no Serviço.

### Menu mínimo

A interface visual vai substituir o `Main`. Por isso o menu fica só com o necessário para eu conferir as regras na mão; o esforço vai para o Serviço e os testes, que são o que fica.
