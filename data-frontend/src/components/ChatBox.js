import { useState, useRef, useEffect } from "react";
import { askAIQuery } from "../services/api";

const suggestions = [
  "Show all employees",
  "Average salary",
  "How many employees?",
  "Employees with salary above 50000",
  "Total salary",
];

export default function ChatBox({ onDataReceived }) {
  const [messages, setMessages] = useState([
    { role: "ai", text: "👋 Hi! Ask me anything about your employee data." },
  ]);
  const [input, setInput] = useState("");
  const [loading, setLoading] = useState(false);
  const bottomRef = useRef(null);

  useEffect(() => {
    bottomRef.current?.scrollIntoView({ behavior: "smooth" });
  }, [messages]);

  const sendMessage = async (question) => {
    const q = question || input.trim();
    if (!q) return;

    setMessages((prev) => [...prev, { role: "user", text: q }]);
    setInput("");
    setLoading(true);

    try {
      const res = await askAIQuery(q);
      const { insight, data, action } = res.data;

      setMessages((prev) => [
        ...prev,
        { role: "ai", text: `🧠 ${insight}`, action, data },
      ]);

      if (data && Array.isArray(data) && data.length > 0) {
        onDataReceived(data);
      }
    } catch {
      setMessages((prev) => [
        ...prev,
        { role: "ai", text: "❌ Something went wrong. Please try again." },
      ]);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="bg-white rounded-xl shadow p-5 flex flex-col gap-3">
      <h2 className="text-lg font-semibold text-gray-700">🤖 AI Query Assistant</h2>

      {/* Suggestions */}
      <div className="flex flex-wrap gap-2">
        {suggestions.map((s, i) => (
          <button key={i} onClick={() => sendMessage(s)}
            className="text-xs bg-blue-50 text-blue-600 border border-blue-200 px-3 py-1 rounded-full hover:bg-blue-100 transition">
            {s}
          </button>
        ))}
      </div>

      {/* Chat Messages */}
      <div className="h-64 overflow-y-auto flex flex-col gap-2 bg-gray-50 rounded-lg p-3">
        {messages.map((msg, i) => (
          <div key={i} className={`flex ${msg.role === "user" ? "justify-end" : "justify-start"}`}>
            <div className={`max-w-xs px-4 py-2 rounded-2xl text-sm shadow-sm ${
              msg.role === "user"
                ? "bg-blue-600 text-white rounded-br-none"
                : "bg-white text-gray-800 border border-gray-200 rounded-bl-none"
            }`}>
              {msg.text}
              {msg.data && !Array.isArray(msg.data) && (
                <p className="mt-1 font-bold text-blue-700 text-base">
                  {typeof msg.data === "number" ? msg.data.toLocaleString() : msg.data}
                </p>
              )}
            </div>
          </div>
        ))}
        {loading && (
          <div className="flex justify-start">
            <div className="bg-white border border-gray-200 px-4 py-2 rounded-2xl rounded-bl-none text-sm text-gray-400 animate-pulse">
              Thinking...
            </div>
          </div>
        )}
        <div ref={bottomRef} />
      </div>

      {/* Input */}
      <div className="flex gap-2">
        <input
          type="text"
          value={input}
          onChange={(e) => setInput(e.target.value)}
          onKeyDown={(e) => e.key === "Enter" && sendMessage()}
          placeholder="Ask anything... e.g. show employees with salary above 60000"
          className="flex-1 border border-gray-300 rounded-lg px-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-400"
        />
        <button onClick={() => sendMessage()}
          disabled={loading}
          className="bg-blue-600 text-white px-5 py-2 rounded-lg hover:bg-blue-700 transition disabled:opacity-50">
          Send
        </button>
      </div>
    </div>
  );
}
