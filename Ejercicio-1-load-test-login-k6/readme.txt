# Load Test - Login API (K6)

## Requirements
- K6 v0.49+

## How to Run
1. Install K6:
   brew install k6  (mac)
   choco install k6 (windows)

2. Run test:
   k6 run scripts/login_test.js

## CSV
El archivo "users.csv" contiene 5 credenciales de login

## Criterios de validacion
- 20 TPS minimo
- 95% response time < 1.5 seconds
- Error rate < 3%