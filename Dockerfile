# 1. Используем официальный JDK
FROM eclipse-temurin:17-jdk

# 2. Устанавливаем рабочую директорию
WORKDIR /app

# 3. Копируем pom.xml (для кеширования зависимостей)
COPY build.gradle settings.gradle ./
COPY gradlew ./
COPY gradle ./gradle

# 4. Делаем gradlew исполняемым
RUN chmod +x gradlew

# 4. Скачиваем зависимости (offline)
RUN ./gradlew build -x test --dry-run

# 5. Копируем весь проект
COPY src ./src

# 6. Собираем jar
RUN ./gradlew bootJar -x test

# 7. Команда запуска Spring Boot
CMD ["java", "-jar", "build/libs/new-0.0.1-SNAPSHOT.jar"]
