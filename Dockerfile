
# -------- Build stage --------
FROM maven:3.8-openjdk-8 AS build

WORKDIR /app

ENV MAVEN_OPTS="-Xmx256m"

COPY . .

RUN mvn clean package -DskipTests

# -------- Run stage --------
FROM eclipse-temurin:8-jre

# Install Linux fonts required by Apache POI / Java AWT
RUN apt-get update && \
    apt-get install -y fontconfig libfontconfig1 fonts-dejavu-core && \
    fc-cache -f -v && \
    rm -rf /var/lib/apt/lists/*

# Verify font installation during image build
RUN fc-list | head -10 && \
    fc-match sans-serif

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8085

ENTRYPOINT ["java", "-Djava.awt.headless=true", "-Xms128m", "-Xmx256m", "-jar", "app.jar"]
