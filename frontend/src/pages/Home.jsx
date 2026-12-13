import { Link, useNavigate } from "react-router-dom";
import {
  Search,
  ArrowUpRight,
  Stethoscope,
  HeartPulse,
  Baby,
  Brain,
  Eye,
  Sun,
  Smile,
  Flower2,
} from "lucide-react";
import { Portrait, LoadingSpinner, ErrorMessage } from "../components/Common";
import { useApi } from "../hooks/useApi";
const icons = {
  Cardiologie: HeartPulse,
  Dermatologie: Sun,
  Pédiatrie: Baby,
  Ophtalmologie: Eye,
  Neurologie: Brain,
  Psychiatrie: Smile,
  Gynécologie: Flower2,
};
export default function Home() {
  const navigate = useNavigate();
  const { data, error } = useApi("/specialties");
  return (
    <>
      <section className="hero">
        <div>
          <div className="eyebrow">ANNUAIRE MÉDICAL AU MAROC</div>
          <h1>
            Trouvez le médecin
            <br />
            qui <em>vous convient.</em>
          </h1>
          <p>
            Explorez les spécialités, comparez les tarifs et découvrez les
            médecins de votre ville.
          </p>
          <form
            className="quick"
            onSubmit={(e) => {
              e.preventDefault();
              navigate(
                "/doctors?name=" +
                  encodeURIComponent(e.target.elements.name.value),
              );
            }}
          >
            <Search />
            <input
              name="name"
              aria-label="Nom du médecin"
              placeholder="Nom du médecin"
            />
            <button className="btn">Rechercher</button>
          </form>
        </div>
        <div className="mosaic" aria-hidden="true">
          {[0, 3, 1, 14].map((i) => (
            <Portrait key={i} src={"/portraits.png#" + i} />
          ))}
          <span>
            <HeartPulse size={40} />
          </span>
        </div>
      </section>
      <div className="flex justify-between gap-3 items-center mb-6">
        <h2>Explorer par spécialité</h2>
        <Link className="flex gap-1" to="/doctors">
          Tous les médecins <ArrowUpRight />
        </Link>
      </div>
      {error ? (
        <ErrorMessage message={error} />
      ) : !data ? (
        <LoadingSpinner />
      ) : (
        <div className="grid sm:grid-cols-2 lg:grid-cols-4 gap-4">
          {data.map((s) => {
            const Icon = icons[s.name] || Stethoscope;
            return (
              <Link
                className="panel tile"
                key={s.id}
                to={"/doctors?specialtyId=" + s.id}
              >
                <Icon />
                {s.name}
              </Link>
            );
          })}
        </div>
      )}
    </>
  );
}
