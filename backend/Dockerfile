FROM eclipse-temurin:17-jdk-jammy AS build
WORKDIR /app
COPY build.gradle settings.gradle ./
COPY src ./src
RUN apt-get update && apt-get install -y curl unzip &&     curl -s https://get.sdkman.io | bash || true
# Use system gradle if wrapper missing; in CI you can use gradle CLI
RUN apt-get update && apt-get install -y gradle || true
RUN gradle -v || true
RUN gradle bootJar -x test || true

FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
