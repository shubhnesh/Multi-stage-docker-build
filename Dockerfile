# Stage 1 -> Build Stage

# Pull a base image which gives all required tools and dependencies
FROM eclipse-temurin:21-jdk-alpine AS build 

# Create a folder where the app code will be store(On Container)
WORKDIR /app

# Copy the source code from the host machine to Container
COPY src/Main.java .

# Compile the application code
RUN javac Main.java


# Stage 2 -> Runtime Stage

FROM eclipse-temurin:21-jre-alpine

# Create a folder where the app code will be stored
WORKDIR /app

# Run the built image from the Build stage
COPY --from=build /app/*.class .

# Run the application
CMD ["java", "Main"]
