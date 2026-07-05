# Splatter Scale — Movie Search by Gore Rating

A movie search site where the primary filter is a 0–10 "gore rating" content-warning
scale (None/Minimal → Mild → Moderate → High → Extreme), alongside genre, title
search, and sorting.

## Structure

```
movie-gore-app/
├── backend/   Spring Boot 3 REST API (Java 17, Maven)
└── frontend/  React 18 app (Create React App)
```

## Running the backend

```bash
cd backend
mvn spring-boot:run
```

The API starts on `http://localhost:8080`.

### Endpoints

- `GET /api/movies` — search/filter/sort movies. Query params:
  - `query` — title substring match
  - `minGore`, `maxGore` — gore rating range (0–10)
  - `genre` — exact genre match (e.g. `Horror`)
  - `sortBy` — `goreRating` | `title` | `year` | `imdbRating`
  - `sortDir` — `asc` | `desc`
- `GET /api/movies/{id}` — fetch one movie
- `POST /api/movies` — add a movie (JSON body matching the `Movie` model)

Data is seeded in-memory (`MovieService`) — swap in a JPA repository + database
for persistence.

## Running the frontend

```bash
cd frontend
npm install
npm start
```

Opens on `http://localhost:3000` and talks to the backend at
`http://localhost:8080/api` by default. Override with an `.env` file:

```
REACT_APP_API_URL=http://localhost:8080/api
```

If the backend isn't running, the UI falls back to a small sample dataset so
you can still see the layout.

## Notes

- CORS is configured in `CorsConfig.java` to allow `http://localhost:3000`.
- Posters use `placehold.co` placeholders — swap in a real poster source (e.g.
  TMDB) and update `posterUrl` values.
- The gore rating is an editorial/content-warning metric, not a legal rating —
  adjust the `getGoreCategory()` thresholds in `Movie.java` as you see fit.
