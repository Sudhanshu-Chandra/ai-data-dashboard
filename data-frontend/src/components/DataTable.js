export default function DataTable({ data }) {
  if (!data.length)
    return <p className="text-gray-400 text-center py-6">No data available.</p>;

  return (
    <div className="bg-white rounded-xl shadow p-5 overflow-x-auto">
      <h2 className="text-lg font-semibold mb-3 text-gray-700">📋 Employee Data</h2>
      <table className="w-full text-sm text-left">
        <thead className="bg-blue-600 text-white">
          <tr>
            <th className="px-4 py-3 rounded-tl-lg">#</th>
            <th className="px-4 py-3">Name</th>
            <th className="px-4 py-3">Age</th>
            <th className="px-4 py-3 rounded-tr-lg">Salary</th>
          </tr>
        </thead>
        <tbody>
          {data.map((row, i) => (
            <tr key={i} className={i % 2 === 0 ? "bg-gray-50" : "bg-white"}>
              <td className="px-4 py-2 text-gray-500">{i + 1}</td>
              <td className="px-4 py-2 font-medium text-gray-800">{row.name}</td>
              <td className="px-4 py-2 text-gray-600">{row.age}</td>
              <td className="px-4 py-2 text-green-700 font-semibold">
                ${Number(row.salary).toLocaleString()}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
