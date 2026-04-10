# 🛒 Tienda API - ACME

API REST desarrollada en **Spring Boot (Java 21)** que actúa como middleware para el ciclo de abastecimiento de la compañía **ACME**, permitiendo la transformación de mensajes entre **JSON (REST)** y **XML (SOAP)**.

---

## 🚀 Características

* Exposición de API REST para recepción de pedidos
* Transformación de mensajes:

  * JSON ➜ XML (SOAP Request)
  * XML ➜ JSON (SOAP Response)
* Integración con servicio externo (Mock SOAP endpoint)
* Documentación automática con **OpenAPI (Swagger)**
* Arquitectura desacoplada (Controller, Service, Mapper, Client)
* Soporte para ejecución en contenedores Docker

---

## 🧱 Arquitectura

```text
Cliente REST (JSON)
        │
        ▼
Controller
        │
        ▼
Service
        │
 ┌──────┴────────┐
 ▼               ▼
Mapper       SOAP Client
(JSON→XML)     (HTTP)
                 │
                 ▼
        Servicio Externo (SOAP)
                 │
                 ▼
             Mapper
            (XML→JSON)
                 │
                 ▼
           Response REST
```

---

## 📦 Tecnologías

* Java 21
* Spring Boot
* Spring Web / WebFlux (`WebClient`)
* Maven
* Swagger / OpenAPI
* Docker
* JUnit 5 + Mockito

---

## ⚙️ Requisitos

* Java 21
* Maven 3.9+
* Docker (opcional)

---

## 🛠️ Instalación y ejecución

### 🔹 Compilación

```bash
mvn clean package
```

### 🔹 Ejecución

```bash
mvn spring-boot:run
```

o

```bash
java -jar target/*.jar
```

---

## 🌐 Configuración

* **Puerto por defecto:** `3500`
* Archivo de configuración:

  ```
  src/main/resources/application.properties
  ```

---

## 📡 Endpoint principal

### POST `/api/pedidos`

#### 📥 Request (JSON)

```json
{
  "enviarPedido": {
    "numPedido": "75630275",
    "cantidadPedido": "1",
    "codigoEAN": "00110000765191002104587",
    "nombreProducto": "Armario INVAL",
    "numDocumento": "1113987400",
    "direccion": "CR 72B 45 12 APT 301"
  }
}
```

#### 📤 Response (JSON)

```json
{
  "enviarPedidoRespuesta": {
    "codigoEnvio": "80375472",
    "estado": "Entregado exitosamente al cliente"
  }
}
```

---

## 🔄 Transformaciones

### JSON ➜ XML (SOAP)

| REST (JSON)    | SOAP (XML) |
| -------------- | ---------- |
| numPedido      | pedido     |
| cantidadPedido | Cantidad   |
| codigoEAN      | EAN        |
| nombreProducto | Producto   |
| numDocumento   | Cedula     |
| direccion      | Direccion  |

---

### XML ➜ JSON

| SOAP (XML) | REST (JSON) |
| ---------- | ----------- |
| Codigo     | codigoEnvio |
| Mensaje    | estado      |

---

## 🔗 Servicio externo (mock)

```
https://run.mocky.io/v3/19217075-6d4e-4818-98bc-416d1feb7b84
```

---

## 📚 Documentación API

* Swagger UI:

  ```
  http://localhost:3500/swagger-ui.html
  ```

* OpenAPI JSON:

  ```
  http://localhost:3500/v3/api-docs
  ```

---

## 🐳 Docker

### 🔹 Construir imagen

```bash
docker build -t tienda-api:latest .
```

### 🔹 Ejecutar contenedor

```bash
docker run -d --name tienda-api -p 3500:3500 tienda-api:latest
```

---

## 🧪 Pruebas

Ejecutar pruebas unitarias:

```bash
mvn test
```

### 🔹 Herramientas

* JUnit 5
* Mockito

---

## ⚠️ Manejo de errores

El servicio utiliza un wrapper estándar `EntityResponse<T>`:

| Código | Descripción         |
| ------ | ------------------- |
| 200    | Respuesta exitosa   |
| 400    | Error de validación |
| 500    | Error interno       |


## 📁 Estructura del proyecto

```text
src/main/java/com/acme/tienda
├── controllers
├── services
├── clients
├── mappers
├── dtos
├── Utils
└── configurations
```

## 👨‍💻 Autor

Proyecto desarrollado como solución técnica para integración REST ↔ SOAP en el contexto del proceso de abastecimiento ACME.

---
