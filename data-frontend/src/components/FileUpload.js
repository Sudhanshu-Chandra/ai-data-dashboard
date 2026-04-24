import { useState } from "react";
import { uploadFile } from "../services/api";

export default function FileUpload({ onUpload }) {
  const [message, setMessage] = useState("");
  const [error, setError] = useState("");

  const handleUpload = async (e) => {
    const file = e.target.files[0];
    if (!file) return;
    const formData = new FormData();
    formData.append("file", file);
    try {
      await uploadFile(formData);
      setMessage("✅ File uploaded successfully!");
      setError("");
      onUpload();
    } catch {
      setError("❌ Upload failed. Try again.");
      setMessage("");
    }
  };

  return (
    <div className="bg-white rounded-xl shadow p-5">
      <h2 className="text-lg font-semibold mb-3 text-gray-700">📂 Upload CSV File</h2>
      <input type="file" accept=".csv" onChange={handleUpload}
        className="block w-full text-sm text-gray-500 file:mr-4 file:py-2 file:px-4 file:rounded-lg file:border-0 file:bg-blue-600 file:text-white hover:file:bg-blue-700 cursor-pointer" />
      {message && <p className="mt-3 text-green-600 font-medium">{message}</p>}
      {error && <p className="mt-3 text-red-500 font-medium">{error}</p>}
    </div>
  );
}
