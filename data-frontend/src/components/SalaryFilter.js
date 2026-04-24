import { useState } from "react";

export default function SalaryFilter({ onFilter, onReset }) {
  const [amount, setAmount] = useState("");

  const handleFilter = () => {
    if (amount) onFilter(amount);
  };

  const handleReset = () => {
    setAmount("");
    onReset();
  };

  return (
    <div className="bg-white rounded-xl shadow p-5">
      <h2 className="text-lg font-semibold mb-3 text-gray-700">🔍 Filter by Salary</h2>
      <div className="flex gap-3">
        <input
          type="number"
          placeholder="Enter minimum salary..."
          value={amount}
          onChange={(e) => setAmount(e.target.value)}
          className="border border-gray-300 rounded-lg px-4 py-2 w-full focus:outline-none focus:ring-2 focus:ring-blue-400"
        />
        <button onClick={handleFilter}
          className="bg-blue-600 text-white px-5 py-2 rounded-lg hover:bg-blue-700 transition">
          Filter
        </button>
        <button onClick={handleReset}
          className="bg-gray-200 text-gray-700 px-5 py-2 rounded-lg hover:bg-gray-300 transition">
          Reset
        </button>
      </div>
    </div>
  );
}
