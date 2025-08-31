import { createContext, useContext, useEffect, useState } from "react";
import { AuthService } from "../src/lib/auth";
import { jwtDecode } from "jwt-decode"; // ✅ fixed import

const AuthContext = createContext();

export function AuthProvider({ children }) {
  const [user, setUser] = useState(null);
  const [isLoading, setIsLoading] = useState(true);
  const [isAuthenticated, setIsAuthenticated] = useState(false);

  useEffect(() => {
    const token = AuthService.getToken();
    if (token) {
      const decoded = jwtDecode(token); // ✅ works now
      const now = Math.floor(Date.now() / 1000);

      if (decoded.exp && decoded.exp > now) {
        setIsAuthenticated(true);
        setUser(decoded.sub);
      } else {
        AuthService.removeToken();
        setIsAuthenticated(false);
      }
    } else {
      setIsAuthenticated(false);
    }
    setIsLoading(false);
  }, []);

  const login = async (data) => {
    try {
      const response = await AuthService.login(data);
      AuthService.setToken(response.token);

      const decoded = jwtDecode(response.token); // ✅
      setUser(decoded.sub);
      setIsAuthenticated(true);
    } catch (error) {
      throw error;
    }
  };

  const register = async (data) => {
    try {
      await AuthService.register(data);
      await login({ email: data.email, password: data.password });
    } catch (error) {
      throw error;
    }
  };

  const logout = () => {
    AuthService.removeToken();
    setUser(null);
    setIsAuthenticated(false);
  };

  const value = {
    user,
    isLoading,
    isAuthenticated,
    login,
    logout,
    register,
  };

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  const context = useContext(AuthContext);
  if (context === undefined) {
    throw new Error("useAuth must be used within an AuthProvider");
  }
  return context;
}
