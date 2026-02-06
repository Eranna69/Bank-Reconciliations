import React, { useEffect, useState } from "react";
import Login from "./components/Login";
import FileUpload from "./components/FileUpload";
import Reconcile from "./components/Reconcile";
import Dashboard from "./components/Dashboard";

function App() {
  const [user, setUser] = useState(null);
  const [filesUploaded, setFilesUploaded] = useState(false);

  useEffect(() => {
    if (localStorage.getItem("loggedIn") === "true") {
      setUser({ role: "ADMIN" });  
    }
  }, []);

  const handleLogout = () => {
    localStorage.removeItem("loggedIn");
    setUser(null);
    window.location.reload();
  };

  if (!user) return <Login onLogin={setUser} />;

  return (
    <>
      {/* Navbar */}
      <nav className="navbar navbar-expand-lg navbar-dark bg-dark px-3">
        <span className="navbar-brand fw-bold">
          Bank Reconciliation System
        </span>

        <div className="ms-auto d-flex align-items-center gap-3">
          <span className="badge bg-success">Admin</span>
          <button className="btn btn-outline-light btn-sm" onClick={handleLogout}>
            Logout
          </button>
        </div>
      </nav>

      {/* Main Content */}
      <div className="container py-4">
        <div className="row g-3">
          <div className="col-md-6">
            <FileUpload onUploaded={() => setFilesUploaded(true)} />
          </div>
          <div className="col-md-6">
            <Reconcile filesUploaded={filesUploaded} />
          </div>
        </div>

        <div className="mt-4">
          <Dashboard />
        </div>
      </div>
    </>
  );
}

export default App;
