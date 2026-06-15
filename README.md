# Repositório: Remasterizações dos Anos 90

Este repositório reúne projetos clássicos dos anos 90 remasterizados para tecnologias modernas. A ideia é recriar e atualizar aplicativos simples (como um livro de visitas, contador de páginas, chat, entre outros) preservando a essência das versões originais, mas com boas práticas atuais, testes e documentação.

Começamos pelo projeto "Livro de Visitas" no módulo `01-livrovisitas/`.
Atualmente o projeto inclui 3 módulos: Livro de Visitas, Contador de Acessos e Enquete.

Visão geral
---------
- Objetivo: preservar e modernizar pequenos projetos educacionais e nostálgicos, transformando-os em exemplos didáticos e reutilizáveis.
- Escopo: cada projeto será mantido em um módulo separado. Haverá código fonte, testes, instruções de execução e, quando aplicável, uma versão com Docker.

Projetos implementados
----------------------
- Livro de Visitas — `01-livrovisitas`
- Contador de Acessos — `02-contador-acessos`
- Enquete — `03-enquete`

Projetos planejados (exemplos)
------------------------------
- Chat simples em tempo real
- Jogo de adivinhação / terminal
- Galeria de imagens/simples CMS
- Outros utilitários e exemplos didáticos

Estrutura do repositório
------------------------
Formato atual (multi-módulo Maven):

```
pom.xml
01-livrovisitas/
  pom.xml
  src/
    main/
    test/
02-contador-acessos/
  pom.xml
  src/
    main/
    test/
03-enquete/
  pom.xml
  src/
    main/
    test/
frontends/
  livrovisitas/          # Frontend Angular para Livro de Visitas
  contador-acessos/      # Frontend Angular para Contador de Acessos
  enquete/               # Frontend Angular para Sistema de Enquetes
  README.md             # Documentação dos frontends
```

Tecnologias
----------
Os projetos usarão tecnologias modernas; atualmente recomendamos e usamos:

**Backend:**
- Spring Boot 4 (Spring Web)
- Spring Data JPA
- PostgreSQL (como exemplo de banco relacional - módulo livrovisitas)
- H2 Database (banco em memória - módulos contador-acessos e enquete)
- Maven (build)
- MapStruct (mapeamento de objetos)
- Lombok (redução de código boilerplate)

**Frontend:**
- Angular 22.0.1 (framework frontend)
- TypeScript (linguagem de programação)
- RxJS (programação reativa)
- Angular HttpClient (comunicação com APIs)
- CSS (estilização)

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
**Backend:**
- Java 17+ (ou a versão requerida pelo Spring Boot 4 quando definida)
- Maven 3.6+
- PostgreSQL (apenas para o módulo livrovisitas - opcional)
- H2 Database (automático para os módulos contador-acessos e enquete)

**Frontend:**
- Node.js 24.15.0+
- npm 11.12.1+
- Angular CLI 22.0.1+

Como executar os módulos
-----------------------

### Módulo 01-livrovisitas
--------------------------------------
Este módulo suporta tanto H2 Database (desenvolvimento) quanto PostgreSQL (produção).

**Desenvolvimento (H2 - padrão):**
1. Construir o projeto (a partir da raiz do repositório):

```bash
mvn -DskipTests clean package
```

2. Executar o módulo `01-livrovisitas`:

```bash
mvn -pl 01-livrovisitas -am spring-boot:run
```

O módulo iniciará automaticamente com H2 em memória (profile dev).

**Produção (PostgreSQL):**
1. Configure o PostgreSQL conforme necessário
2. Execute com o profile de produção:

```bash
mvn -pl 01-livrovisitas -am spring-boot:run -Dspring-boot.run.profiles=prod
```

3. Configuração padrão PostgreSQL (pode ser alterada em `application-prod.properties`):

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/livrovisitas
spring.datasource.username=postgres
spring.datasource.password=postgres
```

4. Console H2 (apenas no profile dev):
- URL: http://localhost:8081/h2-console
- JDBC URL: `jdbc:h2:mem:livrovisitas`
- Username: `sa`
- Password: (vazio)

### Módulo 02-contador-acessos

Este módulo usa H2 Database em memória, não requer configuração de banco de dados externo.

1. Construir o projeto (a partir da raiz do repositório):

```bash
mvn -DskipTests clean package
```

2. Executar o módulo `02-contador-acessos`:

```bash
mvn -pl 02-contador-acessos -am spring-boot:run
```

3. Endpoints disponíveis:
- `POST /contador-acessos/incrementar/{pagina}` - Incrementa o contador para uma página específica
- `GET /contador-acessos/buscar/{pagina}` - Busca o contador de uma página específica
- `GET /contador-acessos/listar` - Lista todos os contadores

4. Console H2 (opcional):
- URL: http://localhost:8082/h2-console
- JDBC URL: `jdbc:h2:mem:contadoracessos`
- Username: `sa`
- Password: (vazio)

### Módulo 03-enquete

Este módulo usa H2 Database em memória, não requer configuração de banco de dados externo.

1. Construir o projeto (a partir da raiz do repositório):

```bash
mvn -DskipTests clean package
```

2. Executar o módulo `03-enquete`:

```bash
mvn -pl 03-enquete -am spring-boot:run
```

3. Endpoints disponíveis:
- `POST /enquetes` - Cria uma nova enquete
- `GET /enquetes/{id}` - Busca uma enquete específica
- `GET /enquetes/ativas` - Lista todas as enquetes ativas
- `POST /enquetes/{enqueteId}/votar/{opcaoId}` - Registra um voto em uma opção de enquete
- `POST /enquetes/{id}/desativar` - Desativa uma enquete

4. Console H2 (opcional):
- URL: http://localhost:8083/h2-console
- JDBC URL: `jdbc:h2:mem:enquete`
- Username: `sa`
- Password: (vazio)

### Frontends Angular

Para executar os frontends Angular, consulte a documentação específica na pasta `frontends/README.md`.

**Resumo rápido:**

1. Navegue até a pasta do projeto frontend desejado:
   ```bash
   cd frontends/livrovisitas    # ou contador-acessos ou enquete
   ```

2. Instale as dependências:
   ```bash
   npm install
   ```

3. Execute o projeto:
   ```bash
   ng serve
   ```

4. Acesse no navegador: `http://localhost:4200/`

**Nota:** Para executar múltiplos frontends simultaneamente, use portas diferentes:
```bash
ng serve --port 4201  # Para contador-acessos
ng serve --port 4202  # Para enquete
```

### Configuração de CORS
-----------------------
Os backends já estão configurados com CORS (Cross-Origin Resource Sharing) para permitir requisições dos frontends Angular em desenvolvimento:

**Origens permitidas:**
- `http://localhost:4200`
- `http://localhost:4201` 
- `http://localhost:4202`

**Métodos HTTP permitidos:**
- GET, POST, PUT, DELETE, OPTIONS, PATCH

**Headers permitidos:**
- Todos os headers são permitidos

Esta configuração permite que os frontends Angular se comuniquem com os backends sem problemas de bloqueio CORS durante o desenvolvimento.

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

