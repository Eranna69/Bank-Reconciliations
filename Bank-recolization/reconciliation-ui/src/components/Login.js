import React, { useState } from "react";
import API from "../api";

export default function Login({ onLogin }) {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");

  const login = async () => {
    try {
      const res = await API.post("/auth/login", { email, password });
      onLogin(res.data); // store role/message
      localStorage.setItem("loggedIn", "true");

    } catch (e) {
      setError("Invalid login");
    }
  };

  return (
    <div className="container mt-5" style={{ maxWidth: 400 }}>
        
      <h3 className="mb-3 text-center">Login</h3>

      <input
        className="form-control mb-2"
        placeholder="Email"
        onChange={(e) => setEmail(e.target.value)}
      />

      <input
        type="password"
        className="form-control mb-2"
        placeholder="Password"
        onChange={(e) => setPassword(e.target.value)}
      />

      <button className="btn btn-primary w-100" onClick={login}>
        Login
      </button>

      {error && <p className="text-danger mt-2">{error}</p>}
    </div>
  );
}
