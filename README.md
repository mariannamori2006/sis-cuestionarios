# Sistema de Gestión y Evaluación de Cuestionarios (NativaTec)

Sistema web integral para la creación, aplicación, monitoreo, auditoría y análisis estadístico de cuestionarios y evaluaciones académicas en línea. Desarrollado con una arquitectura desacoplada utilizando **Spring Boot (Java 17)** en el backend, **React + Vite** en el frontend y **PostgreSQL** como base de datos relacional.

---

## 🚀 Características Principales

### 🔐 Autenticación y Seguridad
* **Inicio de Sesión:** Autenticación con correo y contraseña mediante **JWT (Stateless)** y opción de recordar correo en el navegador.
* **Registro con Verificación OTP:** Validación sintáctica, bloqueo de dominios temporales, soporte prioritario para correos institucionales (`@senati.pe` / `@senati.edu.pe`) y verificación DNS de registros MX; envío asíncrono de código OTP de 6 dígitos (vigencia de 10 minutos) por correo electrónico.
* **Recuperación de Contraseña (*¿Olvidaste tu contraseña?*):** Flujo en dos pasos con envío de código OTP de 6 dígitos al correo y restablecimiento seguro de contraseña encriptada con **BCrypt**.
* **Google Sign-In (OAuth 2.0):** Verificación de `idToken` mediante Google API Client y registro automático de cuentas docentes.

---

### 👨‍🏫 Módulo del Docente (Dashboard de Profesor)
* **Panel Principal:** Métricas filtradas por docente en tiempo real (cuestionarios creados, respuestas totales, alumnos únicos, promedio general sobre 20 puntos y tasa de aprobación ≥ 11/20), lista de actividad reciente y ranking de cuestionarios más respondidos.
* **Gestión de Cuestionarios (CRUD completo):**
  * Creación y edición interactiva en vista grilla o lista con filtros por estado (*Abierto*, *Programado*, *Cerrado*).
  * Soporte para 3 tipos de preguntas: **Opción múltiple**, **Verdadero / Falso** y **Respuesta escrita** (calificación manual).
  * Puntaje ponderado por pregunta, soporte de imágenes (URL) y **explicación pedagógica** para retroalimentación.
  * **Importación masiva desde Excel / CSV** (`.xlsx`, `.xls`, `.csv`) y descarga de plantilla modelo.
  * **Parámetros avanzados por examen:** tiempo límite (minutos), orden aleatorio de preguntas, **Modo Seguro** (detección de cambio de pestaña y límite de advertencias), ventana de disponibilidad (`fechaInicio` – `fechaFin`), límite de intentos, criterio de nota (`MEJOR_NOTA` / `ULTIMO_INTENTO`), retroalimentación inmediata y grupos/secciones permitidos.
  * **Compartir evaluación:** Código numérico único de 6 dígitos, enlace directo (`?pin=`), código **QR** y selector para pruebas en red local (Wi-Fi / móvil).
* **Banco Centralizado de Preguntas:** Repositorio reutilizable por docente organizado por materia, tema y dificultad (`FACIL`, `MEDIA`, `DIFICIL`), con control de duplicados e integración bidireccional al crear exámenes.
* **Auditoría de Resultados y Exportación:**
  * Revisión detallada intento por intento (respuestas marcadas, texto escrito, puntaje e incidentes de Modo Seguro).
  * Calificación manual (`0–20`) para exámenes con preguntas escritas o ajuste de nota.
  * Filtros por grupo/sección, estado y búsqueda; **exportación oficial de calificaciones a Excel (`.xlsx`)**.
* **Módulo de Estadísticas Académicas:**
  * Distribución de calificaciones por rangos (`18–20`, `15–17`, `11–14`, `0–10`).
  * Gráficos interactivos con **Chart.js** de rendimiento por materia y diagnóstico de dificultad por pregunta.
* **Centro de Notificaciones:** Alertas en tiempo real (polling cada 30 s) sobre entregas completadas, revisiones pendientes e infracciones de Modo Seguro.
* **Configuración:** Parámetros predeterminados para nuevos exámenes, edición de reglas por cuestionario y actualización de perfil docente.

---

### 🎓 Módulo del Estudiante (Participante)
* **Acceso en 2 Pasos:** Ingreso mediante código numérico de 6 dígitos (o enlace directo con `?pin=`), validación de disponibilidad por fechas e intentos, y registro de nombre y grupo/sección.
* **Resolución de Evaluaciones:**
  * **Autoguardado inteligente (`localStorage`):** Respaldo inmediato al marcar opciones, *debounce* para respuestas escritas, detección de estado *online/offline* y recuperación de borrador y tiempo ante recargas.
  * **Temporizador regresivo:** Auto-envío automático al agotarse el tiempo.
  * **Modo Seguro Anti-Copia:** Detección de salida de pestaña/ventana con contador de advertencias y auto-envío por infracción al superar el límite.
  * **Resultados y Retroalimentación:** Calificación ponderada inmediata sobre 20 (o *Pendiente de revisión* si incluye preguntas escritas) con desglose filtrable de aciertos, errores y explicaciones pedagógicas.

---

### 🛡️ Módulo de Administración
* Gestión integral de usuarios (`ADMIN`, `PROFESOR`, `ALUMNO`): creación, edición, asignación de roles, activación/desactivación y eliminación.
* Supervisión, auditoría y gestión global de todos los cuestionarios y estadísticas del sistema.
* Panel de diagnóstico de infraestructura (PostgreSQL, Spring Boot, seguridad JWT/BCrypt).

---

## 🛠️ Stack Tecnológico

### Backend
* **Lenguaje:** Java 17
* **Framework:** Spring Boot `4.1.1` (WebMVC, Data JPA, Security, Mail, `@EnableAsync`)
* **Seguridad:** Spring Security + JWT (`jjwt 0.12.5`) + BCrypt + Google API Client (`2.4.0`)
* **Persistencia:** Spring Data JPA / Hibernate + HikariCP
* **Base de Datos:** PostgreSQL 15+
* **Documentación API:** SpringDoc OpenAPI / Swagger UI (`2.6.0`)
* **Compilación:** Maven Wrapper (`./mvnw`)

### Frontend
* **Biblioteca:** React `19`
* **Empaquetador:** Vite `6`
* **Enrutamiento:** React Router DOM `7`
* **Visualización e Iconografía:** Chart.js `4` y Lucide React
* **Cliente HTTP y Excel:** Axios (con interceptor JWT) y SheetJS (`xlsx`)

---

## 🗄️ Modelo Relacional de la Base de Datos

* `usuarios` — Cuentas (`ADMIN`, `PROFESOR`, `ALUMNO`), estado activo y código OTP temporal con expiración.
* `cuestionarios` — Evaluaciones, código de acceso único, reglas de tiempo, orden aleatorio, Modo Seguro, fechas, intentos y grupos permitidos.
* `preguntas` — Enunciado, tipo (`OPCION_MULTIPLE`, `VERDADERO_FALSO`, `RESPUESTA_CORTA`), puntaje, imagen URL y explicación pedagógica.
* `opciones_respuesta` — Alternativas de cada pregunta y marca `es_correcta`.
* `intentos_cuestionario` — Entregas de alumnos/invitados, grupo, fecha de inicio/fin, calificación, advertencias e infracción de Modo Seguro.
* `detalles_intento` — Respuesta seleccionada o texto abierto, puntos asignados y puntos obtenidos por pregunta.
* `banco_preguntas` y `banco_opciones_respuesta` — Repositorio centralizado reutilizable por materia, tema y dificultad.
* `notificaciones` — Alertas persistidas por docente (`ENTREGA`, `REVISION_PENDIENTE`, `MODO_SEGURO`, `FECHA_LIMITE`, `SISTEMA`).

---

## 🔌 Principales Endpoints de la API REST

### 1. Autenticación (`/api/auth`) — *Públicos*
* `POST /api/auth/login` — Iniciar sesión y obtener token JWT.
* `POST /api/auth/register` — Registro con validación de correo y envío de código OTP.
* `POST /api/auth/verificar-codigo` — Verificar código OTP de 6 dígitos y activar cuenta.
* `POST /api/auth/reenviar-codigo` — Reenviar código OTP de verificación.
* `POST /api/auth/recuperar-password` — Solicitar código OTP de recuperación de contraseña.
* `POST /api/auth/restablecer-password` — Validar código OTP y actualizar contraseña.
* `POST /api/auth/google` — Autenticación / registro con Google Identity (OAuth 2.0).

### 2. Cuestionarios (`/api/cuestionarios`)
* `GET /api/cuestionarios/resolver/{param}` — Cargar cuestionario por código de acceso o UUID *(Público)*.
* `GET /api/cuestionarios/codigo/{codigoAcceso}` — Validar código de acceso *(Público)*.
* `GET /api/cuestionarios` — Listar cuestionarios (filtrados por profesor o globales para admin) *(Autenticado)*.
* `GET /api/cuestionarios/{id}` — Obtener cuestionario por ID *(Autenticado)*.
* `POST /api/cuestionarios` — Crear cuestionario *(PROFESOR / ADMIN)*.
* `PUT /api/cuestionarios/{id}` — Actualizar cuestionario *(PROFESOR / ADMIN)*.
* `DELETE /api/cuestionarios/{id}` — Eliminar cuestionario en cascada *(PROFESOR / ADMIN)*.

### 3. Intentos y Evaluaciones (`/api/intentos`)
* `GET /api/intentos/disponibilidad/{cuestionarioId}` — Verificar fechas y límite de intentos *(Público)*.
* `POST /api/intentos/responder` — Enviar respuestas de un alumno y calificar *(Público)*.
* `GET /api/intentos/estadisticas` — Métricas del dashboard *(PROFESOR / ADMIN)*.
* `GET /api/intentos/estadisticas-detalladas` — Reporte detallado por rangos, materias y preguntas *(PROFESOR / ADMIN)*.
* `GET /api/intentos/recientes` — Últimos intentos registrados *(PROFESOR / ADMIN)*.
* `GET /api/intentos/auditoria/{cuestionarioId}` — Auditoría completa de entregas *(PROFESOR / ADMIN)*.
* `GET /api/intentos/rendimiento-preguntas/{cuestionarioId}` — Tasa de aciertos por pregunta *(PROFESOR / ADMIN)*.
* `PUT /api/intentos/{intentoId}/calificar` — Asignar o actualizar nota manualmente *(PROFESOR / ADMIN)*.

### 4. Banco de Preguntas (`/api/banco-preguntas`) — *PROFESOR / ADMIN*
* `GET /api/banco-preguntas` — Listar con filtros (`materia`, `dificultad`, `buscar`).
* `GET /api/banco-preguntas/materias` — Listar materias disponibles.
* `POST /api/banco-preguntas`, `PUT /api/banco-preguntas/{id}`, `DELETE /api/banco-preguntas/{id}`.

### 5. Notificaciones (`/api/notificaciones`) — *Autenticado*
* `GET /api/notificaciones`, `GET /api/notificaciones/no-leidas/count`.
* `PUT /api/notificaciones/{id}/leer`, `PUT /api/notificaciones/marcar-todas-leidas`, `DELETE /api/notificaciones/{id}`.

### 6. Usuarios (`/api/usuarios`)
* `GET /api/usuarios`, `POST /api/usuarios`, `DELETE /api/usuarios/{id}` — *(ADMIN)*.
* `GET /api/usuarios/{id}`, `PUT /api/usuarios/{id}` — *(PROFESOR / ADMIN)*.

---

## ⚙️ Instalación y Ejecución Local

### Prerrequisitos
* **Java JDK 17** o superior.
* **Node.js** v18+ y **npm**.
* **PostgreSQL** instalado y en ejecución en el puerto `5432`.

### 1. Configuración de la Base de Datos y Entorno
Crear la base de datos en PostgreSQL:
```sql
CREATE DATABASE sis_cuestionarios;
```

Verificar la configuración en `backend/src/main/resources/application.properties` (PostgreSQL, Google OAuth, SMTP y variables opcionales `JWT_SECRET` / `JWT_EXPIRATION_MS`):
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/sis_cuestionarios
spring.datasource.username=postgres
spring.datasource.password=tu_contraseña
```

### 2. Ejecución del Backend (Spring Boot)
```bash
cd backend

# En Windows (CMD):
mvnw spring-boot:run

# En Windows (PowerShell):
.\mvnw spring-boot:run

# En Linux / Mac / Git Bash:
./mvnw spring-boot:run
```
*El backend se iniciará en `http://localhost:8080`.*

### 3. Ejecución del Frontend (React + Vite)
```bash
cd frontend
npm install
npm run dev
```
*El frontend se iniciará en `http://localhost:5173`.*

---

## 👥 Roles de Usuario
* **PROFESOR:** Crea, edita, configura, comparte, audita, califica y analiza estadísticas de sus cuestionarios y banco de preguntas.
* **ALUMNO:** Ingresa con código de acceso, completa evaluaciones con autoguardado/Modo Seguro y consulta su puntuación y retroalimentación.
* **ADMIN:** Administración y control global de cuentas, usuarios, cuestionarios y métricas del sistema.

---

## 🧪 Pruebas de Carga y Concurrencia

El sistema incluye una suite automatizada para simular múltiples envíos simultáneos de cuestionarios evaluando el pool `HikariCP` y la consistencia en **PostgreSQL**:

```bash
# Ejecutar prueba estándar (50 envíos simultáneos)
npm run test:load

# Ejecutar con concurrencia personalizada (ej. 100 envíos)
npm run test:load:100

# O mediante PowerShell en Windows:
powershell -ExecutionPolicy Bypass -File scripts/ejecutar_pruebas_carga.ps1 -Concurrencia 50 -CodigoCuestionario 148177
```
