# Menggunakan base image Java 17 (atau sesuaikan jika ingin spesifik menggunakan versi 18)
FROM eclipse-temurin:17-jdk-alpine

# Menentukan direktori kerja di dalam kontainer
WORKDIR /app

# Menyalin file JAR yang sudah di-build ke dalam kontainer
COPY target/user-service-0.0.1-SNAPSHOT.jar app.jar

# Mengekspos port aplikasi
EXPOSE 8081

# Perintah untuk menjalankan aplikasi
ENTRYPOINT ["java", "-jar", "app.jar"]