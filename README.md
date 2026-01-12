# Repositório: Remasterizações dos Anos 90

Este repositório reúne projetos clássicos dos anos 90 remasterizados para tecnologias modernas. A ideia é recriar e atualizar aplicativos simples (como um livro de visitas, contador de páginas, chat, entre outros) preservando a essência das versões originais, mas com boas práticas atuais, testes e documentação.

Começamos pelo projeto "Livro de Visitas" no módulo `01-livrovisitas/`.

Visão geral
---------
- Objetivo: preservar e modernizar pequenos projetos educacionais e nostálgicos, transformando-os em exemplos didáticos e reutilizáveis.
- Escopo: cada projeto será mantido em um módulo separado. Haverá código fonte, testes, instruções de execução e, quando aplicável, uma versão com Docker.

Projetos planejados (exemplos)
------------------------------
- Livro de Visitas (iniciado) — `01-livrovisitas`
- Contador de Páginas
- Chat simples em tempo real
- Jogo de adivinhação / terminal
- Galeria de imagens/simples CMS
- Outros utilitários e exemplos didáticos

Estrutura do repositório
------------------------
Formato esperado (multi-módulo Maven):

```
pom.xml
01-livrovisitas/
  pom.xml
  src/
    main/
    test/
outros-modulos/
  ...
```

Tecnologias
----------
Os projetos usarão tecnologias modernas; atualmente recomendamos e usamos:

- Spring Boot 4 (Spring Web)
- Spring Data JPA
- PostgreSQL (como exemplo de banco relacional)
- Maven (build)

A seguir há um snippet Maven pronto para colar no `pom.xml` do módulo `01-livrovisitas`. Ajuste a versão do parent (`4.0.0`) se houver uma versão específica que você prefira.

Exemplo de `pom.xml` (trecho) para Spring Boot 4 com Web, JPA e PostgreSQL
--------------------------------------------------------------------------

```xml
<parent>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-parent</artifactId>
  <version>4.0.0</version>
  <relativePath/> <!-- lookup parent from repository -->
</parent>

<dependencies>
  <!-- Web MVC / REST -->
  <dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
  </dependency>

  <!-- Spring Data JPA -->
  <dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
  </dependency>

  <!-- PostgreSQL driver (runtime) -->
  <dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <scope>runtime</scope>
  </dependency>

  <!-- Testes -->
  <dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-test</artifactId>
    <scope>test</scope>
  </dependency>
</dependencies>

<build>
  <plugins>
    <plugin>
      <groupId>org.springframework.boot</groupId>
      <artifactId>spring-boot-maven-plugin</artifactId>
    </plugin>
  </plugins>
</build>
```

Pré-requisitos
--------------
- Java 17+ (ou a versão requerida pelo Spring Boot 4 quando definida)
- Maven 3.6+
- PostgreSQL (localmente ou via Docker)

Como executar o módulo `01-livrovisitas`
--------------------------------------
1. Construir o projeto (a partir da raiz do repositório):

```bash
mvn -DskipTests clean package
```

2. Executar apenas o módulo `01-livrovisitas` em ambiente multi-módulo:

```bash
# Compila dependências necessárias e executa o módulo
mvn -pl 01-livrovisitas -am spring-boot:run
```

3. Configurar a conexão com o PostgreSQL (exemplos de propriedades no `application.properties` ou variáveis de ambiente):

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/livrovisitas
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=update
```

Alternativa: rodar PostgreSQL via Docker Compose (exemplo mínimo)
----------------------------------------------------------------

```yaml
version: '3.8'
services:
  db:
    image: postgres:15
    environment:
      POSTGRES_DB: livrovisitas
      POSTGRES_USER: dev
      POSTGRES_PASSWORD: devpass
    ports:
      - "5432:5432"
    volumes:
      - pgdata:/var/lib/postgresql/data

volumes:
  pgdata:
```

Como contribuir
---------------
Contribuições são bem-vindas!

1. Faça um fork deste repositório.
2. Crie uma branch com a sua feature: `git checkout -b feature/nome-da-feature`.
3. Adicione testes e documentação quando fizer mudanças relevantes.
4. Abra um pull request descrevendo as mudanças.

Se quiser trabalhar em um dos módulos planejados, deixe um comentário descrevendo o que pretende fazer antes de começar.

Licença e contato
-----------------
Este projeto usa a licença MIT por padrão.

Se quiser outro tipo de licença, me avise que eu atualizo o README.

Contato: abra uma issue no repositório ou envie um e-mail para o mantenedor (adicione seu contato aqui).

Observações finais
------------------
Este repositório é um espaço para aprendizado, nostalgia e boas práticas. Sinta-se à vontade para abrir issues, sugerir remasterizações e contribuir com melhorias.

