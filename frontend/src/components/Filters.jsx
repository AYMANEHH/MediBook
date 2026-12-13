import { Search, RotateCcw } from "lucide-react";
export function SearchBar({ value, onChange }) {
  return (
    <label className="grow">
      Nom du médecin
      <div className="relative">
        <Search className="absolute left-3 top-3.5" size={20} />
        <input
          style={{ paddingLeft: 42 }}
          type="search"
          placeholder="Rechercher un médecin"
          maxLength={201}
          value={value}
          onChange={(e) => onChange(e.target.value)}
        />
      </div>
    </label>
  );
}
export function SpecialtyFilter({ items, value, onChange }) {
  return (
    <label className="grow">
      Spécialité
      <select value={value} onChange={(e) => onChange(e.target.value)}>
        <option value="">Toutes les spécialités</option>
        {items?.map((s) => (
          <option key={s.id} value={s.id}>
            {s.name}
          </option>
        ))}
      </select>
    </label>
  );
}
export function Pagination({ page, pages, onChange }) {
  if (pages < 2) return null;
  return (
    <nav
      aria-label="Pagination"
      className="flex items-center justify-center gap-4 mt-8"
    >
      <button disabled={!page} onClick={() => onChange(page - 1)}>
        Précédent
      </button>{" "}
      {page + 1} / {pages}{" "}
      <button disabled={page + 1 >= pages} onClick={() => onChange(page + 1)}>
        Suivant
      </button>
    </nav>
  );
}
export function Reset({ onClick }) {
  return (
    <button className="flex gap-2 p-3" onClick={onClick}>
      <RotateCcw size={20} />
      Réinitialiser
    </button>
  );
}
