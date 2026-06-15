# Frontends - Projetos Angular

Esta pasta contém os projetos frontend Angular para cada módulo do sistema backend.

## 📁 Estrutura

```
frontends/
├── livrovisitas/          # Frontend para Livro de Visitas
├── contador-acessos/      # Frontend para Contador de Acessos
├── enquete/               # Frontend para Sistema de Enquetes
└── README.md             # Este arquivo
```

## 🚀 Como Executar

### Pré-requisitos

- Node.js (v24.15.0 ou superior)
- npm (v11.12.1 ou superior)
- Angular CLI (v22.0.1 ou superior)

### Instalar Dependências

Para cada projeto, navegue até a pasta e instale as dependências:

```bash
cd frontends/livrovisitas
npm install
```

Repita o processo para `contador-acessos` e `enquete`.

### Executar os Projetos

#### Livro de Visitas

```bash
cd frontends/livrovisitas
npm install
ng serve
```

O projeto estará disponível em `http://localhost:4200/`

#### Contador de Acessos

```bash
cd frontends/contador-acessos
npm install
ng serve
```

O projeto estará disponível em `http://localhost:4200/`

#### Sistema de Enquetes

```bash
cd frontends/enquete
npm install
ng serve
```

O projeto estará disponível em `http://localhost:4200/`

**Nota:** Para executar múltiplos projetos simultaneamente, você pode especificar portas diferentes:

```bash
ng serve --port 4200  # Para livrovisitas (padrão)
ng serve --port 4201  # Para contador-acessos
ng serve --port 4202  # Para enquete
```

## 📋 Funcionalidades

### Livro de Visitas

- Buscar comentários por página e post
- Listar todos os comentários de uma página específica
- Interface responsiva e intuitiva

### Contador de Acessos

- Incrementar contador de acessos por página
- Buscar contador de uma página específica
- Listar todos os contadores
- Dashboard com visualização em tempo real

### Sistema de Enquetes

- Criar novas enquetes com múltiplas opções
- Votar em enquetes ativas
- Visualizar resultados com gráficos de progresso
- Listar enquetes ativas
- Desativar enquetes

## 🔧 Configuração

Os projetos estão configurados para consumir as APIs backend nas seguintes portas:

- **livrovisitas**: `http://localhost:8081`
- **contador-acessos**: `http://localhost:8082`
- **enquete**: `http://localhost:8083`

Para alterar a URL da API, modifique a propriedade `apiUrl` nos respectivos serviços:

- `livrovisitas/src/app/services/livro.ts`
- `contador-acessos/src/app/services/contador.ts`
- `enquete/src/app/services/enquete.ts`

## 🛠️ Tecnologias Utilizadas

- **Angular 22.0.1** - Framework frontend
- **TypeScript** - Linguagem de programação
- **RxJS** - Programação reativa
- **Angular HttpClient** - Comunicação com APIs
- **CSS** - Estilização

## 📦 Build para Produção

Para criar uma versão de produção de cada projeto:

```bash
cd frontends/livrovisitas
ng build --configuration production
```

Os arquivos buildados estarão na pasta `dist/` de cada projeto.

## 🏗️ Estrutura dos Componentes

Cada projeto segue a estrutura padrão do Angular:

```
src/
├── app/
│   ├── components/     # Componentes específicos
│   ├── services/       # Serviços de API
│   ├── app.config.ts   # Configuração da aplicação
│   ├── app.routes.ts   # Rotas da aplicação
│   ├── app.ts          # Componente principal
│   ├── app.html        # Template principal
│   └── app.css         # Estilos principais
├── index.html          # HTML principal
└── styles.css          # Estilos globais
```

## 🔍 Notas Importantes

1. **Portas do Backend**: Certifique-se de que os backends estão rodando nas portas corretas:
   - livrovisitas: `http://localhost:8081`
   - contador-acessos: `http://localhost:8082`
   - enquete: `http://localhost:8083`
2. **CORS**: O CORS já está configurado nos backends para permitir requisições dos frontends em desenvolvimento (portas 4200, 4201, 4202). Não é necessária configuração adicional.
3. **Dependências**: Cada projeto tem suas próprias dependências no arquivo `package.json`
4. **Versões**: Foi utilizada a versão mais recente estável do Angular (22.0.1)

## 📞 Suporte

Para problemas ou dúvidas, consulte a documentação oficial do Angular: https://angular.dev/docs