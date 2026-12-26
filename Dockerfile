
# -------- Build stage --------
FROM maven:3.8-openjdk-8 AS build

WORKDIR /app

# Limit Maven memory
ENV MAVEN_OPTS="-Xmx256m"

COPY . .

RUN mvn clean package -DskipTests

# -------- Run stage --------
FROM eclipse-temurin:8-jre

# Install Linux fonts and Fontconfig
RUN apt-get update && \
    apt-get install -y fontconfig fonts-dejavu-core && \
    rm -rf /var/lib/apt/lists/*

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

# Headless mode and memory limits
ENTRYPOINT ["java","-Djava.awt.headless=true","-Xms128m","-Xmx256m","-jar","app.jar"]
