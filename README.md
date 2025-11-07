# 🤖 Chatbot Constitucional Peruano

Chatbot inteligente especializado en la Constitución Política del Perú que permite consultar artículos constitucionales mediante lenguaje natural. Desarrollado con una arquitectura de microservicios utilizando Spring Boot y RASA.

## Tabla de Contenidos
- [Arquitectura](#arquitectura)
- [Tecnologías](#tecnologías)
- [Requisitos Previos](#requisitos-previos)
- [Instalación y Ejecución](#instalación-y-ejecución)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [API Endpoints](#api-endpoints)
- [Variables de Entorno](#variables-de-entorno)
- [Testing](#testing)
- [Documentación Swagger](#Documentación-Swagger)
- [Troubleshooting](#troubleshooting)

##  Arquitectura
```
┌─────────────────┐    ┌───────────────────┐    ┌─────────────────────┐
│   Chat Service  │    │     RASA NLP      │    │  Knowledge Service  │
│   (Spring Boot) │◄──►│    (Python)       │◄──►│   (Spring Boot)     │
│   Puerto: 8081  │    │   Puerto: 5005    │    │   Puerto: 8082      │
└─────────────────┘    └───────────────────┘    └─────────────────────┘
         │                       │                         │
         │                       │                         │
         └───────────────────────┼─────────────────────────┘
                                 │
                          ┌─────────────┐
                          │   MongoDB   │
                          │  (Database) │
                          └─────────────┘
```

### 🚀 Servicios

| Servicio              | Puerto | Descripción                                                   | Base de Datos   |
|-----------------------|--------|---------------------------------------------------------------|-----------------|
| **Chat Service**      | 8081   | Gestión de datos constitucionales                             | constitucion_db |
| **Knowledge Service** | 8082   |  Gateway principal para comunicación con el chatbot                                                      | -               |
| **RASA NLP Service**  | 5005   | Procesamiento de lenguaje natural y gestión de conversaciones | -               
|

##  Tecnologías

- **Java 17** - Lenguaje de programación
- **Spring Boot** - Framework principal
- **Maven** - Gestión de dependencias
- **PostgreSQL** - Base de datos relacional

##  Requisitos Previos

Asegúrate de tener instalado:

- Java 17 o superior ([Descargar](https://adoptium.net/))
- Maven 3.6+ ([Descargar](https://maven.apache.org/download.cgi))
- Docker Desktop ([Descargar](https://www.docker.com/products/docker-desktop))
- Docker Compose (incluido en Docker Desktop)

Verifica las instalaciones:
```bash
java -version
mvn -version
docker --version
docker-compose --version
```



##  Estructura del Proyecto
```
constitucion-chatbot/
├── chat-service/
│   ├── src/
│   ├── pom.xml
├── knowledge-service/
│   ├── src/
│   ├── pom.xml
├── rasa-bot/
│   ├── actions/
│   ├── data/
│   └── models/
└── README.md
```

## API Endpoints

### Knowledge Service (Puerto 8082)
Base URL: `http://localhost:8082`

#### Articulos
- `GET /api/articles/{numArticulo}` - Obtener Articulo por numero


### Chat Service (Puerto 8081)
- `POST /api/chat` - Listar contenido del articulo

### Ejemplo de uso
```bash
# Listar productos de un Cliente
curl -X POST http://localhost:8081/api/chat
  -H "Content-Type: application/json" \
  -d '{
          "message": "dame el artículo 2",
          "sender": "user_123"
docker-compose up
```

##  Autor
Carlos Sinai Unda Miguel
