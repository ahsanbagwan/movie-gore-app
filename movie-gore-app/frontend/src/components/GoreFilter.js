import React from 'react';

const GENRES = ['all', 'Horror', 'Thriller', 'Sci-Fi', 'Comedy', 'Family', 'Adventure', 'Drama', 'Animation', 'Mystery', 'Slasher'];

export default function GoreFilter({ minGore, maxGore, onRangeChange, genre, onGenreChange, sortBy, sortDir, onSortChange }) {
  return (
    <div className="gore-filter">
      <div className="filter-group range-group">
        <label>
          Gore level <span className="range-readout">{minGore.toFixed(0)} – {maxGore.toFixed(0)}</span>
        </label>
        <div className="dual-range">
          <div className="dual-range-track" style={{
            left: `${(minGore / 10) * 100}%`,
            right: `${100 - (maxGore / 10) * 100}%`
          }} />
          <input
            type="range"
            min="0"
            max="10"
            step="0.5"
            value={minGore}
            onChange={(e) => {
              const v = Math.min(parseFloat(e.target.value), maxGore);
              onRangeChange(v, maxGore);
            }}
          />
          <input
            type="range"
            min="0"
            max="10"
            step="0.5"
            value={maxGore}
            onChange={(e) => {
              const v = Math.max(parseFloat(e.target.value), minGore);
              onRangeChange(minGore, v);
            }}
          />
        </div>
        <div className="range-labels">
          <span>None</span>
          <span>Extreme</span>
        </div>
      </div>

      <div className="filter-group">
        <label htmlFor="genre-select">Genre</label>
        <select id="genre-select" value={genre} onChange={(e) => onGenreChange(e.target.value)}>
          {GENRES.map((g) => (
            <option key={g} value={g}>{g === 'all' ? 'All genres' : g}</option>
          ))}
        </select>
      </div>

      <div className="filter-group">
        <label htmlFor="sort-select">Sort by</label>
        <select
          id="sort-select"
          value={`${sortBy}-${sortDir}`}
          onChange={(e) => {
            const [by, dir] = e.target.value.split('-');
            onSortChange(by, dir);
          }}
        >
          <option value="goreRating-asc">Gore rating: low to high</option>
          <option value="goreRating-desc">Gore rating: high to low</option>
          <option value="imdbRating-desc">Rating: best first</option>
          <option value="year-desc">Year: newest first</option>
          <option value="title-asc">Title: A–Z</option>
        </select>
      </div>
    </div>
  );
}
