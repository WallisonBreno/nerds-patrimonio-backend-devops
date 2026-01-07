# Nerds Patrimônio API 💻

API REST desenvolvida para o desafio técnico de Back-End e DevOps. O sistema gerencia o cadastro de equipamentos de patrimônio, garantindo integridade de dados e validações de regras de negócio.

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3-green)
![Docker](https://img.shields.io/badge/Docker-Enabled-blue)
![Build](https://img.shields.io/badge/Build-Passing-brightgreen)

## 🚀 Tecnologias Utilizadas

-   **Linguagem:** Java 17 (Eclipse Temurin)
-   **Framework:** Spring Boot 3
-   **Gerenciamento de Dependências:** Maven
-   **Banco de Dados:** H2 Database (Em memória para facilidade de testes)
-   **Containerização:** Docker & Docker Compose
-   **CI/CD:** GitHub Actions (Pipeline automatizada de testes e build)
-   **Testes:** JUnit 5 & Mockito

---

## 🛠️ Como Rodar o Projeto

### Pré-requisitos
-   Docker e Docker Compose instalados.

### Passo a Passo (Modo DevOps)

A maneira mais simples de rodar a aplicação é utilizando o Docker Compose, que sobe o ambiente completo automaticamente.

1.  **Suba a aplicação:**
    ```bash
    docker compose up --build
    ```

2.  **Acesse a API:**
    A aplicação estará rodando em: `http://localhost:8080`

---

## 🧪 Como Rodar os Testes

O projeto conta com testes unitários (Service) e de integração (Controller).

Para rodar os testes via Docker (sem precisar de Java instalado na máquina):

```bash
# Roda os testes dentro de um container Maven temporário
docker run --rm -v "$(pwd)":/app -w /app maven:3.9.6-eclipse-temurin-17 mvn test
