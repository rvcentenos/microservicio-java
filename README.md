# Microservicio de Ejemplo en Java (Spring Boot)

Este es un microservicio básico en Java utilizando **Spring Boot 3** y **Maven**.

## Endpoints Disponibles

### `GET /hello`
Retorna un mensaje de saludo personalizado recibiendo el parámetro `name`.

#### Ejemplos:
- **Con parámetro:**  
  `GET http://localhost:8080/hello?name=Juan`  
  **Respuesta:**
  ```json
  {
    "mensaje": "¡Hola, Juan!"
  }
  ```

- **Sin parámetro (valor por defecto):**  
  `GET http://localhost:8080/hello`  
  **Respuesta:**
  ```json
  {
    "mensaje": "¡Hola, Visitante!"
  }
  ```

## Requisitos de Sistema
1. **JDK 17 o superior** instalado.
2. **Apache Maven** (o Maven Wrapper).
3. **Docker Desktop** (opcional, para empaquetar en contenedores).

## Cómo ejecutar localmente con Maven

1. Abrir una terminal en esta carpeta (`c:/devops/microservicio`).
2. Compilar y ejecutar:
   ```bash
   mvn spring-boot:run
   ```
3. Probar en el navegador o usando `curl`:
   ```bash
   curl "http://localhost:8080/hello?name=TuNombre"
   ```

## Cómo ejecutar con Docker

1. **Construir la imagen de Docker:**
   ```bash
   docker build -t microservicio-java .
   ```

2. **Ejecutar el contenedor:**
   ```bash
   docker run -p 8080:8080 microservicio-java
   ```

3. **Probar el contenedor:**
   ```bash
   curl "http://localhost:8080/hello?name=TuNombre"
   ```
