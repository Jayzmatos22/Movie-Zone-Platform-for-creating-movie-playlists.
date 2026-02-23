# 🎬 MovieZone - Gerenciador de Playlists Cinematográficas

<p align="center">
  <img src="https://img.shields.io/badge/Java_21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 21" />
  <img src="https://img.shields.io/badge/Spring_Boot_4.0.2-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white" alt="Spring Boot 4.0.2" />
  <img src="https://img.shields.io/badge/Spring_Data_JPA-6DB33F?style=for-the-badge&logo=spring&logoColor=white" alt="JPA" />
  <img src="https://img.shields.io/badge/Thymeleaf-%23005F0F.svg?style=for-the-badge&logo=Thymeleaf&logoColor=white" alt="Thymeleaf" />
  <img src="https://img.shields.io/badge/Tailwind_CSS-38B2AC?style=for-the-badge&logo=tailwind-css&logoColor=white" alt="Tailwind" />
  <img src="https://img.shields.io/badge/JavaScript-F7DF1E?style=for-the-badge&logo=javascript&logoColor=black" alt="JavaScript" />
  <img src="https://img.shields.io/badge/HTML5-E34F26?style=for-the-badge&logo=html5&logoColor=white" alt="HTML5" />
  <img src="https://img.shields.io/badge/H2_Database-004B8D?style=for-the-badge&logo=databricks&logoColor=white" alt="H2" />
</p>

---

## 📖 1. Sobre o Projeto
O **MovieZone** é uma plataforma Full Stack desenvolvida para oferecer uma solução definitiva na organização de acervos cinematográficos pessoais. O projeto foi arquitetado sob o conceito de **isolamento de perfil**, onde múltiplos usuários podem coexistir na plataforma sem que seus dados se cruzem. Utilizando tecnologias de ponta como Java 21 e Spring Boot 4.0.2, a aplicação entrega alta performance no processamento de dados e uma interface moderna com renderização dinâmica.

---

## 🚀 2. Funcionalidades Detalhadas

* **Gestão Autônoma de Usuários:** Sistema completo de registro e autenticação que valida a integridade de e-mails e senhas, criando um ambiente seguro para cada conta.
* **Controle de Sessão Centralizado:** Implementação de `HttpSession` para gerenciar o estado do usuário logado, garantindo que a navegação e o cadastro de filmes sejam vinculados estritamente à conta ativa.
* **Multi-tenancy Lógico (Isolamento):** Uso de relacionamentos `@ManyToOne` no banco de dados, onde cada filme possui obrigatoriamente um "dono". Isso impede o vazamento de informações entre diferentes usuários da plataforma.
* **CRUD de Filmes com Notas Decimais:** Interface de cadastro que permite registrar o título, data de visualização e avaliação com suporte a pontos flutuantes (ex: 8.5), garantindo precisão na crítica do usuário.
* **Filtragem de Playlist via Backend:** A visualização da playlist utiliza métodos customizados no repositório para buscar apenas registros associados ao ID do usuário na sessão, otimizando a entrega de dados.
* **Experiência de Usuário Interativa:** Inclusão de notificações (Toasts) para feedback em tempo real sobre o sucesso ou erro de operações, evitando recarregamentos desnecessários e melhorando a fluidez.

---

## 🛠️ 3. Tecnologias Utilizadas e Conceitos

* **Java 21 (LTS):** Core da aplicação, aproveitando as últimas melhorias de performance e sintaxe da linguagem.
* **Spring Boot 4.0.2:** Framework para orquestração do backend, injeção de dependências e gerenciamento do servidor.
* **Spring Data JPA:** Abstração para operações de banco de dados e mapeamento objeto-relacional (ORM).
* **Thymeleaf:** Engine de templates para criação de telas dinâmicas com processamento no lado do servidor.
* **Tailwind CSS:** Framework utilitário para estilização moderna, responsiva e de alta produtividade.
* **H2 Database:** Banco de dados relacional integrado para persistência ágil durante o desenvolvimento.
* **POO:** Conceitos sólidos de Programação Orientada a Objetos.
* **MVC:** Divisão correta de responsabilidades e estruturas de acordo com suas funções.

---

## 📸 4. Demonstração

### 🔐 1. Portal de Acesso (Login)
<p align="left">
  <img src="assets/mz_login.png" alt="Tela de Login" width="85%" />
</p>

### 📝 2. Registro de Usuários
<p align="left">
  <img src="assets/mz_register.png" alt="Tela de Registro" width="85%" />
</p>

### 🎥 3. Montando Playlist (Index)
<p align="left">
  <img src="assets/mz_index.png" alt="Dashboard Principal" width="85%" />
</p>

### 🍿 4. Minha Playlist (Filtro Privado)
<p align="left">
  <img src="assets/mz_movies.png" alt="Minha Playlist" width="85%" />
</p>

---

## 📂 5. Estrutura de Diretórios

```text
project_mz/
├── .idea/                         # Arquivos de configuração da IDE.
├── .mvn/                          # Wrapper do Maven para padronização de build.
├── assets/                        # Prints e mídias de demonstração do projeto.
│   ├── mz_index.png
│   ├── mz_login.png
│   ├── mz_movies.png
│   └── mz_register.png
├── data/                          # Armazenamento de dados local/banco.
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── movie_zone_project/project_mz/
│   │   │       ├── controller/
│   │   │       │   ├── MovieController.java      # Lógica de salvar e listar filmes.
│   │   │       │   ├── NavigationController.java # Controle de fluxos de navegação.
│   │   │       │   └── UserController.java       # Gestão de autenticação e sessão.
│   │   │       ├── service/
│   │   │       │   ├── MovieService.java         # Regras de negócio para filmes.
│   │   │       │   └── UserService.java          # Regras de negócio para usuários.
│   │   │       ├── model/
│   │   │       │   ├── MovieModel.java           # Entidade de persistência de filmes.
│   │   │       │   └── UserModel.java            # Entidade de persistência de usuários.
│   │   │       ├── repository/
│   │   │       │   ├── MovieRepository.java      # Interface de queries para filmes.
│   │   │       │   └── UserRepository.java       # Interface de queries para usuários.
│   │   │       └── ProjectMzApplication.java     # Classe principal de inicialização.
│   │   └── resources/
│   │       ├── static/                    # Arquivos estáticos do frontend.
│   │       │   ├── css/
│   │       │   │   └── styles.css
│   │       │   └── js/
│   │       │       └── scripts.js
│   │       ├── templates/                 # Views (HTML + Thymeleaf).
│   │       │   ├── index.html
│   │       │   ├── login.html
│   │       │   ├── movies.html
│   │       │   └── register.html
│   │       └── application.properties     # Configurações do Spring e Banco.
│   └── test/                              # Diretório de testes automatizados.
│       └── java/movie_zone_project/project_mz/ProjectMzApplicationTests.java
├── .gitignore                     # Arquivos ignorados pelo controle de versão.
├── HELP.md                        # Guia de suporte do Spring Initializr.
├── mvnw                           # Executável Maven Wrapper (Unix).
├── mvnw.cmd                       # Executável Maven Wrapper (Windows).
├── pom.xml                        # Configurações de dependências e build.
└── README.md                      # Documentação principal.