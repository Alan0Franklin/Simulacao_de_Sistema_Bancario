#  Simulação de Sistema Bancário
Um sistema para gerenciar as contas de clientes de um sistema bancário hipotético. O sistema é capaz de criar diferentes tipos de contas, processar transações financeiras básicas (depósito, saque, transferência) e calcular tributos específicos. É uma estrutura flexível que permite, no futuro, adicionar novos tipos de contas (como Conta Salário ou Conta Investimento) com o mínimo de alteração no código.

## Sumário

- [1. Estrutura](#1-estrutura)
- [2. Descrição das Classes](#2-descricao_das_classes)


## Estrutura <a name="1-estrutura"></a>
```
Simulacao_de_Sistema_Bancario/
├── src/
│   └── com/exemplo/banco/
│       ├── Conta.java
│       ├── ContaCorrente.java
│       ├── ContaPoupanca.java
│       ├── ITributavel.java
│       └── Main.java
├── .gitignore
└── README.md
```


## Descrição das Classes <a name="2-descricao_das_classes"></a>

### a) public interface ITributavel
Interface `ITributavel` que serve para definir que classes que implementem-no devem também implementar seu método `double calculaTributos()`.

#### -> double calculaTributos()
Método para calcular os tributos a ser recolhido de uma entidade tributável - este último sendo a classe que irá implementá-lo -. Ele deve retornar o custo do tributo em formato de número flutuante.

---

### b) public abstract class Conta
Classe abstrata `Conta` que serve como classe pai para os tipos de contas (`Corrente`, `Poupanca`, entre outros) da empressa de logística hipotética.
- private static int `nextnum`: Número inteiro que se mantém estático para todos os objetos da classe `Conta`, é o que permite o programa gerar `numero`'s sequenciais para cada `Conta`, começando em 101.
- protected int `numero`: Número inteiro que representa o número de identificação da conta.
- protected String `nome_cliente`: String que representa o nome do titular da conta.
- protected double `saldo`: Número flutuante que representa o saldo atual da conta, sempre começa em 0.
- protected String `tipo_conta`: String que representa o tipo da conta.

#### -> public Conta(String nome_cliente)
Construtor para criar um objeto `Conta` que autoincrementa o `numero` com ajuda do `nextnum`, além de atribuir o `nome_cliente` ao atributo do objeto `Conta`.
- String `nome_cliente`: String o qual deseja-se definir como nome do titular daquela conta.

#### -> public int getNumero()
Método para acessar o atributo `numero` da conta. Retornando o número de identificação daquela conta em formato de número inteiro.

#### -> public String getNome_cliente()
Método para acessar o atributo `nome_cliente` da conta. Retornando o nome do titular daquela conta em formato de String.

#### -> public double getSaldo()
Método para acessar o atributo `saldo` da conta. Retornando o saldo atual daquela conta em formato de número flutuante.

#### -> public String getTipo_conta()
Método para acessar o atributo `tipo_conta` da conta. Retornando o tipo daquela conta em formato de String.

#### -> public boolean depositar(double valor)
Método para deposita um `valor`, aumentando o `saldo` da conta, e se o valor for nulo ou negativo, não autoriza a realização da operação. Retornando uma booleana que indica se a operação foi bem-sucedida (`true`) ou não (`false`).
- double `valor`: Número flutuante que representa o valor o qual deseja-se depositar no saldo daquela conta.

#### -> public void resumoConta()
Método para exibir as informações da `Conta`, no caso seu `tipo_conta`, `numero`, `nome_cliente` e `saldo`.

#### -> public boolean depositar(double valor)
Método para depositar um `valor`, aumentando o `saldo` da conta, e se o valor for nulo ou negativo, não autoriza a realização da operação.
- double `valor`: Número flutuante que representa o valor o qual deseja-se depositar no saldo daquela conta.

#### -> public abstract boolean sacar(double valor)
Método abstrato para sacar um `valor`, diminuindo o `saldo` da conta, e se o valor for nulo ou negativo ou a conta tiver saldo insuficiente, não autoriza a realização da operação. Retornando uma booleana que indica se a operação foi bem-sucedida (`true`) ou não (`false`).
- double `valor`: Número flutuante que representa o valor o qual deseja-se sacar do saldo daquela conta.

#### -> public boolean transferir(double valor, Conta conta_destino)
Método abstrato para transferir um `valor` para uma `conta_destino`, diminuindo o `saldo` da conta atual e aumentando o da outra, e se o valor for nulo ou negativo ou a conta tiver saldo insuficiente, não autoriza a realização da operação. Retornando uma booleana que indica se a operação foi bem-sucedida (`true`) ou não (`false`).
- double `valor`: Número flutuante que representa o valor o qual deseja-se sacar do saldo daquela conta.
- Conta `conta_destino`: Conta que representa o destino do valor o qual deseja-se transferir do saldo da conta atual.

### + public class ContaCorrente extends Conta implements ITributavel
Classe `ContaCorrente` que representa uma conta do tipo corrente.
- public double `taxa_extra`: Número flutuante que representa a taxa extra pela realização de saques ou transferências por meio desta conta, sempre começa em 0,05.

#### -> public ContaCorrente(String nome_cliente)
Construtor para criar um objeto `ContaCorrente` que autoincrementa o `numero` e atribui o `nome_cliente` - a partir da chamada do construtor da superclasse - e define o `tipo_conta` como `"Corrente"`.

#### -> public boolean sacar(double valor)
Método sobrescrito de `ContaCorrente` para o método abstrato da superclasse `Conta`. Devido a `taxa_extra`, diminui o `saldo` da conta atual em `(1 + taxa_extra) * valor`, se a conta tiver saldo insuficiente para cobrir o valor do saque + a tarifa, não autoriza a realização da operação.

#### -> public boolean transferir(double valor, Conta conta_destino)
Método sobrescrito de `ContaCorrente` para o método abstrato da superclasse `Conta`. Devido a `taxa_extra`, diminui o `saldo` da conta atual em `(1 + taxa_extra) * valor`, se a conta tiver saldo insuficiente para cobrir o valor da transferência + a tarifa, não autoriza a realização da operação.

#### -> public double calculaTributos()
Método com a implementação de `ContaCorrente` para o método da interface `ITributavel`. O custo retornado é a `saldo * 0.01`.

### + public class ContaPoupanca extends Conta implements ITributavel
Classe `ContaPoupanca` que representa uma conta do tipo poupança.

#### -> public ContaPoupanca(String nome_cliente)
Construtor para criar um objeto `ContaPoupanca` que autoincrementa o `numero` e atribui o `nome_cliente` - a partir da chamada do construtor da superclasse - e define o `tipo_conta` como `"Poupança"`.

#### -> public boolean sacar(double valor)
Método sobrescrito de `ContaPoupanca` para o método abstrato da superclasse `Conta`.

#### -> public boolean transferir(double valor, Conta conta_destino)
Método sobrescrito de `ContaPoupanca` para o método abstrato da superclasse `Conta`.

---

### c) public class Main
Classe principal `Main` que contém a função `main` que executa o programa. 

#### -> private static Conta buscar_conta(int numero_conta, ArrayList<Conta> lista_contas)
Método para buscar em uma `lista_contas` a `Conta` de número de identificação igual à `numero_conta`. Retornando essa conta no processo, caso contrário retorna `null`.
- int `numero_conta`: Número inteiro que representa o número de identificação da conta que deseja-se encontrar na lista de contas.
- ArrayList<Conta> `lista_contas`: Uma lista dinâmica (ArrayList) de contas que deseja-se encontrar uma conta pelo seu número de identificação.

#### -> public static void main(String[] args)
O ponto de entrada para a execução de um programa, sendo o primeiro a ser chamado pela Java Virtual Machine (JVM) para iniciar a aplicação. A interação com o usuário é realizada via console e apresenta um menu principal com as seguintes operações que podem ser realizadas: 

#### 1 - Criar Conta:
O sistema inicializa uma variável `Conta` a qual é armazenada em uma lista dinâmica (ArrayList) de contas. É nesta operação que se solicitam os dados da conta, como o `nome_cliente` e o tipo de conta que deseja-se criar. Além de gerar automaticamente o `numero` de forma sequencial e distinta para cada nova conta. Após esse registro, o sistema exibe o resumo da conta recém-criada e ordena a lista dinâmica em relação ao seu `numero`.

#### 2 - Realizar Depósito: 
O sistema solicita o `valor` que deseja ser depositado e o `numero` da conta em que o usuário deseja depositar. Caso o `valor` seja negativo ou nulo, ou caso não exista nenhuma conta com aquele `numero`, a operação não será concluída.

#### 3 - Realizar Saque: 
O sistema solicita o `valor` que deseja ser sacado e o `numero` da conta em que o usuário deseja sacar. Caso o `valor` seja negativo ou nulo ou a conta tiver saldo insuficiente, ou caso não exista nenhuma conta com aquele `numero`, a operação não será concluída.

#### 4 - Realizar Transferência: 
O sistema solicita o `valor` que deseja ser sacado e o `numero` da conta em que o usuário deseja tranferir e da conta que deseja destinar o valor. Caso o `valor` seja negativo ou nulo ou a conta tiver saldo insuficiente, ou caso não exista nenhuma conta com aqueles `numero`'s ou os dois `numero`'s dados forem iguais, a operação não será concluída.

#### 5 - Listar Contas: 
O sistema exibe todas contas registradas. Para cada conta, são mostradas seu `tipo_conta`, `numero`, `nome_cliente` e `saldo`.

#### 6 - Calcular Total de Tributos: 
O sistema exibe todas as contas tributáveis e calcula o valor total dos tributos a serem recolhidos.

#### 7 - Sair:
Encerra a execução do programa.

Caso se dê entrada em um número de operação não reconhecido, o programa exibe uma mensagem de erro e regressa ao menu principal para a inserção de outro número até que ele seja considerado válido.