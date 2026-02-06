import React, { useState } from "react";
import API from "../api";

export default function Reconcile({filesUploaded}) {
  const [msg, setMsg] = useState("");

  const run = async () => {
    const res = await API.post("/reconcile/run");
    setMsg(res.data);
  };

  return (
    <div className="card p-3 shadow-sm">
      <h5 className="mb-3">Run Reconciliation</h5>
      <button className="btn btn-success" onClick={run} disabled={!filesUploaded}>
        Start Reconciliation
      </button>
      {msg && <div className="alert alert-success mt-2 p-2">{msg}</div>}
    </div>
  );
}
