import React from 'react';
import GoreMeter from './GoreMeter';

export default function MovieCard({ movie }) {
  return (
    <article className="movie-card">
      <div className="movie-poster-wrap">
        <img src={movie.posterUrl} alt={`${movie.title} poster`} className="movie-poster" loading="lazy" />
        <GoreMeter rating={movie.goreRating} category={movie.goreCategory} />
      </div>
      <div className="movie-info">
        <h3 className="movie-title">{movie.title} <span className="movie-year">{movie.year}</span></h3>
        <p className="movie-director">Dir. {movie.director}</p>
        <div className="movie-genres">
          {movie.genres.map((g) => (
            <span key={g} className="genre-chip">{g}</span>
          ))}
        </div>
        <p className="movie-description">{movie.description}</p>
        <div className="movie-imdb">★ {movie.imdbRating.toFixed(1)}</div>
      </div>
    </article>
  );
}
