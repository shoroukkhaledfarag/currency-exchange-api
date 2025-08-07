# Use a JDK image
FROM openjdk:21-jdk-slim

# Set app directory inside container
WORKDIR /app

# Copy the jar file into the container
COPY target/currency-exchange.jar app.jar

# Run the jar file
ENTRYPOINT ["java", "-jar", "app.jar"]
