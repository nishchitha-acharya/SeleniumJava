# 1️⃣ Base image (Java + Maven installed)
FROM maven:3.9.6-eclipse-temurin-17

# 2️⃣ Set working directory inside container
WORKDIR /app

# 3️⃣ Copy all project files into container
COPY . .

# 4️⃣ Run Selenium tests
CMD ["mvn", "clean", "test"]
