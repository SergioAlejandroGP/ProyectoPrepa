# GymApp

Aplicación Android para organizar el entrenamiento en el gimnasio: rutinas personalizadas, catálogo de ejercicios, guías de alimentación y suplementación, todo guardado localmente en el dispositivo.

Proyecto académico desarrollado en equipo (2024).

## Funcionalidades

- **Registro e inicio de sesión** de usuarios, con validación de usuarios existentes.
- **Rutinas personalizadas:** crear, consultar y eliminar rutinas con ejercicios, series/repeticiones y tiempo de descanso.
- **Catálogo de ejercicios** con imágenes y búsqueda por nombre en tiempo real.
- **Alimentación:** listado de dietas con detalle (por ejemplo, dieta mediterránea).
- **Suplementación:** información de suplementos comunes.
- **Panel de administrador** para consultar los usuarios registrados.
- **Personalización:** el usuario elige el fondo de la app y su preferencia se guarda.

## Tecnologías

| Área | Herramientas |
|---|---|
| Lenguaje | Java |
| Plataforma | Android (minSdk 28, targetSdk 34) |
| Base de datos | SQLite (`SQLiteOpenHelper`) |
| Interfaz | XML layouts, Material Components, ConstraintLayout, RecyclerView |
| Animaciones | Lottie |
| Preferencias | SharedPreferences |
| Build | Gradle (Kotlin DSL) |

## Estructura

```
app/src/main/java/com/example/gymapp/
├── db/          # Acceso a datos: DbHelper, DbUsuarios, DbRutinas
├── funciones/   # Modelos, adaptadores de RecyclerView y utilidades
└── *.java       # Activities (una por pantalla, 14 en total)
```

- **Base de datos:** dos tablas, `t_users` y `t_rutinas`, gestionadas con clases DAO (`DbUsuarios`, `DbRutinas`).
- **Navegación:** centralizada en `CambioPantallas` para no repetir código de intents.
- **Listas:** adaptadores propios para ejercicios, rutinas, dietas y suplementos.

## Cómo ejecutarla

1. Clona el repositorio:
   ```bash
   git clone https://github.com/SergioGAP546/ProyectoPrepa.git
   ```
2. Ábrelo en **Android Studio** y espera a que Gradle sincronice.
3. Ejecuta la app en un emulador o dispositivo con Android 9 (API 28) o superior.

O desde la terminal:

```bash
./gradlew assembleDebug
```

## Mejoras pendientes

Al ser un proyecto académico, quedaron puntos que mejoraría en una versión para producción:

- Guardar las contraseñas con hash (por ejemplo, PBKDF2 o bcrypt) en lugar de texto plano.
- Reemplazar la cuenta de administrador fija por roles almacenados en la base de datos.
- Quitar los mensajes de depuración que muestran datos sensibles en el log.
- Actualizar el proyecto de Java 8 a Java 17.
- Agregar pruebas unitarias para la capa de datos.

## Equipo

- **Sergio Alejandro García Pineda** — Desarrollo principal: programación, base de datos e interfaz (≈90 % de los commits)

Colaboradores: Jhonatan Alvarado Pureco (diseño), Julian Luquin y Ulices Hernandez Rodriguez.
