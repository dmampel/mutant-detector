# Mutant Detector - Proyecto Magneto

Sistema de detección de mutantes basado en secuencias de ADN para reclutar mutantes y luchar contra los X-Mens.

## 📋 Descripción

Este proyecto implementa una API REST que permite detectar si un humano es mutante basándose en su secuencia de ADN. Un humano es considerado mutante si se encuentran más de una secuencia de cuatro letras iguales de forma oblicua, horizontal o vertical.

## 🚀 Tecnologías Utilizadas

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- H2 Database (en memoria)
- Maven
- JUnit 5
- JaCoCo (Code Coverage)

## 📁 Estructura del Proyecto

```
src/
├── main/
│   ├── java/com/magneto/mutant/
│   │   ├── controller/       # Controladores REST
│   │   ├── service/          # Lógica de negocio
│   │   ├── repository/       # Repositorios JPA
│   │   ├── model/           # Entidades
│   │   ├── dto/             # DTOs
│   │   ├── detector/        # Algoritmo de detección
│   │   └── MutantDetectorApplication.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/magneto/mutant/
        ├── detector/        # Tests del algoritmo
        └── controller/      # Tests de integración
```

## 🔧 Instalación y Ejecución

### Prerrequisitos
- Java 17 o superior
- Maven 3.6 o superior

### Clonar el repositorio
```bash
git clone https://github.com/tu-usuario/mutant-detector.git
cd mutant-detector
```

### Compilar el proyecto
```bash
mvn clean install
```

### Ejecutar la aplicación
```bash
mvn spring-boot:run
```

La aplicación estará disponible en `http://localhost:8080`

## 📡 Endpoints de la API

### 1. Detectar Mutante
**POST** `/mutant`

Detecta si una secuencia de ADN pertenece a un mutante.

**Request Body:**
```json
{
  "dna": ["ATGCGA", "CAGTGC", "TTATGT", "AGAAGG", "CCCCTA", "TCACTG"]
}
```

**Responses:**
- `200 OK`: Es mutante
- `403 Forbidden`: No es mutante
- `400 Bad Request`: Datos inválidos

**Ejemplo con cURL:**
```bash
curl -X POST http://localhost:8080/mutant \
  -H "Content-Type: application/json" \
  -d '{"dna":["ATGCGA","CAGTGC","TTATGT","AGAAGG","CCCCTA","TCACTG"]}'
```

### 2. Obtener Estadísticas
**GET** `/stats`

Retorna las estadísticas de las verificaciones de ADN.

**Response:**
```json
{
  "count_mutant_dna": 40,
  "count_human_dna": 100,
  "ratio": 0.4
}
```

**Ejemplo con cURL:**
```bash
curl http://localhost:8080/stats
```

## 🧪 Ejecutar Tests

### Ejecutar todos los tests
```bash
mvn test
```

### Generar reporte de cobertura
```bash
mvn clean test jacoco:report
```

El reporte estará disponible en `target/site/jacoco/index.html`

## 💾 Base de Datos H2

La aplicación utiliza H2 como base de datos en memoria. Puedes acceder a la consola H2:

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Usuario: `sa`
- Contraseña: (dejar en blanco)

## 📊 Algoritmo de Detección

El algoritmo verifica secuencias de 4 letras iguales en:
- **Horizontal**: Revisión de filas
- **Vertical**: Revisión de columnas
- **Diagonal**: Revisión de diagonales principales y secundarias

**Optimizaciones implementadas:**
- Terminación anticipada cuando se encuentran más de 1 secuencia
- Evita revisitar posiciones ya verificadas
- Complejidad temporal: O(N²)

## 🚀 Despliegue en Render

### Pasos para desplegar:

1. Crear cuenta en [Render](https://render.com)
2. Conectar tu repositorio de GitHub
3. Crear nuevo Web Service
4. Configurar:
   - **Build Command**: `mvn clean install`
   - **Start Command**: `java -jar target/mutant-detector-1.0.0.jar`
   - **Environment**: Java 17

## 📝 Ejemplos de Uso

### Ejemplo 1: ADN Mutante
```json
{
  "dna": [
    "ATGCGA",
    "CAGTGC",
    "TTATGT",
    "AGAAGG",
    "CCCCTA",
    "TCACTG"
  ]
}
```
✅ Resultado: **Mutante** (200 OK)

### Ejemplo 2: ADN No Mutante
```json
{
  "dna": [
    "ATGCGA",
    "CAGTGC",
    "TTATTT",
    "AGACGG",
    "GCGTCA",
    "TCACTG"
  ]
}
```
❌ Resultado: **No Mutante** (403 Forbidden)

## 🏗️ Arquitectura

El proyecto sigue una arquitectura en capas:

1. **Controller Layer**: Maneja las peticiones HTTP
2. **Service Layer**: Contiene la lógica de negocio
3. **Repository Layer**: Acceso a datos
4. **Detector**: Algoritmo de detección de mutantes

## 📈 Code Coverage

El proyecto mantiene un code coverage superior al 80%, cubriendo:
- Casos de mutantes y no mutantes
- Validaciones de entrada
- Casos de error
- Secuencias horizontales, verticales y diagonales


