# 🎶 API de Gerenciamento de Músicas e Playlists 🎧

Projeto desenvolvido como atividade prática para o curso do **Serratec**, com o objetivo de aplicar conceitos de **Java Spring Boot**, **JPA/Hibernate**, **tratamento de exceções**, e **documentação automática com Swagger/OpenAPI**.

---

## 🚀 Tecnologias Utilizadas

- **Java 17+**
- **Spring Boot 3**
- **Spring Data JPA**
- **PostgreSQL**
- **Hibernate**
- **Swagger / Springdoc OpenAPI**
- **Validation API (Jakarta Validation)**
- **Maven**

---

## 🏗️ Estrutura do Projeto

src/main/java/org/serratec/atividade
│
├── config
│ └── OpenAPIConfig.java 
│
├── controller
│ ├── ArtistaController.java
│ ├── MusicController.java
│ ├── PlaylistController.java
│ └── UsuarioController.java
│
├── entity 
│ ├── Artista.java
│ ├── Musica.java
│ ├── Perfil.java
│ ├── Playlist.java
│ └── Usuario.java
│
├── enums 
│ └── GeneroMusical.java
│
├── exception 
│ ├── ControllerExceptionHandler.java
│ ├── EnumException.java
│ └── ErroResponse.java
│
└── repository 
├── ArtistaRepository.java
├── MusicaRepository.java
├── PerfilRepository.java
├── PlaylistRepository.java
└── UsuarioRepository.java

---

## ⚙️ Configuração do Banco de Dados

O projeto utiliza **PostgreSQL**.  
Configure o arquivo `application.properties` com as credenciais do seu banco:

| Método     | Endpoint         | Descrição                     |
| :--------- | :--------------- | :---------------------------- |
| **GET**    | `/usuarios`      | Lista todos os usuários       |
| **POST**   | `/usuarios`      | Cadastra um novo usuário      |
| **GET**    | `/usuarios/{id}` | Busca usuário por ID          |
| **PUT**    | `/usuarios/{id}` | Atualiza um usuário existente |
| **DELETE** | `/usuarios/{id}` | Deleta um usuário             |

--


## 🧠 Documentação Swagger

A documentação é gerada automaticamente via Springdoc OpenAPI.
Após rodar a aplicação, acesse:

👉 http://localhost:8080/swagger-ui.html


--


👩‍💻 Autoria

Desenvolvido por: Fernanda Xabudé M. Bomfilioli
📅 Data: Outubro / 2025
🏫 Serratec - Residência em TIC & Software/ API

--

🧾 Licença

Este projeto é de uso educacional e livre para estudo.
