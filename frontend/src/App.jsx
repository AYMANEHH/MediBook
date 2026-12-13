import { Routes, Route, Link } from "react-router-dom";
import { Navbar, Footer } from "./layouts/Layout";
import Home from "./pages/Home";
import AuthPage from "./pages/AuthPage";
import DoctorsPage from "./pages/DoctorsPage";
import DoctorProfilePage from "./pages/DoctorProfilePage";
import ProtectedRoute from "./routes/ProtectedRoute";
import { useAuth } from "./context/AuthContext";
export default function App() {
  const { user } = useAuth();
  return (
    <>
      <Navbar />
      <main className="wrap">
        <Routes>
          <Route path="/" element={<Home />} />
          <Route
            path="/register"
            element={<AuthPage key="register" register />}
          />
          <Route path="/login" element={<AuthPage key="login" />} />
          <Route path="/doctors" element={<DoctorsPage />} />
          <Route path="/doctors/:id" element={<DoctorProfilePage />} />
          <Route
            path="/me"
            element={
              <ProtectedRoute>
                <section className="panel form">
                  <h1>Mon compte</h1>
                  <h2>
                    {user?.firstName} {user?.lastName}
                  </h2>
                  <p>{user?.email}</p>
                  <Link to="/doctors">Consulter l’annuaire</Link>
                </section>
              </ProtectedRoute>
            }
          />
          <Route
            path="*"
            element={
              <section className="form">
                <h1>404 · Page introuvable</h1>
                <Link to="/">Retour à l’accueil</Link>
              </section>
            }
          />
        </Routes>
      </main>
      <Footer />
    </>
  );
}
