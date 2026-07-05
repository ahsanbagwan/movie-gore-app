const BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';

export async function searchMovies({ query, minGore, maxGore, genre, sortBy, sortDir }) {
  const params = new URLSearchParams();
  if (query) params.set('query', query);
  if (minGore !== undefined && minGore !== null) params.set('minGore', minGore);
  if (maxGore !== undefined && maxGore !== null) params.set('maxGore', maxGore);
  if (genre && genre !== 'all') params.set('genre', genre);
  if (sortBy) params.set('sortBy', sortBy);
  if (sortDir) params.set('sortDir', sortDir);

  const res = await fetch(`${BASE_URL}/movies?${params.toString()}`);
  if (!res.ok) {
    throw new Error(`Failed to fetch movies: ${res.status}`);
  }
  return res.json();
}
