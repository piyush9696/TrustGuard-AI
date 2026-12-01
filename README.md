# TrustGuard AI

TrustGuard AI helps identify potential scams and phishing attempts in messages and URLs using rule-based analysis, threat intelligence, and AI.

## Live links

- **Application:** [trust-guard-ai-five.vercel.app](https://trust-guard-ai-five.vercel.app)
- **Backend health:** [TrustGuard API](https://trustguard-ai-u6wa.onrender.com/api/health)
- **GitHub:** [piyush9696/TrustGuard-AI](https://github.com/piyush9696/TrustGuard-AI)


## Features

- Account registration and login
- JWT authentication and BCrypt password hashing
- Scam and phishing analysis for messages and URLs
- Rule-based risk detection and Google Web Risk checks
- AI-powered analysis with risk scores, red flags, explanations, and recommendations
- Redis-backed rate limiting and PostgreSQL persistence

## How to use

1. Open the [TrustGuard AI application](https://trust-guard-ai-five.vercel.app).
2. Create an account or log in.
3. Submit a suspicious message or URL for analysis.
4. Review the risk score, explanation, red flags, and recommendations.

## Technology

- **Frontend:** React, Vite, JavaScript, CSS
- **Backend:** Java 17, Spring Boot, Spring Security, Spring Data JPA
- **Data and rate limiting:** PostgreSQL, Redis
- **Integrations:** Groq API, Google Web Risk
- **Hosting:** Vercel and Render

## API overview

| Method | Endpoint | Purpose |
| --- | --- | --- |
| `GET` | `/api/health` | Check backend availability |
| `POST` | `/api/auth/register` | Register an account |
| `POST` | `/api/auth/login` | Log in and receive a JWT |
| `POST` | `/api/analyze` | Analyze suspicious content; requires a JWT |

Analysis requests accept text or a URL and return a risk assessment with recommendations.

## Deployment

The backend deployment configuration is documented in [`trustguard/DEPLOYMENT.md`](trustguard/DEPLOYMENT.md).

## Disclaimer

TrustGuard AI is an educational and defensive cybersecurity project. Its results are indicators, not a guarantee that content is malicious or safe. Verify suspicious activity through trusted channels.

## Author

[Piyush Shukla](https://github.com/piyush9696)
