import { LoaderCircle, Stethoscope } from "lucide-react";
export function LoadingSpinner() {
  return (
    <p role="status" className="flex gap-2">
      <LoaderCircle className="animate-spin" />
      Chargement…
    </p>
  );
}
export function ErrorMessage({ message }) {
  return message ? (
    <p className="text-red-700 my-3" role="alert">
      {message}
    </p>
  ) : null;
}
export function Portrait({ src, name }) {
  if (!src)
    return (
      <div className="portrait grid place-items-center bg-cyan-50">
        <Stethoscope />
      </div>
    );
  if (!src.startsWith("/portraits.png#"))
    return <img className="portrait object-cover" alt={name} src={src} />;
  const i = Number(src.split("#")[1]);
  return (
    <div
      className="portrait"
      role="img"
      aria-label={name}
      style={{
        backgroundImage: "url(/portraits.png)",
        backgroundSize: "400%",
        backgroundPosition:
          ((i % 4) * 100) / 3 + "% " + (Math.floor(i / 4) * 100) / 3 + "%",
      }}
    />
  );
}
