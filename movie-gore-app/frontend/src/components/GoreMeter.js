import React from 'react';

const CATEGORY_COLOR = {
  'None/Minimal': '#4F8A5B',
  'Mild': '#B7A23A',
  'Moderate': '#D97C2B',
  'High': '#C41E3A',
  'Extreme': '#7A0C1E',
};

export default function GoreMeter({ rating, category }) {
  const pct = Math.max(0, Math.min(100, (rating / 10) * 100));
  const color = CATEGORY_COLOR[category] || '#C41E3A';

  return (
    <div className="gore-meter" title={`Gore rating: ${rating.toFixed(1)} / 10 — ${category}`}>
      <div className="gore-meter-tube">
        <div
          className="gore-meter-fill"
          style={{ height: `${pct}%`, background: color }}
        >
          <div className="gore-meter-drip" style={{ background: color }} />
        </div>
      </div>
      <div className="gore-meter-readout">
        <span className="gore-meter-value">{rating.toFixed(1)}</span>
        <span className="gore-meter-label">{category}</span>
      </div>
    </div>
  );
}
