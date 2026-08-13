# AI Career Coach 🚀

A full-stack web application that leverages Google's Gemini AI to act as an automated technical recruiter. By analyzing a candidate's uploaded resume alongside a specific job description, the application dynamically generates targeted technical interview questions to test the candidate's knowledge gaps.

## ✨ Features
* **Intelligent PDF Parsing:** Extracts raw text data from uploaded PDF resumes using Apache PDFBox.
* **AI-Powered Analysis:** Integrates with Google's Gemini API via Spring AI to compare candidate skills against job requirements.
* **Dynamic Question Generation:** Automatically generates 3 customized, highly relevant technical interview questions.
* **Full-Stack Architecture:** Built with a robust Spring Boot backend and a clean, responsive HTML/JS frontend.

## 🛠️ Tech Stack
* **Backend:** Java 17, Spring Boot, RESTful APIs
* **AI Integration:** Spring AI, Google Gemini API (`gemini-3.5-flash`)
* **Document Processing:** Apache PDFBox
* **Frontend:** HTML, CSS, Vanilla JavaScript
* **Build Tool:** Maven

## 🚀 Getting Started

### Prerequisites
* Java 17 or higher installed
* Maven installed
* A valid API key from [Google AI Studio](https://aistudio.google.com/)

### Installation & Setup

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/YOUR_GITHUB_USERNAME/ai-career-coach.git](https://github.com/YOUR_GITHUB_USERNAME/ai-career-coach.git)
   cd ai-career-coach