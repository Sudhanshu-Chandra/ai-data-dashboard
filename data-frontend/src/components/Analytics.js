export default function Analytics({ avgSalary, count }) {
  return (
    <div className="grid grid-cols-2 gap-4">
      <div className="bg-blue-600 text-white rounded-xl shadow p-5 text-center">
        <p className="text-sm uppercase tracking-wide">Average Salary</p>
        <p className="text-3xl font-bold mt-1">
          {avgSalary !== null ? `$${Number(avgSalary).toLocaleString()}` : "—"}
        </p>
      </div>
      <div className="bg-green-600 text-white rounded-xl shadow p-5 text-center">
        <p className="text-sm uppercase tracking-wide">Total Employees</p>
        <p className="text-3xl font-bold mt-1">{count !== null ? count : "—"}</p>
      </div>
    </div>
  );
}
