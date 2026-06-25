# DinnerTime

DinnerTime is a small recipe finder web app. Users enter ingredients they already have at home, and the app suggests recipes from a bundled recipe dataset.

I built this project as a backend-focused prototype and as a way to experiment with **Kotlin for backend development**. My goal was to keep the app simple, learn more about Spring Boot with Kotlin, and avoid adding frontend complexity that was not needed for the core use case.

## Live Demo

https://sastresa-production.up.railway.app/

## What It Does

- Lets users enter ingredients as comma-separated text.
- Normalizes the input so searches are more forgiving.
- Shows the parsed ingredient list back to the user.
- Ranks recipes by the number of matching ingredients.
- Shows recipe details with ingredients and instructions when available.
- Imports recipe data from a bundled `recipes-en.json` file into PostgreSQL.

## User Stories

1. As a hungry user, I want to enter the ingredients I already have at home so that I can find recipes I can cook without shopping.
2. As a user, I want to see the ingredients I entered as a list so that I can confirm the app searched with the right items.
3. As a user, I want to see matching recipes ranked by relevance so that I can quickly choose a recipe based on what I have available.

## Tech Stack

- Kotlin
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Mustache server-rendered HTML
- Gradle
- Docker / Docker Compose
- Railway for deployment

## Architecture

The project uses a lightweight layered structure:

```text
Controller
-> Use Case
-> Repository
-> PostgreSQL
-> View Model
-> Mustache template
```

Main parts:

- `DinnerTimeController`: handles web routes.
- `SearchRecipesUseCase`: parses user input and ranks matching recipes.
- `GetRecipeUseCase`: loads one recipe for the detail page.
- `ImportRecipesUseCase`: imports the bundled JSON dataset.
- `RecipeRepository`: Spring Data JPA repository.
- `RecipeEntity`: database model.
- `HomeViewModel` and `RecipeViewModel`: data prepared for the templates.

## Local Setup

Start PostgreSQL:

```bash
docker compose up -d postgres
```

Run the app:

```bash
./gradlew bootRun
```

Open:

```text
http://localhost:8080
```

Run tests:

```bash
./gradlew test
```

## Configuration

The app uses local defaults, but can also read deployment environment variables:

```properties
server.port=${PORT:8080}
spring.datasource.url=${DATABASE_URL:jdbc:postgresql://localhost:5432/dinnertime}
spring.datasource.username=${PGUSER:postgres}
spring.datasource.password=${PGPASSWORD:postgres}
```

On startup, the app imports recipes from `src/main/resources/recipes-en.json` when the database is empty.

## Deployment

The app is deployed on Railway using the included `Dockerfile`.

Railway needs a PostgreSQL service and a JDBC-style `DATABASE_URL`, for example:

```text
jdbc:postgresql://<host>:<port>/<database>
```

## Known Limitations

- Ingredient matching is simple text matching.
- Plurals and synonyms are not fully handled.
- The ranking treats all matched ingredients equally.
- There are no user accounts or saved pantry lists.
- The UI is intentionally minimal.

## Future Improvements

- Better ingredient normalization, including plurals and quantities.
- Ignore or down-rank common pantry ingredients like salt, water, and oil.
- Show match counts or match percentage.
- Add filters for cooking time, category, or cuisine.
- Improve the empty state and visual design.
- Use PostgreSQL full-text search or ingredient tables for larger datasets.

## AI Usage

I used ChatGPT/Codex as a coding assistant during the project.

I used it mainly to:

- discuss simple architecture options for a Kotlin/Spring Boot prototype
- troubleshoot Spring Boot, PostgreSQL, and Railway deployment issues
- review error messages and understand the cause of failures
- get suggestions for tests and small refactorings

I validated and refined the generated suggestions by:

- reading and adapting the code before keeping it
- running the automated test suite with `./gradlew test`
- manually testing the app in the browser
- checking that the app worked locally with PostgreSQL
- deploying it to Railway and verifying the public app URL
