import { createContext, useContext, useEffect, useState } from "react";
import { api, setToken } from "../services/api";
const AuthContext = createContext(null);
export const useAuth = () => useContext(AuthContext);
export function AuthProvider({ children }) {
  const [user, setUser] = useState(null);
  function logout() {
    setToken(null);
    setUser(null);
  }
  useEffect(() => {
    if (user) {
      const timer = setTimeout(logout, 1800000);
      return () => clearTimeout(timer);
    }
  }, [user]);
  async function login(values) {
    const { data } = await api.post("/auth/login", values);
    setToken(data.token);
    try {
      setUser((await api.get("/auth/me")).data);
    } catch (e) {
      logout();
      throw e;
    }
  }
  return (
    <AuthContext.Provider value={{ user, login, logout }}>
      {children}
    </AuthContext.Provider>
  );
}
