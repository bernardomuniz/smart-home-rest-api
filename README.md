# Lista de Exercícios 02 - Sistemas Distribuídos

## Prática com Web Services RESTful

**Nome**: Bernardo Souza Muniz | Engenharia de Telecomunicações - IFSC São José

**Disciplina:** Sistemas Distribuídos (STD29006) | Emerson Ribeiro de Mello

## Sobre:

Este repositório é dedicado para a resolução da lista de exercícios 2 da disciplina de Sistemas Distribuídos.

## Arquitetura da Solução:

O projeto em Java com Spring Boot se baseia na construção de APIs Web RESTful para representar dispositivos IOTs em um residência e uma API RESTful para uma central de automação residencial, sendo usada para interagir com os dispositivos inteligentes.

# Instruções para iniciar um cenário completo

- Abaixo são listados o passo a passo para realizar um cenário de testes contendo a API dos dispositivos IOT e da Central de Automação. Também são dados alguns exemplos de requisições para cada API usando o Insomnia.

- Dentro do diretório `colecao-api ` é disponibilizado um arquivo de import da Coleção Bruno e do Insomnia para replicação dos testes realizados abaixo. 


## API Lâmpada

Para inicializar a API da lâmpada, execute o seguinte comando no terminal:

```
cd lampada
./gradlew bootRun
```

Por padrão, a aplicação será iniciada na porta 8081. Para visualizar a documentação da API REST desenvolvida no projeto, acesse:

`http://localhost:8081/swagger-ui.html`

Após a inicialização da aplicação, será possível realizar requisições HTTP para interagir com os recursos disponibilizados pela API. A seguir, são apresentados alguns exemplos de requisições:

###  Consultar situação atual da Lâmpada:

```
    curl --request GET \
    --url http://localhost:8081/lampada
```

- **Retorno:**

    <p align="center">
    <img src="pictures/lampada/lampada1.png" width="800">
    </p>

### Ligar ou Desligar a lâmpada:

- **Ligar:**

    ```
    curl --request PATCH \
    --url http://localhost:8081/lampada/estado \
    --header 'Content-Type: application/json' \
    --data ' {"ligada": true}'
    ```

- **Retorno:**

    <p align="center">
    <img src="pictures/lampada/lampada2.png" width="800">
    </p>

- **Desligar:**

    ```
    curl --request PATCH \
    --url http://localhost:8081/lampada/estado \
    --header 'Content-Type: application/json' \
    --data ' {"ligada": false}'
    ```

- **Retorno:**

    <p align="center">
    <img src="pictures/lampada/lampada3.png" width="800">
    </p>

### Alterar brilho da lâmpada:

- Não é possível alterar o brilho para um valor menor do que 0 e maior do 100. Neste caso será gerado uma exceção com retorno HTTP 422 (*Unprocessable Entity*).

    ```
    curl --request PATCH \
    --url http://localhost:8081/lampada/brilho \
    --header 'Content-Type: application/json' \
    --data '{"brilho": 70}'
    ```

- **Retorno:**

    <p align="center">
    <img src="pictures/lampada/lampada4.png" width="800">
    </p>


## API TV

Para inicializar a API da TV, execute o seguinte comando em um novo terminal:

```
cd tv
./gradlew bootRun
```

Por padrão, a aplicação será iniciada na porta 8082. Para visualizar a documentação da API REST desenvolvida no projeto, acesse:

`http://localhost:8082/swagger-ui.html`

Após a inicialização da aplicação, será possível realizar requisições HTTP para interagir com os recursos disponibilizados pela API. A seguir, são apresentados alguns exemplos de requisições:

### Consultar situação atual da TV:



```
    curl --request GET \
    --url http://localhost:8082/tv
```

- **Retorno:**

    <p align="center">
    <img src="pictures/tv/tv1.png" width="800">
    </p>

### Ligar ou desligar a TV:

- **Ligar:**

    ```
    curl --request PATCH \
    --url http://localhost:8082/tv/estado \
    --header 'Content-Type: application/json' \
    --data '{"ligada": true}'
    ```

- **Retorno:**

    <p align="center">
    <img src="pictures/tv/tv2.png" width="800">
    </p>

- **Desligar:**

    ```
    curl --request PATCH \
    --url http://localhost:8082/tv/estado \
    --header 'Content-Type: application/json' \
    --data '{"ligada": false}'
    ```

- **Retorno:**

    <p align="center">
    <img src="pictures/tv/tv3.png" width="800">
    </p>

### Alterar volume:

- Não é possível alterar o volume para um valor menor do que 0 e maior do 100. Neste caso será gerado uma exceção com retorno HTTP 422 (Unprocessable Entity).

    ```
    curl --request PATCH \
    --url http://localhost:8082/tv/volume \
    --header 'Content-Type: application/json' \
    --data '{"volume": 50}'
    ```

- **Retorno:**

    <p align="center">
    <img src="pictures/tv/tv4.png" width="800">
    </p>

### Alterar canal:

- Não é possível alterar o canal para um valor negativo. Neste caso será gerado uma exceção com retorno HTTP 422 (*Unprocessable Entity*).

    ```
    curl --request PATCH \
    --url http://localhost:8082/tv/canal \
    --header 'Content-Type: application/json' \
    --data '{"canal": 12}'
    ```

- **Retorno:**

    <p align="center">
    <img src="pictures/tv/tv5.png" width="800">
    </p>


## API Central

Uma vez que as APIs dos dispositivos IOTs já estão inicializadas, podemos utilizar a API da Central. Para inicializá-la, execute o seguinte comando em um novo terminal:

```
cd central
./gradlew bootRun
```

Por padrão, a aplicação será iniciada na porta 8080. Para visualizar a documentação da API REST desenvolvida no projeto, acesse:

`http://localhost:8080/swagger-ui.html`

Após a inicialização da aplicação, será possível realizar requisições HTTP para central interagir com os dispositivos IOT. A seguir, são apresentados alguns exemplos de requisições:

### Consultar todos os dispositivos conectados na central:

```
    curl --request GET \
    --url http://localhost:8080/dispositivos
```

- **Retorno:**
  - Nota-se que os dispositivos conectados na central recebem um ID. No exemplo abaixo, o dispositivo Lâmpada possui o ID 1 e a TV possui o ID 2. Esses IDs serão utilizados posteriormente para realizar alterações de maneira individual em cada aparelho.

    <p align="center">
    <img src="pictures/central/central1.png" width="800">
    </p>

### Controlar um dispositivo individualmente:
- Caso for feita a tentativa de realizar uma operação não disponível para um dispositivo IOT, uma exceção 422 (*Unprocessable Entity*) será lançada. 

- **Ligando ou desligando um dispositivo IOT:** 
    - No exemplo abaixo, será alterado o estado do dispositivo IOT com ID 1 (Lâmpada).

    ```
    curl --request PATCH \
  --url http://localhost:8080/dispositivos/1/estado \
  --header 'Content-Type: application/json' \
  --data ' {"ligada": true}'
    ```
- **Retorno:**

    <p align="center">
    <img src="pictures/central/central2.png" width="800">
    </p>

- **Alterando o brilho da lâmpada:**

    ```
    curl --request PATCH \
    --url http://localhost:8080/dispositivos/1/brilho \
    --header 'Content-Type: application/json' \
    --data ' {"brilho": 80}'
    ```
- **Retorno:**

    <p align="center">
    <img src="pictures/central/central3.png" width="800">
    </p>

- **Aumentando volume da TV:**

    ```
    curl --request PATCH \
  --url http://localhost:8080/dispositivos/2/volume \
  --header 'Content-Type: application/json' \
  --data ' {"volume": 20}'
  ```

- **Retorno:**

    <p align="center">
        <img src="pictures/central/central4.png" width="800">
    </p>

- **Alterando o canal da TV:**
    ```
    curl --request PATCH \
  --url http://localhost:8080/dispositivos/2/canal \
  --header 'Content-Type: application/json' \
  --data ' {"canal": 30}'
    ```

- **Retorno:**
    <p align="center">
        <img src="pictures/central/central5.png" width="800">
    </p>


### Criar ou apagar um ambiente:
- Inicialmente, antes de criar ou apagar um ambiente, é possível listar todos os ambientes criados atualmente dentro da API Central:

    ```
    curl --request GET \
  --url http://localhost:8080/ambientes
    ```

- **Retorno:**

    <p align="center">
        <img src="pictures/central/central6.png" width="800">
    </p>

- **Criando um ambiente:**
    - Não é possível criar mais de um ambiente com o mesmo nome. Caso isso aconteça, será lançada uma exceção HTTP 409 (*Conflict*).

    ```
    curl --request POST \
  --url http://localhost:8080/ambientes \
  --header 'Content-Type: application/json' \
  --data '{"nome": "quarto"}'
    ```
- **Retorno:**

    <p align="center">
        <img src="pictures/central/central7.png" width="800">
    </p>


- **Deletando um ambiente:**
    - Não é possível deletar um ambiente que não exista. Caso isso aconteça, será lançada uma exceção HTTP 404 (*Not Found*).

    ```
    curl --request DELETE \
  --url http://localhost:8080/ambientes/quarto \
  --header 'Content-Type: application/json'
    ```

- **Retorno:**
    <p align="center">
        <img src="pictures/central/central8.png" width="800">
    </p>

### Adicionar ou remover um dispositivo de um ambiente:
- A adição ou remoção de dispositivos é feita utilizando o ID, que pode ser verificado consultando todos os dispositivos conectados na central.
- Para elaborar o exemplo abaixo, foi o ambiente `quarto`.


- **Adicionando um dispositivo:**
    - Foi feito a adição dos dispositivos 1 e 2 no ambiente `quarto`.
    ```
    # adicionando a lampada no quarto
    curl --request POST \
    --url http://localhost:8080/ambientes/quarto/dispositivos/1 \
    --header 'Content-Type: application/json'

    # adicionando a tv no quarto
    curl --request POST \
  --url http://localhost:8080/ambientes/quarto/dispositivos/2 \
  --header 'Content-Type: application/json'
    ```

- **Retorno:**

    <p align="center">
        <img src="pictures/central/central9.png" width="800">
    </p>

- **Removendo um dispositivo:**
    - Removendo dispositivo 1 do ambiente `quarto`.

    ```
    curl --request DELETE \
  --url http://localhost:8080/ambientes/quarto/dispositivos/1 \
  --header 'Content-Type: application/json'
    ```

- **Retorno:**

    <p align="center">
        <img src="pictures/central/central10.png" width="800">
    </p>


### Ligar/desligar todos os dispositivos de um ambiente

- **Ligando todos os dispositivos do ambiente quarto:**

    ```
    curl --request PATCH \
    --url http://localhost:8080/ambientes/quarto/estado \
    --header 'Content-Type: application/json' \
    --data '{ "ligada": true }'
    ```

- **Retorno:**

    <p align="center">
        <img src="pictures/central/central11.png" width="800">
    </p>

- **Desligando todos os dispositivos do ambiente quarto:**

    ```
    curl --request PATCH \
  --url http://localhost:8080/ambientes/quarto/estado \
  --header 'Content-Type: application/json' \
  --data '{ "ligada": false}'
    ```
- **Retorno:**

    <p align="center">
        <img src="pictures/central/central12.png" width="800">
    </p>

## Como iniciar mais dispositivos IOT:
- Atualmente, existem dois dispositivos IOT disponíveis para realizar requisições. Estes são declarados de maneira estática no código. Entretando, é possível simular um cenário com `N` APIs IOTs.
- Siga os passos abaixo para inicializar mais dispositivos IOT e realizar requisições na central:


1) Entrar no arquivo `DispositivoService.java` dentro da pasta `service` da API Central e adicionar um novo dispositivo no método construtor da classe. Informe sua URL e porta (não utilze as portas 8080, 8081 e 8082):
```
public DispositivoService() {
        dispositivos = new ArrayList<>();
        this.client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
        this.cadastrarDispositivo("lampada", "http://localhost:8081/lampada");
        this.cadastrarDispositivo("tv", "http://localhost:8082/tv");
        
        # Cadastrando um novo dispositivo lâmpada na porta 8083
        this.cadastrarDispositivo("lampada", "http://localhost:8083/lampada");
    }

```

2) Por fim, basta abrir um novo terminal e executar o seguinte comando:

```
cd lampada
./gradlew bootRun --args='--server.port=8083'

```


## Implementações do sistema:
Na tabela abaixo é listado os requisitos atendidos pelo projeto:

<div align="center">

| Requisito | Status |
| --- | --- |
| **API Lâmpada:** Ligar ou desligar, ajustar o seu brilho (0 a 100) e consultar situação atual.| Atendido |
| **API TV:** Ligar ou desligar, aumentar ou diminuir volume, trocar de canal e consultar situação atual. | Atendido |
| **API Central:** Consultar todos os dispositivos conectados na central, controlar um dispositivo individualmente, criar ou apagar um ambiente, adicionar ou remover um dispositivo de uma ambiente e ligar ou desligar todos os dispositivos de um ambiente. | Atendido |


</div>