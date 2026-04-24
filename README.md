 AI Data Analyst Dashboard

 Overview
This project allows users to analyze employee data using natural language queries powered by AI.  
Users can ask questions like *"average salary"* or *"employees with salary above 50000"* and get instant results.

---

 Features
- AI-based query processing
- Employee filtering (salary, etc.)
- Average salary calculation
- Employee count
- Interactive dashboard UI
- Fallback logic (works even if AI fails)

---

 Tech Stack

Backend:
- Java
- Spring Boot
- REST APIs

 Frontend:
- React.js
- Tailwind CSS

---

 API Endpoints

- `/api/ai/query` → AI query processing  
- `/api/file/all` → Get all employees  
- `/api/file/filter/salary/{amount}` → Filter employees  
- `/api/file/avg-salary` → Average salary  
- `/api/file/count` → Employee count  

---

 How to Run

 Backend

```bash
cd data-analyst-dashboard
mvn spring-boot:run

 Frontend Repository
https://github.com/Sudhanshu-Chandra/ai-data-dashboard-frontend
