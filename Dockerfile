FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# PENTING: Sesuaikan nama file jar dengan yang ada di folder target/ erp-crm-service Anda
COPY target/erp-crm-service-0.0.1-SNAPSHOT.jar app.jar

# Buka lubang port untuk crm service (sesuai screenshot Anda: 8081)
EXPOSE 8882

ENTRYPOINT ["java", "-jar", "app.jar"]