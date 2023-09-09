FROM eclipse-temurin:17.0.8.1_1-jdk-jammy as builder
WORKDIR /app
COPY . .
RUN apt-get update -y && \
    apt-get install dos2unix -y && \
    chmod a+x mvnw && \
    dos2unix mvnw && \
    ./mvnw clean package -DskipTests

FROM eclipse-temurin:17.0.8.1_1-jre-jammy
COPY --from=builder /app/target/vendicto-backend.jar .
CMD java -Dserver.port=80 -jar ./vendicto-backend.jar
