import axios from "axios";

const BASE = "http://localhost:7070/api/file";
const AI_BASE = "http://localhost:7070/api/ai";

export const uploadFile = (formData) => axios.post(`${BASE}/upload`, formData);
export const getAllData = () => axios.get(`${BASE}/all`);
export const filterBySalary = (amount) => axios.get(`${BASE}/filter/salary/${amount}`);
export const getAvgSalary = () => axios.get(`${BASE}/avg-salary`);
export const getCount = () => axios.get(`${BASE}/count`);
export const askAIQuery = (question) => axios.post(`${AI_BASE}/query`, { question });
