
# -------- Build stage --------
FROM maven:3.8-openjdk-8 AS build

WORKDIR /app

ENV MAVEN_OPTS="-Xmx256m"

COPY . .

RUN mvn clean package -DskipTests

# -------- Run stage --------
FROM eclipse-temurin:8-jre

# Install Linux fonts and Fontconfig
RUN apt-get update && \
    apt-get install -y --no-install-recommends \
        fontconfig \
        libfontconfig1 \
        fonts-dejavu-core && \
    fc-cache -f -v && \
    rm -rf /var/lib/apt/lists/*

# Verify Fontconfig and fonts
RUN echo "Checking Fontconfig..." && \
    fc-list | head -10 && \
    echo "Checking font configuration..." && \
    ls -l /etc/fonts/fonts.conf && \
    echo "Checking default font..." && \
    fc-match sans-serif

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8085

ENTRYPOINT ["java","-Djava.awt.headless=true","-Xms128m","-Xmx256m","-jar","app.jar"]
