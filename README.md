# API Customers - Reto Ciclo de Vida de una Aplicación

API sencilla para registrar y consultar clientes, construida con **Java + Spring Boot**. El objetivo del reto es demostrar el ciclo de vida de una aplicación: desarrollo, configuración por ambiente (dev/prod), build y ejecución.

Incluye además un **frontend básico** (servido por el mismo backend) que muestra visualmente en qué ambiente está corriendo la app.

---

## 🛠️ 1. Cómo construir la aplicación (Build)

Desde la carpeta raíz del proyecto:

```bash
.\mvnw clean package
```

Esto genera el ejecutable en `target\app.jar`.

---

## 🏃 2. Cómo ejecutar en modo Desarrollo (DEV)

```bash
java -jar target\app.jar --spring.profiles.active=dev
```

- **Puerto:** 8080
- **Nombre app:** customers-dev
- **Mensaje en log:** `Ejecutando en DEV`

Abre **http://localhost:8080** para ver la app funcionando (API + frontend).

---

## 🚀 3. Cómo ejecutar en modo Producción (PROD, simulado)

```bash
java -jar target\app.jar --spring.profiles.active=prod
```

- **Puerto:** 9090
- **Nombre app:** customers-prod
- **Mensaje en log:** `Ejecutando en PROD`

Abre **http://localhost:9090** para ver la misma app, pero con el sello de ambiente en rojo.

> Ambos modos pueden correr al mismo tiempo (en terminales distintas), ya que usan puertos diferentes.

---

## 📡 Endpoints de la API

| Acción | Método | URL | Body (JSON) |
|---|---|---|---|
| Crear cliente | POST | `http://localhost:[PUERTO]/api/customers` | `{ "name": "Juan Perez", "email": "juan@email.com" }` |
| Listar clientes | GET | `http://localhost:[PUERTO]/api/customers` | *(no requiere body)* |
| Info del ambiente | GET | `http://localhost:[PUERTO]/api/info` | *(no requiere body)* — devuelve ambiente activo y puerto |

Ejemplo con `curl`:

```bash
curl -X POST http://localhost:8080/api/customers -H "Content-Type: application/json" -d "{\"name\":\"Juan Perez\",\"email\":\"juan@email.com\"}"
curl http://localhost:8080/api/customers
```

---

## 🖥️ Frontend

La app incluye una interfaz web simple ubicada en `src/main/resources/static/index.html`, servida automáticamente por Spring Boot en la raíz (`/`). No requiere configuración adicional ni servidor aparte.

- Formulario para crear clientes.
- Tabla que se actualiza con los clientes registrados.
- Sello visual de ambiente: **verde = DEV**, **rojo = PROD**, alimentado por el endpoint `/api/info`.

---

## 🐳 Bonus: Ejecución con Docker (Opcional)

```bash
docker build -t customers-app .

# Modo DEV
docker run -p 8080:8080 customers-app --spring.profiles.active=dev

# Modo PROD
docker run -p 9090:9090 customers-app --spring.profiles.active=prod
```

---

## 🛡️ Seguridad y Buenas Prácticas

Siguiendo las recomendaciones del reto y del comunicado de seguridad:

- **Repositorio personal:** este proyecto vive en una cuenta de GitHub personal, no en repositorios de la organización.
- **`.gitignore`:** configurado para excluir `target/` y los archivos de configuración del IDE (`.idea/`), evitando subir binarios pesados o archivos innecesarios.
- **Sin datos ni credenciales reales:** la aplicación usa una lista en memoria (`ArrayList`), sin conexión a bases de datos ni sistemas externos. Todos los clientes de ejemplo son ficticios.
- **Sin secretos en el código:** no hay contraseñas, API keys ni tokens embebidos en ningún archivo del proyecto.

---

## 📦 Estructura del proyecto

```
customers-app/
├── src/main/java/com/kata/customers/
│   ├── CustomerController.java   # POST y GET /api/customers
│   └── InfoController.java       # GET /api/info
├── src/main/resources/
│   ├── static/index.html         # Frontend
│   ├── application-dev.properties
│   └── application-prod.properties
├── .gitignore
└── README.md
```
