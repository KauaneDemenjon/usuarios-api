# Envio de email ao cadastrar e editar


![***](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)

👥 API de Gerenciamento de Usuários
Projeto Spring Boot




Este projeto é uma API REST desenvolvida em Java 21 utilizando Spring Boot.
Seu objetivo é gerenciar usuários — incluindo cadastro, autenticação, edição e busca — com autenticação via JWT (JSON Web Token) para segurança das rotas.

***📋 Índice***

Tecnologias e Configuração do Projeto

Instalação

Configuração

Uso

Autenticação

Endpoints da API

Banco de Dados


***⚙️ Tecnologias e Configuração do Projeto***

O projeto foi desenvolvido em Java 21, utilizando Maven como gerenciador de dependências.
O framework Spring Boot integra diversos módulos para simplificar o desenvolvimento de APIs REST seguras e escaláveis.

**🧰 Dependências Principais**

**Dependência	Descrição**

-> spring-boot-starter-web	Suporte para criação de APIs REST e controle de requisições HTTP.

->spring-boot-starter-data-jpa	Integração com JPA e Hibernate para manipulação de dados.

->spring-boot-starter-security	Implementa autenticação e autorização de usuários.

->spring-boot-starter-mail	Permite o envio de e-mails através do Spring.

->spring-boot-devtools	Facilita o desenvolvimento com auto-reload e ferramentas úteis.

->lombok	Reduz código boilerplate com anotações como @Getter, @Setter e @Builder.

->h2	Banco de dados em memória usado para testes e desenvolvimento.

->java-jwt (Auth0)	Biblioteca para geração e validação de tokens JWT.

***🧪 Dependências de Teste***

***Dependência	Descrição***

->spring-boot-starter-test	Inclui JUnit, Mockito e outras ferramentas de teste.

->spring-security-test	Oferece suporte para testar endpoints protegidos por autenticação.

***🧩 Instalação***


Instale as dependências com o Maven:

mvn clean install



A aplicação estará disponível em:
👉 http://localhost:8080

***🔧 Configuração***

No arquivo application.properties, você pode configurar o banco de dados e demais propriedades do ambiente.
Exemplo (para uso com H2):

spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.h2.console.enabled=true
spring.jpa.hibernate.ddl-auto=update

***🚀 Uso***

Após iniciar o projeto, utilize ferramentas como Postman, Insomnia ou cURL para testar os endpoints da API.
A maioria das rotas exige autenticação via token JWT.

**🔐 Autenticação**

⚠️ Importante: Quase todos os endpoints exigem um token de autorização (JWT).
Esse token é obtido através do endpoint de login tem o prazo de 2 horas de expiração.

**GERAR TOKEN**
```markdown
POST /login 
```

**BODY**
```json
{
  "email": "EMAIL_CADASTRADO",
  "senha": "SUA_SENHA_CADASTRADA"
 }
```


Após o login bem-sucedido, será retornado um token JWT.
Use-o nas demais requisições 

Authorization: Bearer <seu_token_jwt>

**📡 Endpoints da API**

**👤 Listar Usuário por ID**
```markdown
POST /usuario/{idUsuario}
```

**RETORNO ESPERADO**
```json
{
  "id": "1",
  "nome": "NOME_CADASTRADA",
  "emai": "EMAIL_CADASTRADO"		
 }
```

**🔎 Buscar Usuários com Filtro**

```markdown
POST /usuario/filtrar
```

**body**
```json
{
  "email": "QUALQUER_PARTE_DO_EMAIL",
  "nome": "QUALQUER_PARTE_DO_NOME"
}
```

**✏️ Editar Cadastro de Usuário**

```markdown
PUT /usuario/editar/{idUsuario}
```

**body**
```json
{
    "nome": "NOME",
    "email": "EMAIL",
    "senha": "SENHA"
}
```
**🧾 Cadastrar Novo Usuário**

```markdown
POST /usuario/cadastrar
```

**body**
```json
{
    "nome": "NOME_DO_USUARIO",
    "email": "EMAIL_DO_USUARIO",
    "senha": "SENHA"
}
```
🗄️ Banco de Dados

A aplicação utiliza o H2 Database (em memória) para ambiente de desenvolvimento e testes.

