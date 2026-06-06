Run frontend (development):
1. cd to this folder (where package.json is)
2. npm install
3a. For Create React App dev server:
   - On Windows PowerShell:
     $env:REACT_APP_API_URL='http://localhost:8080/api'; npm start
   - On macOS/Linux:
     REACT_APP_API_URL='http://localhost:8080/api' npm start
3b. For Vite dev server:
   - On Windows PowerShell:
     $env:VITE_API_URL='http://localhost:8080/api'; npm run dev
   - On macOS/Linux:
     VITE_API_URL='http://localhost:8080/api' npm run dev

Build for production (example for CRA):
   REACT_APP_API_URL='http://api.example.com' npm run build

Notes:
- If your app reads API URL from a runtime script, follow that README instead.
