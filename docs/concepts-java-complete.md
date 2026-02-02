# Guia Completo de Conceitos Fundamentais do Java

Bem-vindo ao seu guia definitivo para aprender Java! Este documento foi estruturado para levar você do zero ao nível avançado, com explicacões simples, analogias do dia a dia e muitos exemplos práticos.

---

## Índice

1. [Módulo 1: O Básico (Fundamentos)](#módulo-1-o-básico-fundamentos)
2. [Módulo 2: Orientação a Objetos (O Coração do Java)](#módulo-2-orientação-a-objetos-o-coração-do-java)
3. [Módulo 3: Coleções e Generics (Organizando Dados)](#módulo-3-coleções-e-generics-organizando-dados)
4. [Módulo 4: Tratamento de Erros (Exceções)](#módulo-4-tratamento-de-erros-exceções)
5. [Módulo 5: Java Moderno (Lambdas e Streams)](#módulo-5-java-moderno-lambdas-e-streams)
6. [Módulo 6: Tópicos Avançados (Threads e Concorrência)](#módulo-6-tópicos-avançados-threads-e-concorrência)

---

## Módulo 1: O Básico (Fundamentos)

### 1.1 O que é Java?

Imagine que o computador é um chef de cozinha estrangeiro que não fala sua língua. O **Java** é o livro de receitas escrito em uma linguagem que, com a ajuda de um tradutor (a JVM - Java Virtual Machine), o chef consegue entender e executar em qualquer cozinha (Windows, Mac, Linux).

### 1.2 Variáveis e Tipos de Dados

Variáveis são como **caixas etiquetadas** onde guardamos informações. Em Java, cada caixa tem um formato específico (tipo).

| Tipo      | O que guarda?       | Analogia                   | Exemplo                        |
| --------- | ------------------- | -------------------------- | ------------------------------ |
| `int`     | Números inteiros    | Contagem de dedos          | `int idade = 25;`              |
| `double`  | Números com vírgula | Preço na etiqueta          | `double preco = 19.99;`        |
| `boolean` | Verdadeiro ou Falso | Interruptor de luz         | `boolean estaChovendo = true;` |
| `String`  | Texto               | Um pedaço de papel escrito | `String nome = "Katz";`        |

**Exemplo Prático:**

```java
public class PerfilUsuario {
    public static void main(String[] args) {
        String nome = "Ana";
        int idade = 30;
        double altura = 1.65;
        boolean gostaDeJava = true;

        System.out.println("Usuário: " + nome + ", Idade: " + idade);
    }
}
```

### 1.3 Estruturas de Controle (Decisões e Repetições)

#### If / Else (A Encruzilhada)

O código chega em um ponto e precisa decidir para onde ir.

```java
int bateria = 10;

if (bateria < 20) {
    System.out.println("Ligar modo economia!");
} else {
    System.out.println("Uso normal.");
}
```

#### Loops (Repetições)

Quando você precisa fazer a mesma coisa várias vezes.

* **For:** Quando você sabe quantas vezes vai repetir (ex: contar até 10).
* **While:** Quando você repete *enquanto* algo for verdade (ex: enquanto tiver bateria).

```java
// Contando carneirinhos
for (int i = 1; i <= 5; i++) {
    System.out.println("Carneirinho número " + i);
}
```

---

## Módulo 2: Orientação a Objetos (O Coração do Java)

Java é uma linguagem Orientada a Objetos (POO). Isso significa que modelamos o código pensando em coisas do mundo real.

### 2.1 Classe vs Objeto

* **Classe:** É o **molde** (a planta da casa, a forma de biscoito). Não existe fisicamente, é apenas a definição.
* **Objeto:** É a **instância** (a casa construída, o biscoito assado). É concreto e tem seus próprios dados.

```mermaid
classDiagram
    class Carro {
        Modelo
        Cor
        Acelerar()
    }
    Carro <|-- Ferrari
    Carro <|-- Fusca
```

**Código:**

```java
// O Molde (Classe)
class Carro {
    String cor;
    void acelerar() {
        System.out.println("Vrum vrum!");
    }
}

// O Uso (Objeto)
Carro meuFusca = new Carro(); // Criando um objeto a partir do molde
meuFusca.cor = "Azul";
meuFusca.acelerar();
```

### 2.2 Os 4 Pilares da POO

#### 1. Encapsulamento (Proteção)

É como a caixa preta de um avião ou o cofre de um banco. Você não mexe no dinheiro direto, você usa o caixa eletrônico (métodos).

* **Como fazer:** Deixe os atributos `private` e crie métodos `public` (Getters e Setters) para acessá-los.

#### 2. Herança (Família)

Permite que uma classe "filha" herde características da classe "mãe". Evita repetição de código.

* **Palavra-chave:** `extends`

```java
class Animal {
    void comer() { System.out.println("Comendo..."); }
}

class Cachorro extends Animal { // Cachorro herda de Animal
    void latir() { System.out.println("Au Au!"); }
}
```

#### 3. Polimorfismo (Camaleão)

A capacidade de um objeto assumir várias formas. Um `Cachorro` é um `Cachorro`, mas também é um `Animal`.
Isso permite tratar diferentes objetos de forma genérica.

#### 4. Abstração (Simplificação)

Esconder a complexidade. Quando você dirige, não precisa saber como o motor funciona, só precisa saber usar o volante.

* **Interfaces e Classes Abstratas:** Definem *o que* deve ser feito, mas não *como*.

---

## Módulo 3: Coleções e Generics (Organizando Dados)

Em vez de criar variáveis soltas (`livro1`, `livro2`, `livro3`), usamos Coleções para agrupar objetos.

### 3.1 Principais Coleções

| Coleção  | Estrutura      | Analogia         | Características                                 |
| -------- | -------------- | ---------------- | ----------------------------------------------- |
| **List** | Lista ordenada | Lista de compras | Aceita duplicatas, mantém ordem de inserção.    |
| **Set**  | Conjunto único | Saco de bolinhas | **Não** aceita duplicatas, ordem aleatória.     |
| **Map**  | Chave-Valor    | Dicionário       | Busca rápida por uma chave (ex: CPF -> Pessoa). |

### 3.2 Generics (`<T>`)

Generics são as etiquetas nas caixas das coleções. Elas garantem que você não coloque um Gato em uma lista de Cachorros.

```java
// Lista SEM Generics (Perigoso, aceita qualquer coisa)
List listaBagunçada = new ArrayList(); 
listaBagunçada.add("Texto");
listaBagunçada.add(10); // Mistura tipos

// Lista COM Generics (Seguro)
List<String> nomes = new ArrayList<>();
nomes.add("Katz");
// nomes.add(10); // ERRO! O compilador não deixa, pois só aceita String.
```

---

## Módulo 4: Tratamento de Erros (Exceções)

Erros acontecem. Arquivos somem, internet cai. Em Java, usamos `try-catch` para lidar com isso sem que o programa "capote".

**Analogia:** O `try` é tentar andar na corda bamba. O `catch` é a rede de proteção embaixo.

```java
try {
    // Tente fazer isso (código arriscado)
    int resultado = 10 / 0; 
} catch (ArithmeticException e) {
    // Se der erro, caia aqui (rede de proteção)
    System.out.println("Não é possível dividir por zero!");
} finally {
    // Aconteça o que acontecer, execute isso (ex: limpar a bagunça)
    System.out.println("Operação finalizada.");
}
```

---

## Módulo 5: Java Moderno (Lambdas e Streams)

A partir do Java 8, a linguagem ficou mais funcional e menos verbosa.

### 5.1 Lambda Expressions (`->`)

É uma forma curta de escrever funções anônimas. Pense como uma "nota rápida" em vez de uma "carta formal".

**Antes (Sem Lambda):**

```java
botao.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        System.out.println("Clicou!");
    }
});
```

**Depois (Com Lambda):**

```java
botao.addActionListener(e -> System.out.println("Clicou!"));
```

### 5.2 Streams API

Imagine uma **linha de montagem** de fábrica para seus dados. Você pode filtrar, transformar e empacotar dados de forma fluida.

**Cenário:** Pegar uma lista de nomes, filtrar os que começam com "A", transformar em maiúsculas e imprimir.

```java
List<String> nomes = Arrays.asList("Ana", "Bruno", "Alice", "Carlos");

nomes.stream()
     .filter(n -> n.startsWith("A")) // Passo 1: Filtrar
     .map(String::toUpperCase)       // Passo 2: Transformar (Maiúsculas)
     .forEach(System.out::println);  // Passo 3: Ação Final
```

---

## Módulo 6: Tópicos Avançados (Threads e Concorrência)

### 6.1 O que são Threads?

Threads permitem que seu programa faça **várias coisas ao mesmo tempo** (multitarefa).
Imagine uma cozinha de restaurante:

* **Processador (CPU):** É o fogão.
* **Processo:** É a receita completa sendo feita.
* **Thread:** É cada cozinheiro. Se você tiver apenas 1 cozinheiro (Single Thread), ele tem que cortar a cebola, *depois* fritar a carne, *depois* lavar a louça. Com 3 cozinheiros (Multi-Thread), tudo acontece simultaneamente.

### 6.2 Criando Threads em Java

Existem duas formas principais de criar uma Thread. A mais moderna e comum é usando a interface `Runnable`.

```java
// Forma 1: Usando Lambda (Recomendado para tarefas simples)
Thread thread1 = new Thread(() -> {
    System.out.println("Thread 1: Baixando arquivo...");
    try { Thread.sleep(2000); } catch (InterruptedException e) {} // Simula demora
    System.out.println("Thread 1: Download concluído!");
});

// Forma 2: Implementando Runnable
Runnable tarefa = new Runnable() {
    @Override
    public void run() {
        System.out.println("Thread 2: Enviando e-mail...");
    }
};
Thread thread2 = new Thread(tarefa);

// Iniciando as threads (Elas rodam em paralelo!)
thread1.start();
thread2.start();
System.out.println("O programa principal continua rodando enquanto elas trabalham...");
```

### 6.3 O Problema da Concorrência (Race Condition)

O maior perigo das Threads é quando **duas threads tentam mexer na mesma variável ao mesmo tempo**.
Imagine uma conta bancária conjunta com R$ 100,00.

1. Marido verifica saldo: R$ 100,00.
2. Esposa verifica saldo: R$ 100,00.
3. Marido saca R$ 100,00.
4. Esposa saca R$ 100,00 (Erro! O saldo já deveria ser 0, mas ela viu 100 antes).
5. Prejuízo para o banco.

Isso é chamado de **Condição de Corrida (Race Condition)**.

### 6.4 Solução: Synchronized (Sincronização)

Para resolver isso, usamos a palavra-chave `synchronized`. Ela funciona como uma **tranca na porta do banheiro**. Só uma thread entra por vez.

```java
class ContaBancaria {
    private int saldo = 100;

    // Apenas UMA thread pode executar este método por vez
    public synchronized void sacar(int valor) {
        if (saldo >= valor) {
            System.out.println("Sacando: " + valor);
            saldo = saldo - valor;
        } else {
            System.out.println("Saldo insuficiente!");
        }
    }
}
```

### 6.5 Ciclo de Vida de uma Thread

Uma thread passa por vários estados:

1. **New:** Criada (`new Thread()`), mas ainda não começou.
2. **Runnable:** Pronta para rodar, esperando o processador dar atenção (`start()`).
3. **Running:** Executando o código de fato.
4. **Blocked/Waiting:** Pausada esperando algo (ex: esperando o download terminar ou a tranca do `synchronized` liberar).
5. **Terminated:** Terminou o trabalho e morreu.

### 6.6 ExecutorService (Gerenciando Várias Threads)

Em sistemas reais, criar milhares de threads manualmente (`new Thread()`) é pesado e pode travar o computador.
Usamos um **Pool de Threads** para reaproveitar cozinheiros.

```java
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// Contrata uma equipe fixa de 5 cozinheiros
ExecutorService executor = Executors.newFixedThreadPool(5);

for (int i = 0; i < 100; i++) {
    // Manda 100 tarefas. Os 5 cozinheiros vão pegando uma por uma.
    executor.execute(() -> System.out.println("Processando tarefa..."));
}

executor.shutdown(); // Fecha a cozinha quando terminar as tarefas pendentes
```

---

## Módulo 7: Serialização (Salvando Objetos)

### 7.1 O que é Serialização?
Imagine que você montou um castelo de LEGO incrível (um Objeto complexo na memória RAM). Para transportar esse castelo pelo correio (Rede) ou guardá-lo na gaveta (Disco) sem desmontar, você precisa de um processo especial.

*   **Serialização:** É transformar o Objeto em uma sequência de bytes (um fluxo de dados). É como "congelar" o objeto para transporte ou armazenamento.
*   **Desserialização:** É o processo inverso. Pegar os bytes e reconstruir o Objeto original na memória.

**Para que serve?**
*   Salvar o estado de um jogo.
*   Enviar objetos pela rede (APIs, RMI).
*   Salvar sessões de usuário em servidores web.

### 7.2 A Interface `Serializable`
Para que uma classe possa ser "congelada", ela precisa implementar a interface `java.io.Serializable`. É uma **interface marcadora**, ou seja, não tem métodos para implementar, serve apenas como um "selo de autorização" para a JVM.

```java
import java.io.Serializable;

// 1. Implemente a interface
public class Pessoa implements Serializable {
    private static final long serialVersionUID = 1L; // Explicaremos abaixo
    
    private String nome;
    private int idade;
    
    // Construtores, Getters e Setters...
}
```

### 7.3 O `serialVersionUID`
É como a **versão do DNA** da classe.
Se você serializa uma `Pessoa` (versão 1) e depois muda a classe adicionando um campo novo (versão 2), ao tentar desserializar o objeto antigo com a classe nova, dará erro (`InvalidClassException`).
O `serialVersionUID` garante a compatibilidade. Se o número for o mesmo, a JVM tenta adaptar.

**Boas Práticas:** Sempre declare explicitamente:
`private static final long serialVersionUID = 1L;`

### 7.4 Exemplo Prático: Salvando em Arquivo

**Serializando (Gravando):**
```java
import java.io.*;

Pessoa p = new Pessoa("Katz", 30);

try (FileOutputStream fileOut = new FileOutputStream("pessoa.ser");
     ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
     
    out.writeObject(p); // A mágica acontece aqui!
    System.out.println("Objeto salvo em pessoa.ser");
    
} catch (IOException i) {
    i.printStackTrace();
}
```

**Desserializando (Lendo):**
```java
Pessoa p = null;

try (FileInputStream fileIn = new FileInputStream("pessoa.ser");
     ObjectInputStream in = new ObjectInputStream(fileIn)) {
     
    p = (Pessoa) in.readObject(); // Lê e converte de volta (Cast)
    System.out.println("Nome recuperado: " + p.getNome());
    
} catch (IOException | ClassNotFoundException i) {
    i.printStackTrace();
}
```

### 7.5 Cuidados e Segurança
1.  **Transient:** Se um campo não deve ser salvo (ex: senhas, conexões abertas), use a palavra-chave `transient`.
    `private transient String senha;` // Não será serializado (volta como null).
2.  **NotSerializableException:** Acontece se você tentar serializar um objeto que tem dentro dele outro objeto que *não* é serializável.
3.  **Segurança:** Desserializar dados de fontes desconhecidas é perigoso! Hackers podem enviar "bytes maliciosos" que executam código ao serem reconstruídos. Use JSON/XML para APIs públicas ao invés de Serialização Java nativa.

---

## Exercícios Práticos para Fixação

1. **Calculadora Simples:** Crie uma classe que receba dois números e uma operação (+, -, *, /) e retorne o resultado. Trate a divisão por zero com `try-catch`.
2. **Gerenciador de Tarefas:** Use uma `List<String>` para adicionar, remover e listar tarefas do dia a dia.
3. **Filtro de Produtos:** Crie uma classe `Produto` (nome, preco). Crie uma lista de produtos e use `Stream` para filtrar apenas os produtos com preço acima de R$ 50,00.

---

## Boas Práticas (Dicas de Ouro)

1. **Nomes Significativos:** Use nomes claros. `calculaImpostoRenda()` é melhor que `calc()`.
2. **Mantenha Simples (KISS):** Não complique se não precisar.
3. **Use DTOs:** Não exponha suas Entidades de banco de dados diretamente na API (como vimos no seu projeto!).
4. **Estude os Erros:** Leia as mensagens de erro (Stack Traces), elas dizem exatamente onde o problema está.

---
*Documento gerado via Trae AI para estudos de Java Spring Boot.*
