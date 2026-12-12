# Projeto 2 — Sistema de Empréstimo de Equipamentos

API REST para controlar o empréstimo de equipamentos (notebooks, monitores, headsets) para as pessoas colaboradoras de uma empresa: quem está com o quê, até quando deve devolver e o que está atrasado.

## 🔗 Links

- **Aplicação no Render:** https://projeto-2-emprestimo.onrender.com
- **Repositório:** https://github.com/apmaciel/projeto-2-emprestimo

> No plano grátis do Render, o serviço "dorme" depois de 15 minutos parado. A primeira requisição pode levar quase 1 minuto. Os dados ficam no banco H2 em memória, então somem quando o serviço reinicia.

## 🛠️ Tecnologias

- Java 25
- Spring Boot 4.2 (Spring Web, Spring Data JPA)
- Banco H2 (em memória)
- JUnit 5
- Docker e Render (deploy)
- HTML, CSS e JavaScript (frontend extra)

## ▶️ Como rodar

**Pré-requisito:** Java 25 instalado. O Maven já vem junto no projeto (`mvnw`).

```bash
git clone https://github.com/apmaciel/projeto-2-emprestimo.git
cd projeto-2-emprestimo
```

No Windows:

```bash
mvnw.cmd spring-boot:run
```

No Linux ou Mac:

```bash
./mvnw spring-boot:run
```

Ou pelo IntelliJ: abrir o projeto e rodar a classe `EmprestimosApplication`.

Depois de ligar:

- **Frontend:** http://localhost:8080
- **API:** http://localhost:8080/equipamentos (e as outras rotas abaixo)
- **Console do H2:** http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:emprestimos`, usuário `sa`, sem senha)

## 🧪 Como rodar os testes

No IntelliJ: botão direito em `src/test/java` → **Run 'All Tests'**.

Ou pelo terminal:

```bash
mvnw.cmd test
```

Os testes unitários (`EquipamentoTests` e `EmprestimoTest`) cobrem as regras que moram nas entidades (R4 a R8), sem banco e sem Spring.

## 📍 Rotas

### Equipamentos

| Método | Rota | O que faz | Sucesso |
|---|---|---|---|
| GET | `/equipamentos` | Lista todos. Filtros opcionais: `?tipo=NOTEBOOK` e `?disponivel=true` | 200 |
| GET | `/equipamentos/{id}` | Busca um equipamento | 200 |
| POST | `/equipamentos` | Cadastra | 201 |
| PUT | `/equipamentos/{id}` | Atualiza nome e tipo | 200 |
| DELETE | `/equipamentos/{id}` | Remove (se nunca foi emprestado) | 204 |

### Colaboradores

| Método | Rota | O que faz | Sucesso |
|---|---|---|---|
| POST | `/colaboradores` | Cadastra | 201 |
| GET | `/colaboradores` | Lista todos | 200 |
| GET | `/colaboradores/{id}` | Busca uma pessoa | 200 |
| GET | `/colaboradores/{id}/emprestimos` |
