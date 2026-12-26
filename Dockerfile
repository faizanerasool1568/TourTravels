```dockerfile
# -------- Build stage --------
FROM maven:3.8-openjdk-8 AS build

WORKDIR /app

ENV MAVEN_OPTS="-Xmx256m"

COPY . .

RUN mvn clean package -DskipTests


# -------- Run stage --------
FROM eclipse-temurin:8-jre-jammy

# Install fonts and required libraries
RUN apt-get update && \
    apt-get install -y --no-install-recommends \
        fontconfig \
        fontconfig-config \
        libfontconfig1 \
        libfreetype6 \
        fonts-dejavu-core \
        fonts-liberation && \
    mkdir -p /var/cache/fontconfig && \
    fc-cache -f -v && \
    fc-list | head -20 && \
    fc-match sans-serif && \
    fc-match Arial && \
    test -s /etc/fonts/fonts.conf && \
    rm -rf /var/lib/apt/lists/*

# Font configuration
ENV FONTCONFIG_FILE=/etc/fonts/fonts.conf
ENV FONTCONFIG_PATH=/etc/fonts

# Java headless configuration
ENV JAVA_TOOL_OPTIONS="-Djava.awt.headless=true"

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8085

ENTRYPOINT ["java", "-Xms128m", "-Xmx256m", "-jar", "app.jar"]
```