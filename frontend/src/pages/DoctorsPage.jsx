import { useSearchParams } from "react-router-dom";
import {
  SearchBar,
  SpecialtyFilter,
  Pagination,
  Reset,
} from "../components/Filters";
import { LoadingSpinner, ErrorMessage } from "../components/Common";
import DoctorCard from "../components/DoctorCard";
import { useApi } from "../hooks/useApi";
export default function DoctorsPage() {
  const [params, set] = useSearchParams();
  const name = params.get("name") || "",
    specialtyId = params.get("specialtyId") || "",
    page = Number(params.get("page") || 0);
  function change(key, value) {
    const next = new URLSearchParams(params);
    next.delete("page");
    if (value) next.set(key, value);
    else next.delete(key);
    set(next, { replace: true });
  }
  const specs = useApi("/specialties");
  const { data, error } = useApi("/doctors?" + params.toString(), 200);
  return (
    <>
      <h1>Annuaire des médecins</h1>
      <section className="panel flex flex-wrap items-end gap-4 mb-7">
        <SearchBar value={name} onChange={(v) => change("name", v)} />
        <SpecialtyFilter
          items={specs.data}
          value={specialtyId}
          onChange={(v) => change("specialtyId", v)}
        />
        <Reset onClick={() => set({})} />
      </section>
      <ErrorMessage message={specs.error || error} />
      {!error &&
        (!data ? (
          <LoadingSpinner />
        ) : !data.content.length ? (
          <p>Aucun médecin ne correspond à votre recherche.</p>
        ) : (
          <>
            <p className="mb-4">
              {data.totalElements} médecin{data.totalElements > 1 ? "s" : ""}
            </p>
            <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
              {data.content.map((d) => (
                <DoctorCard key={d.id} doctor={d} />
              ))}
            </div>
            <Pagination
              pages={data.totalPages}
              page={page}
              onChange={(v) => {
                change("page", v);
                window.scrollTo(0, 0);
              }}
            />
          </>
        ))}
    </>
  );
}
