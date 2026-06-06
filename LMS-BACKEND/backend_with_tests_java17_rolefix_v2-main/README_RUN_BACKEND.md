Run backend (development):
1. cd to backend root (where pom.xml is)
2. mvn clean package
3. mvn spring-boot:run
   or
   java -jar target/*.jar

By default the app uses H2 in-memory DB with 'dev' profile. To use Postgres set env variables before running:
  SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/lms
  SPRING_DATASOURCE_USERNAME=postgres
  SPRING_DATASOURCE_PASSWORD=postgres
  JWT_SECRET=your_jwt_secret

CORS:
- Ensure the frontend origin (http://localhost:3000 or Vite port) is added in application.yml under cors.allowed-origins
