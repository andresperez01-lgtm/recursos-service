# ════════════════════════════════════════════════════════════════════
# ETAPA 1 — Compilar biblioteca C
# ════════════════════════════════════════════════════════════════════
FROM eclipse-temurin:21-jdk AS native-builder

RUN apt-get update && \
    apt-get install -y gcc binutils && \
    rm -rf /var/lib/apt/lists/*

WORKDIR /native

COPY native/Recursos_Personas.h .
COPY native/Recursos_Personas.c .

RUN gcc -shared -fPIC -O2 -o librecursospersonas.so Recursos_Personas.c

RUN echo "=== Tabla de símbolos ===" && \
    nm -D librecursospersonas.so | grep " T "


# ════════════════════════════════════════════════════════════════════
# ETAPA 2 — Compilar Spring Boot
# ════════════════════════════════════════════════════════════════════
FROM maven:3.9-eclipse-temurin-21 AS java-builder

WORKDIR /app

COPY pom.xml .

RUN mvn dependency:go-offline -q

COPY src ./src

RUN mvn clean package -DskipTests -q


# ════════════════════════════════════════════════════════════════════
# ETAPA 3 — Producción
# ════════════════════════════════════════════════════════════════════
FROM eclipse-temurin:21-jre

COPY --from=native-builder /native/librecursospersonas.so /usr/local/lib/librecursospersonas.so

RUN ldconfig

COPY --from=java-builder /app/target/recursos-service-0.0.1-SNAPSHOT.jar /app/app.jar

EXPOSE 8080

ENTRYPOINT ["java", \
            "-Djna.library.path=/usr/local/lib", \
            "-jar", "/app/app.jar"]
