import React, { useState } from "react";
import API from "../api";

export default function FileUpload({ onUploaded }) {
  const [invoiceFile, setInvoiceFile] = useState(null);
  const [txnFile, setTxnFile] = useState(null);
  const [msg, setMsg] = useState("");

  const upload = async () => {
    try {
      if (invoiceFile) {
        const fd1 = new FormData();
        fd1.append("file", invoiceFile);
        await API.post("/upload/invoices", fd1);
      }

      if (txnFile) {
        const fd2 = new FormData();
        fd2.append("file", txnFile);
        await API.post("/upload/transactions", fd2);

      }

      setMsg("Upload successful ✅");
       onUploaded();
      window.location.reload();

    } catch (e) {
      setMsg("Upload failed ❌");
    }
  };

  return (
    <div className="card p-3 shadow-sm">
      <h5 className="mb-3">Upload CSV Files</h5>

      <div className="mb-2">
        <label className="form-label">Internal Ledger</label>
        <input className="form-control" type="file" onChange={(e) => setInvoiceFile(e.target.files[0])} />
      </div>

      <div className="mb-2">
        <label className="form-label">Bank Statement</label>
        <input className="form-control" type="file" onChange={(e) => setTxnFile(e.target.files[0])} />
      </div>

      <button className="btn btn-primary mt-2" onClick={upload}   disabled={!invoiceFile || !txnFile}
>
        Upload Files
      </button>

      {msg && <div className="alert alert-info mt-2 p-2">{msg}</div>}
    </div>
  );
}
