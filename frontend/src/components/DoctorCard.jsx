import { MapPin, Award, Banknote, ArrowRight } from "lucide-react";
import { Link, useLocation } from "react-router-dom";
import { Portrait } from "./Common";
export default function DoctorCard({ doctor: d, detail = false }) {
  const { search } = useLocation();
  return (
    <article className="panel doctor">
      <Portrait name={"Dr " + d.name} src={d.profileImage} />
      <h2>Dr {d.name}</h2>
      <strong>{d.specialty}</strong>
      <ul>
        <li>
          <MapPin />
          {d.city}
        </li>
        <li>
          <Award />
          {d.yearsOfExperience} ans d’expérience
        </li>
        <li>
          <Banknote />
          {d.consultationPrice} MAD par consultation
        </li>
      </ul>
      {!detail && (
        <Link to={"/doctors/" + d.id} state={{ search }} className="btn light">
          Voir le profil <ArrowRight size={18} />
        </Link>
      )}
    </article>
  );
}
