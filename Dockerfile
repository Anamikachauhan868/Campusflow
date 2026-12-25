FROM node:22 AS ui
WORKDIR /ui
COPY frontend/package*.json ./
RUN npm install
COPY frontend/ .
RUN npm run build

FROM maven:3.9-eclipse-temurin-17 AS app
WORKDIR /app
COPY backend/pom.xml .
COPY backend/src ./src
COPY --from=ui /ui/dist ./src/main/resources/static
RUN mvn -q package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=app /app/target/campusflow-1.0.jar app.jar
CMD ["java", "-jar", "app.jar"]
