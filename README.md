# EMAIL-REPLY (AI Email Reply Generator)

A full-stack application that generates professional email replies using Google Gemini AI.

## 🚀 Tech Stack

### Backend
- Java 17
- Spring Boot
- Spring Web (REST API)
- WebClient
- Google Gemini Generative Language API

### Frontend
- React
- Vite
- JavaScript
- CSS

---

## 📂 Project Structure

Project-FullStack/
│
├── Email-writer-react/ # React frontend
│
├── email-generator-sb/ # Spring Boot backend
│
├── .gitignore
└── README.md

---

## ⚙️ Environment Setup

### Backend (.env file)

Create a `.env` file (not committed to GitHub):


> The `.env` file is ignored using `.gitignore` for security.

---

## ▶️ How to Run the Project

### 1️⃣ Run Backend (Spring Boot)

```bash
cd email-generator-sb/email-generator-sb
mvn spring-boot:run

Backend run at-->
http://localhost:8080
front end run ar -->   http://localhost:5173

cd Email-writer-react
npm install
npm run dev
 Request ->
{
  "emailContent": "Thank you for your email regarding the interview...",
  "tone": "professional"
}
Response -->
{
  "reply": "Thank you for reaching out. I appreciate the opportunity..."
}


