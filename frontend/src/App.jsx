import { useEffect, useState } from 'react';

// Group a flat, hop-sorted list into [[hop, items], ...]
function groupByHop(items) {
  const groups = new Map();
  for (const item of items) {
    if (!groups.has(item.hops)) groups.set(item.hops, []);
    groups.get(item.hops).push(item);
  }
  return [...groups.entries()].sort((a, b) => a[0] - b[0]);
}

export default function App() {
  const [artists, setArtists] = useState([]);
  const [artist, setArtist] = useState('');
  const [hops, setHops] = useState(2);
  const [results, setResults] = useState([]);
  const [status, setStatus] = useState('idle');
  const [error, setError] = useState('');

  // Load the artist list once.
  useEffect(() => {
    fetch('/api/artists')
      .then((r) => {
        if (!r.ok) throw new Error(`Could not load artists (${r.status})`);
        return r.json();
      })
      .then((list) => {
        setArtists(list);
        setArtist(list[0] ?? '');
      })
      .catch((e) => setError(e.message));
  }, []);

  // Refetch recommendations whenever the artist or hop count changes.
  useEffect(() => {
    if (!artist) return;
    const controller = new AbortController();
    setStatus('loading');
    setError('');

    fetch(
      `/api/recommendations?artist=${encodeURIComponent(artist)}&hops=${hops}`,
      { signal: controller.signal }
    )
      .then((r) => {
        if (!r.ok) throw new Error(`Request failed (${r.status})`);
        return r.json();
      })
      .then((data) => {
        setResults(data);
        setStatus('done');
      })
      .catch((e) => {
        if (e.name === 'AbortError') return;
        setError(e.message);
        setStatus('error');
      });

    return () => controller.abort();
  }, [artist, hops]);

  const groups = groupByHop(results);

  return (
    <main className="page">
      <header className="hero">
        <h1>Next show</h1>
        <p className="lede">
          Pick an artist you love. We follow shared genres and listeners outward, one hop at a time,
          to find who sits close by.
        </p>
      </header>

      <section className="controls" aria-label="Search options">
        <label className="field">
          <span>Favorite artist</span>
          <select value={artist} onChange={(e) => setArtist(e.target.value)}>
            {artists.map((name) => (
              <option key={name} value={name}>{name}</option>
            ))}
          </select>
        </label>

        <label className="field">
          <span>Hops away: <output>{hops}</output></span>
          <input
            type="range"
            min="1"
            max="4"
            step="1"
            value={hops}
            onChange={(e) => setHops(Number(e.target.value))}
          />
        </label>
      </section>

      {error && <p className="error" role="alert">{error}</p>}
      {status === 'loading' && <p className="muted">Walking the graph…</p>}
      {status === 'done' && results.length === 0 && (
        <p className="muted">Nothing within {hops} {hops === 1 ? 'hop' : 'hops'}. Try a wider search.</p>
      )}

      <ol className="rail">
        {groups.map(([hop, items]) => (
          <li key={hop} className="ring">
            <h2>
              <span className="hop-number">{hop}</span>
              {hop === 1 ? 'hop away' : 'hops away'}
            </h2>
            <ul>
              {items.map((item) => (
                <li key={item.name} className="card">
                  <span className="name">{item.name}</span>
                  <span className="reason">
                    via {item.via}
                    {' · '}
                    {item.sharedGenres.length > 0 ? item.sharedGenres.join(', ') : 'shared listeners'}
                  </span>
                </li>
              ))}
            </ul>
          </li>
        ))}
      </ol>
    </main>
  );
}
