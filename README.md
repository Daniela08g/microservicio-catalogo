\# Microservicio de Gestión de Productos



Proyecto académico: implementación de un microservicio de catálogo de productos con arquitectura desacoplada.



\## Autores

\- Guamán Vite Nelly Daniela

\- García Yánez José Alejandro



\*\*Carrera:\*\* Tecnología Superior en Desarrollo de Software

\*\*Institución:\*\* Instituto Superior Tecnológico Sucre

\*\*Asignatura:\*\* Tendencias de Software



\## Arquitectura

React (Vite, puerto 5173) → API REST JSON → Jakarta EE en WildFly (puerto 8080) → JPA → MySQL (puerto 3306)



\## Tecnologías

\- Java JDK 17

\- Jakarta EE 10 (JAX-RS, JPA, CDI)

\- WildFly 41.0.1 Final

\- Apache Maven 3.10.2

\- MySQL 8.0.30 (Laragon)

\- React + Vite (Node.js 24)



\## Estructura del repositorio

\- `backend/` – Microservicio en Jakarta EE (proyecto Maven / NetBeans)

\- `frontend/` – Interfaz en React

\- `database/` – Script SQL de la base de datos

\- `docs/` – Documento y presentación



\## Cómo ejecutar

1\. Ejecutar `database/database.sql` en MySQL.

2\. Crear en WildFly el DataSource `java:/MySQLDS` apuntando a `db\_catalogo\_ms`.

3\. Compilar el backend con `mvn clean package` y desplegar el archivo WAR en WildFly.

4\. En la carpeta `frontend`:

&#x20;  npm install

&#x20;  npm run dev

5\. Abrir http://localhost:5173



\## Endpoints

| Método | URL | Descripción |

|---|---|---|

| GET | /catalogo-microservicio-1.0-SNAPSHOT/resources/productos | Listar productos |

| POST | /catalogo-microservicio-1.0-SNAPSHOT/resources/productos | Registrar producto |

| PUT | /catalogo-microservicio-1.0-SNAPSHOT/resources/productos/{id} | Actualizar producto |

| DELETE | /catalogo-microservicio-1.0-SNAPSHOT/resources/productos/{id} | Eliminar producto |

