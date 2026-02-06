import React, { useEffect, useState } from "react";
import API from "../api";

export default function Dashboard() {
  const [metrics, setMetrics] = useState(null);
  const [invoices, setInvoices] = useState([]);

  useEffect(() => {
    load();
  }, []);

  const load = async () => {
    const m = await API.get("/dashboard/metrics");
    const inv = await API.get("/dashboard/invoices");
    setMetrics(m.data);
    setInvoices(inv.data);
  };

  return (
    <div>
      <h5 className="mb-3">Dashboard</h5>

      {metrics && (
        <div className="row g-2 mb-3">
          <div className="col-md-3">
            <div className="card p-2 shadow-sm">
              <small>Total Invoices</small>
              <h6>{metrics.totalInvoices}</h6>
            </div>
          </div>
          <div className="col-md-3">
            <div className="card p-2 shadow-sm">
              <small>Total Transactions</small>
              <h6>{metrics.totalTransactions}</h6>
            </div>
          </div>
          <div className="col-md-3">
            <div className="card p-2 shadow-sm">
              <small>Matched %</small>
              <h6>{metrics.matchedPercentByCount.toFixed(2)}%</h6>
            </div>
          </div>
          <div className="col-md-3">
            <div className="card p-2 shadow-sm">
              <small>Outstanding</small>
              <h6>{metrics.totalOutstanding}</h6>
            </div>
          </div>
        </div>
      )}

      <div className="card shadow-sm">
        <div className="card-header fw-semibold">Invoices</div>
        <div className="table-responsive">
          <table className="table table-sm table-striped mb-0">
            <thead>
              <tr>
                <th>ID</th>
                <th>Client</th>
                <th>Amount</th>
                <th>Status</th>
                <th>Confidence</th>
              </tr>
            </thead>
            <tbody>
              {invoices.map((i) => (
                <tr key={i.id}>
                  <td>{i.id}</td>
                  <td>{i.clientName}</td>
                  <td>{i.amount}</td>
                  <td>
                    <span className={`badge ${i.status === "paid" ? "bg-success" : i.status === "partially_paid" ? "bg-warning" : "bg-secondary"}`}>
                      {i.status}
                    </span>
                  </td>
                  <td>{i.confidenceScore}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
        <a
  href="http://localhost:8082/export/reconciliation.csv"
  className="btn btn-outline-primary mb-2"
>
  Export CSV
</a>

      </div>
    </div>
  );
}
