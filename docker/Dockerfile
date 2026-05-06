 # Dockerfile
 FROM eclipse-temurin:21-jdk-jammy AS build
 WORKDIR /app
 # copiar pom e baixar dependências (cache)
 COPY pom.xml .
 COPY mvnw .
 COPY .mvn .mvn
 RUN ./mvnw -q -ntp dependency:go-offline

 # copiar código e empacotar
 COPY src src
 RUN ./mvnw -q -ntp -DskipTests package

 # runtime image
 FROM eclipse-temurin:21-jre-jammy
 ARG JAR_FILE=target/*.jar
 WORKDIR /app
 COPY --from=build /app/target/*.jar app.jar
 EXPOSE 8080
 ENTRYPOINT ["java","-jar","/app/app.jar"]
