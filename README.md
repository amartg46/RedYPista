# RedYPista

Aplicación de escritorio para gestionar las reservas de pistas y el alquiler de material deportivo de un club.


> **Estado:** en desarrollo. Está hecha la mayor parte del modelo; faltan la base de datos, los controladores y las pantallas.

## Funcionalidades previstas

**Cliente**
- Registrarse, iniciar sesión y editar su perfil
- Consultar las pistas por deporte y superficie
- Reservar una pista y alquilar material
- Ver su historial y cancelar reservas (con al menos 24 horas de antelación)

**Administrador**
- Gestionar pistas: alta, baja y bloqueo por mantenimiento
- Gestionar usuarios: alta, baja y búsqueda
- Gestionar el material y recibir avisos de stock bajo
- Consultar la ocupación diaria de las pistas

Deportes: pádel, tenis, fútbol, fútbol sala y baloncesto.
Horario: de 9:00 a 22:30, en franjas de 90 minutos.

## Tecnologías

- Java 17
- Swing para la interfaz
- MySQL con JDBC
- Maven

## Estructura del código

El proyecto sigue el patrón Modelo-Vista-Controlador (MVC).

| Paquete | Contenido |
|---|---|
| `model` | Clases del dominio: usuarios, pistas, reservas, material... |
| `model.observer` | Interfaz del patrón Observer |
| `view` | Pantallas de la aplicación |
| `controller` | Une las pantallas con el modelo y los datos |
| `service` | Validación, correo y otros servicios |
| `dao` | Acceso a la base de datos |

## Patrones de diseño

- **Observer:** `Material` avisa cuando queda poco stock y `Pista` cuando se cancela una reserva por baja o bloqueo.

- **Singleton:** `ServicioAuditoria` crea una unica instancia y getInstancia() le da el acceso global a ella.
## Cómo abrir el proyecto

Hace falta tener instalado un JDK 17 o superior.

1. Clonar el repositorio:

   ```
   git clone https://github.com/amartg46/RedYPista.git
   ```

2. En Eclipse: *File → Import → Maven → Existing Maven Projects* y elegir la carpeta del proyecto.

Para compilarlo desde la terminal, con Maven instalado:

```
mvn compile
```

Para ejecutar las pruebas:

```
mvn test
```

Todavía no se puede ejecutar: falta la clase `Main`.

## Documentación

En la carpeta [`docs`](docs) están la especificación de requisitos, los casos de uso y los diagramas de diseño.
