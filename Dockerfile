# 1단계: 빌드 (Gradle + JDK 21)
FROM gradle:9-jdk21 AS build
WORKDIR /workspace

COPY build.gradle settings.gradle ./
COPY src ./src
RUN gradle bootJar --no-daemon -x test

# 2단계: 실행 (JRE 21만 포함된 경량 이미지)
FROM eclipse-temurin:21-jre
WORKDIR /app

ENV TZ=Asia/Seoul
COPY --from=build /workspace/build/libs/*-SNAPSHOT.jar app.jar

EXPOSE 8088
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
