import { useEffect, useState, useCallback } from "react";
import { getAllData, getAvgSalary, getCount, filterBySalary } from "../services/api";
import Navbar from "../components/Navbar";
import FileUpload from "../components/FileUpload";
import Analytics from "../components/Analytics";
import SalaryFilter from "../components/SalaryFilter";
import DataTable from "../components/DataTable";
import Charts from "../components/Charts";
import ChatBox from "../components/ChatBox";

export default function Dashboard() {
  const [data, setData] = useState([]);
  const [avgSalary, setAvgSalary] = useState(null);
  const [count, setCount] = useState(null);

  const fetchAll = useCallback(async () => {
    try {
      const [dataRes, avgRes, countRes] = await Promise.all([
        getAllData(),
        getAvgSalary(),
        getCount(),
      ]);
      setData(dataRes.data);
      setAvgSalary(avgRes.data);
      setCount(countRes.data);
    } catch {
      console.error("Failed to fetch data");
    }
  }, []);

  useEffect(() => { fetchAll(); }, [fetchAll]);

  const handleFilter = async (amount) => {
    try {
      const res = await filterBySalary(amount);
      setData(res.data);
    } catch {
      console.error("Filter failed");
    }
  };

  return (
    <div className="min-h-screen bg-gray-100">
      <Navbar />
      <div className="max-w-6xl mx-auto px-4 py-6 space-y-6">
        <FileUpload onUpload={fetchAll} />
        <Analytics avgSalary={avgSalary} count={count} />
        <SalaryFilter onFilter={handleFilter} onReset={fetchAll} />
        <ChatBox onDataReceived={setData} />
        <Charts data={data} />
        <DataTable data={data} />
      </div>
    </div>
  );
}
