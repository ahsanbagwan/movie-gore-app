import React, { useEffect, useMemo, useState, useCallback } from 'react';
import './App.css';
import SearchBar from './components/SearchBar';
import GoreFilter from './components/GoreFilter';
import MovieCard from './components/MovieCard';
import { searchMovies } from './api';

// Fallback dataset used only if the backend API is unreachable, so the UI
// still has something to show while you're wiring up the Spring Boot service.
const FALLBACK_MOVIES = [
  { id: 1, title: 'The Princess Bride', year: 1987, genres: ['Adventure', 'Comedy', 'Family'], director: 'Rob Reiner', posterUrl: 'https://placehold.co/300x445?text=Princess+Bride', description: 'A classic fairy-tale adventure with swashbuckling and romance.', goreRating: 0.5, imdbRating: 8.0, goreCategory: 'None/Minimal' },
  { id: 2, title: 'The Thing', year: 1982, genres: ['Horror', 'Sci-Fi'], director: 'John Carpenter', posterUrl: 'https://placehold.co/300x445?text=The+Thing', description: 'A shape-shifting alien creature infiltrates an Antarctic research station.', goreRating: 8.0, imdbRating: 8.2, goreCategory: 'High' },
  { id: 3, title: 'Terrifier 2', year: 2022, genres: ['Horror', 'Slasher'], director: 'Damien Leone', posterUrl: 'https://placehold.co/300x445?text=Terrifier+2', description: 'Art the Clown returns to terrorize a teenage girl and her younger brother.', goreRating: 10.0, imdbRating: 6.5, goreCategory: 'Extreme' },
];

export default function App() {
  const [query, setQuery] = useState('');
  const [minGore, setMinGore] = useState(0);
  const [maxGore, setMaxGore] = useState(10);
  const [genre, setGenre] = useState('all');
  const [sortBy, setSortBy] = useState('goreRating');
  const [sortDir, setSortDir] = useState('asc');

  const [movies, setMovies] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [usingFallback, setUsingFallback] = useState(false);

  const fetchMovies = useCallback(async () => {
    setLoading(true);
    setError(null);
    try {
      const data = await searchMovies({ query, minGore, maxGore, genre, sortBy, sortDir });
      setMovies(data);
      setUsingFallback(false);
    } catch (err) {
      setError(err.message);
      setUsingFallback(true);
      setMovies(FALLBACK_MOVIES);
    } finally {
      setLoading(false);
    }
  }, [query, minGore, maxGore, genre, sortBy, sortDir]);

  useEffect(() => {
    const timer = setTimeout(fetchMovies, 250); // debounce
    return () => clearTimeout(timer);
  }, [fetchMovies]);

  const resultCount = movies.length;

  const heading = useMemo(() => {
    if (loading) return 'Searching...';
    if (resultCount === 0) return 'No matches';
    return `${resultCount} title${resultCount === 1 ? '' : 's'}`;
  }, [loading, resultCount]);

  return (
    <div className="app">
      <header className="hero">
        <div className="hero-eyebrow">SPLATTER SCALE</div>
        <h1>Find your threshold.</h1>
        <p className="hero-sub">
          Search films and dial in exactly how much blood you can stomach — from
          bloodless family fare to full splatter.
        </p>
        <SearchBar value={query} onChange={setQuery} />
      </header>

      <main className="content">
        <aside className="sidebar">
          <GoreFilter
            minGore={minGore}
            maxGore={maxGore}
            onRangeChange={(min, max) => { setMinGore(min); setMaxGore(max); }}
            genre={genre}
            onGenreChange={setGenre}
            sortBy={sortBy}
            sortDir={sortDir}
            onSortChange={(by, dir) => { setSortBy(by); setSortDir(dir); }}
          />
        </aside>

        <section className="results">
          <div className="results-header">
            <span>{heading}</span>
            {usingFallback && (
              <span className="fallback-notice">
                API unreachable — showing sample titles. Start the Spring Boot backend on :8080.
              </span>
            )}
          </div>

          {loading && movies.length === 0 ? (
            <div className="state-message">Loading...</div>
          ) : resultCount === 0 ? (
            <div className="state-message">No films match that combination. Try widening the gore range.</div>
          ) : (
            <div className="movie-grid">
              {movies.map((m) => (
                <MovieCard key={m.id} movie={m} />
              ))}
            </div>
          )}
        </section>
      </main>
    </div>
  );
}
