# PontoAPonto API

Project for managing employee time tracking and daily summaries.
Projeto para gestão de controle de ponto de funcionários e resumos diários.

---

## 🇺🇸 English Documentation

### 🚀 How to Run
1. Ensure you have Java 21 installed.
2. Run the application using Maven: `./mvnw spring-boot:run`
3. The API will be available at `http://localhost:8080`

### 📖 API Documentation (Swagger)
Once the application is running, access the interactive documentation at:
`http://localhost:8080/swagger-ui.html`

### 🛠 Main Endpoints
- **Escalas**: `/escalas` (CRUD for work schedules)
- **Funcionários**: `/funcionarios` (CRUD for employees)
- **Registros de Ponto**: `/registros-ponto` (CRUD for clock-in/out events)
- **Resumos Diários**: `/resumos-diarios`
  - `POST /processar/{funcionarioId}/{data}`: Calculates worked minutes and divergences for a specific date.

### 🧪 Database Seeding
The project is configured with a `test` profile that seeds the database with initial data (employees, scales, and points) upon startup.

---

## 🇧🇷 Documentação em Português

### 🚀 Como Executar
1. Certifique-se de ter o Java 21 instalado.
2. Execute a aplicação usando Maven: `./mvnw spring-boot:run`
3. A API estará disponível em `http://localhost:8080`

### 📖 Documentação da API (Swagger)
Com a aplicação rodando, acesse a documentação interativa em:
`http://localhost:8080/swagger-ui.html`

### 🛠 Principais Endpoints
- **Escalas**: `/escalas` (CRUD para escalas de trabalho)
- **Funcionários**: `/funcionarios` (CRUD para funcionários)
- **Registros de Ponto**: `/registros-ponto` (CRUD para batidas de ponto)
- **Resumos Diários**: `/resumos-diarios`
  - `POST /processar/{funcionarioId}/{data}`: Calcula minutos trabalhados e divergências para uma data específica.

### 🧪 Dados Iniciais (Seed)
O projeto está configurado com um perfil `test` que popula o banco de dados com dados iniciais (funcionários, escalas e pontos) ao iniciar.
