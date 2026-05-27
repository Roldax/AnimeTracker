# TRABAJO ESCRITO DEL PROYECTO: ANIMETRACKER (VERSIÓN ANDROID STUDIO)

*Nota para el alumno: Este documento ha sido estructurado en formato Markdown para que puedas leerlo cómodamente en tu editor o copiar y pegar el contenido directamente en la plantilla de tu centro educativo. Recuerda rellenar los datos entre corchetes `[...]` con tu información personal.*

---

## 1. Portada

*(Copia esta estructura de datos en la portada oficial que te haya facilitado tu centro de estudios)*

```text
===========================================================================
                      PROYECTO FINAL DE CICLO FORMATIVO
             GRADO SUPERIOR EN DESARROLLO DE APLICACIONES MULTIPLATAFORMA
===========================================================================

                              ANIMETRACKER
           Aplicación Móvil Android para el Seguimiento, Gestión
                     y Valoración de Series de Anime


             Autor: [Tu Nombre y Apellidos]
             Tutor del Proyecto: [Nombre de tu Tutor/a]
             Curso Académico: 2025/2026
             Centro Educativo: [Nombre de tu Centro Educativo]
             Fecha de Entrega: Mayo de 2026

===========================================================================
```

---

## 2. Resumen

El presente proyecto, titulado **AnimeTracker**, consiste en el diseño, desarrollo e implementación de una aplicación móvil nativa para el sistema operativo Android. Su objetivo principal es ofrecer a los aficionados de la animación japonesa una herramienta intuitiva y centralizada para gestionar su progreso de visionado y valorar sus series favoritas de manera totalmente personalizada.

A nivel tecnológico, la aplicación se ha construido utilizando el lenguaje de programación **Kotlin** y sigue las pautas modernas de desarrollo recomendadas por Google. La arquitectura interna se basa en el patrón **MVVM (Model-View-ViewModel)** adaptado para flujos de navegación estructurados. Para la persistencia de datos local, se ha implementado **Room Database** (una capa de abstracción sobre SQLite), modelando una base de datos local que almacena las cuentas de usuario y el progreso del catálogo (tabla `User` y `UserAnimeProgress`). Por otro lado, la aplicación gestiona en memoria un completo catálogo estático de 30 series populares (como *Death Note*, *Jujutsu Kaisen*, *Neon Genesis Evangelion*, entre otras), incluyendo todas sus temporadas y episodios detallados mediante un objeto repositorio Kotlin centralizado (`AnimeRepository`).

El alcance de este proyecto abarca desde la autenticación de usuarios (con registro y login persistente en el dispositivo a través de `SharedPreferences`), una pantalla principal con un listado dinámico, pantallas detalladas de series y temporadas con desgloses de capítulos, un diálogo de valoración individual de episodios, una sección de estadísticas personales de usuario y un panel de administración con permisos de lectura, creación, edición y borrado de series y usuarios.

---

## 3. Índice

*(Una vez que traslades este documento a Word o LibreOffice y se generen los números de página definitivos, ajusta los valores de la derecha)*

1. **Portada** ........................................................................................ [Pág. 1]
2. **Resumen** ...................................................................................... [Pág. 2]
3. **Índice** ......................................................................................... [Pág. 3]
4. **Justificación del proyecto** ............................................................ [Pág. 4]
5. **Introducción** ................................................................................ [Pág. 5]
6. **Objetivos** ..................................................................................... [Pág. 6]
7. **Desarrollo** ................................................................................... [Pág. 7]
   * 7.1. Metodología de desarrollo .................................................... [Pág. 7]
   * 7.2. Estructura y navegación de pantallas .................................. [Pág. 7]
   * 7.3. Tecnologías y herramientas utilizadas ................................... [Pág. 8]
   * 7.4. Modelo y almacenamiento de datos ...................................... [Pág. 9]
   * 7.5. Roles de usuario e implementación administrativa .................. [Pág. 10]
8. **Conclusiones** ................................................................................ [Pág. 12]
9. **Bibliografía** .................................................................................. [Pág. 13]
10. **Anexos** ...................................................................................... [Pág. 14]
    * Anexo A: Estructura de directorios del código ............................ [Pág. 14]
    * Anexo B: Instrucciones de compilación y despliegue ................. [Pág. 15]

---

## 4. Justificación del proyecto

La industria del anime ha crecido exponencialmente en los últimos años, dejando de ser un consumo residual para convertirse en un fenómeno de masas global. Actualmente, los usuarios consumen series a través de múltiples plataformas de streaming. Debido a la gran cantidad de títulos, temporadas anuales y episodios disponibles, se vuelve indispensable contar con un organizador personal que ayude al espectador a no perder la cuenta de sus episodios vistos ni de sus calificaciones individuales.

Aunque existen plataformas consolidadas como *MyAnimeList* o *Anilist*, sus aplicaciones móviles oficiales o de terceros suelen presentar inconvenientes:
* Son interfaces cargadas de publicidad invasiva y menús complejos.
* Requieren obligatoriamente conexión a internet permanente para consultar el catálogo o modificar un progreso básico.
* Implican registrarse en servidores externos de terceros, comprometiendo la privacidad de los datos personales.

**AnimeTracker** se justifica como una solución "offline-first" orientada a resolver estos problemas. Al almacenar la base de datos de usuarios y su progreso directamente en el dispositivo móvil utilizando SQLite y Room, garantizamos un uso 100% privado, con una velocidad de respuesta instantánea y sin consumir datos móviles del plan del usuario.

Desde el punto de vista educativo, este proyecto permite poner en práctica y consolidar las principales competencias del ciclo DAM:
* Modelado y persistencia de bases de datos relacionales en dispositivos móviles con Room.
* Implementación de flujos de control asíncronos y seguros mediante corrutinas de Kotlin.
* Diseño de interfaces ricas y dinámicas con *Material Design* mediante listados eficientes de datos (`RecyclerView` anidados).
* Gestión de estados de sesión y persistencia local de preferencias mediante `SharedPreferences`.

---

## 5. Introducción

El desarrollo para plataformas móviles requiere un equilibrio constante entre eficiencia en el consumo de recursos (memoria, batería) y una experiencia visual fluida. En el ecosistema de Android, **Kotlin** se ha consolidado como el lenguaje de programación preferente debido a su sintaxis concisa, su total interoperabilidad con Java y características modernas como la seguridad de nulos (evitando el molesto *NullPointerException* en tiempo de ejecución) y las corrutinas para programación asíncrona no bloqueante.

Para estructurar la lógica de negocio de forma óptima, Google recomienda separar la interfaz de usuario de los datos. En este proyecto se implementa un modelo de arquitectura basado en actividades estructuradas que acceden a un repositorio centralizado y a bases de datos locales. Las actividades se encargan de renderizar la interfaz y reaccionar a las interacciones del usuario, mientras que los datos persistentes residen en **Room Database**.

Room simplifica el acceso a SQLite al actuar como una capa de mapeo de objetos. En lugar de escribir sentencias SQL en crudo difíciles de depurar, Room permite interactuar con tablas a través de interfaces Kotlin (DAOs) que validan la corrección del código en tiempo de compilación.

Para la gestión de sesiones ligeras, Android ofrece **SharedPreferences**, una herramienta idónea para guardar pares clave-valor de forma persistente. Esto evita tener que consultar la base de datos pesada en cada transición de pantalla para saber qué usuario está activo en el sistema o qué rol posee.

Basándonos en estos pilares del ecosistema Android nativo, se ha diseñado AnimeTracker como una aplicación modular, segura y completamente funcional fuera de línea.

---

## 6. Objetivos

Para dirigir el proceso de desarrollo y verificar el éxito del proyecto, se han marcado los siguientes objetivos específicos:

* **Diseñar** e implementar una base de datos local relacional utilizando *Room Database* para la gestión segura de las cuentas de usuario y el progreso del seguimiento de sus series de anime.
* **Desarrollar** una aplicación multi-pantalla intuitiva utilizando vistas XML de *Material Design*, con transiciones limpias y componentes visuales interactivos.
* **Crear** un catálogo centralizado en memoria mediante un repositorio Kotlin (`AnimeRepository`) que contenga datos precisos de 30 series emblemáticas, estructurando de manera ordenada sus temporadas y episodios individuales.
* **Implementar** un sistema de control de sesiones local mediante *SharedPreferences* que recuerde la sesión del usuario y evite la necesidad de loguearse cada vez que se inicia la aplicación.
* **Establecer** un control de accesos basado en roles (Usuario / Administrador), habilitando pantallas y acciones específicas de edición y borrado de series para los administradores, y limitando a los usuarios corrientes al seguimiento y visualización.
* **Programar** un sistema dinámico de cálculo de valoraciones matemáticas que obtenga la nota media de episodios, temporadas y series completas basándose en la suma total de las puntuaciones de los usuarios.

---

## 7. Desarrollo

En esta sección se detallan las decisiones técnicas, la metodología de trabajo y la estructura del código que dan vida a la aplicación.

### 7.1. Metodología de desarrollo
Se ha empleado una metodología ágil e iterativa de desarrollo basada en prototipos incrementales. Las iteraciones principales fueron:
1. **Modelado y Capa de Datos**: Creación de las estructuras de datos (`Models.kt`) para representar el dominio del anime y el diseño del esquema de Room (`User` y `UserAnimeProgress`).
2. **Desarrollo del Repositorio Estático**: Creación del catálogo de series con sus datos estructurados en `AnimeRepository.kt`, mapeando todas las temporadas y episodios.
3. **Flujo de Acceso (Login y Registro)**: Maquetación y programación de las pantallas de autenticación inicial, gestionando la inserción de usuarios en Room y la persistencia de sesión con `SharedPreferences`.
4. **Pantalla Principal y Detalle**: Construcción de la rejilla de navegación, la lista de series y la vista en profundidad de temporadas.
5. **Panel de Gestión y Roles**: Habilitación de las opciones de administrador para añadir, modificar o borrar registros y la pantalla de administración de usuarios.

### 7.2. Estructura y navegación de pantallas
La interfaz de usuario está distribuida en las siguientes pantallas o actividades:

* **`LoginActivity`**: Es el punto de entrada de la aplicación. Comprueba los campos de texto e interactúa con el `UserDao` en una corrutina. Si el usuario existe y su contraseña coincide, guarda sus datos en `SharedPreferences` y lo redirige a la pantalla principal.
* **`RegisterActivity`**: Permite crear nuevas cuentas de usuario de manera local. Comprueba que el correo y el nombre de usuario no existan ya en la base de datos antes de insertar el nuevo registro.
* **`MainActivity`**: Muestra la lista principal de animes. Posee un menú superior que redirige al perfil de usuario y, si se detecta que el usuario es el "admin", habilita botones flotantes específicos para acceder a la gestión de usuarios y creación de series, así como botones de edición y borrado directo sobre las tarjetas de la lista.
* **`AnimeDetailActivity`**: Ofrece una visión en detalle de la serie (sinopsis, estado, nota media general). Contiene un botón para modificar el estado de seguimiento del anime ("Pendiente", "Viendo", "Completado") y un listado de temporadas.
* **`SeasonDetailActivity`**: Detalla los episodios de la temporada seleccionada. Muestra si cada capítulo está visto, permite valorarlo individualmente con un selector de estrellas y recalcula la nota media en tiempo real.
* **`UserProfileActivity`**: Permite al usuario consultar sus datos de registro, muestra estadísticas calculadas de su progreso (cuántos animes tiene en cada estado) y contiene la opción de cerrar sesión.
* **`AdminUsersActivity`**: Panel exclusivo del administrador que lista a todos los usuarios de la base de datos Room y le permite eliminarlos del sistema.
* **`AnimeFormActivity`**: Formulario dinámico que permite al administrador crear un nuevo anime desde cero o editar la información (título, sinopsis, estado) de uno existente en el repositorio.

```mermaid
graph TD
    Login[LoginActivity] -->|Registro| Register[RegisterActivity]
    Login -->|Login Exitoso| Main[MainActivity]
    Main -->|Click en Item| Detail[AnimeDetailActivity]
    Main -->|Click en Menú Perfil| Profile[UserProfileActivity]
    Main -->|Admin: Crear/Editar| Form[AnimeFormActivity]
    Main -->|Admin: Listar Usuarios| AdminU[AdminUsersActivity]
    Detail -->|Click en Temporada| Season[SeasonDetailActivity]
end
```

### 7.3. Tecnologías y herramientas utilizadas
* **Android Studio**: Entorno de desarrollo para compilar y ejecutar con el SDK 34.
* **Kotlin (JVM 11)**: Utilizado para toda la lógica de código de la app.
* **Room Database (v2.6+)**: Gestión de la persistencia SQLite local para usuarios y progresos.
* **Kotlin Symbol Processing (KSP)**: Procesador moderno de anotaciones para la generación de código de Room.
* **Corrutinas de Kotlin**: Ejecutan operaciones en la base de datos local en hilos secundarios mediante `lifecycleScope.launch`, manteniendo la interfaz del usuario fluida.
* **Recursos Gráficos Locales (`R.drawable`)**: Las portadas de los 30 animes populares se integran localmente en los recursos de la aplicación, garantizando que el diseño y las imágenes se carguen de inmediato sin necesidad de conexión.

### 7.4. Modelo y almacenamiento de datos
El almacenamiento del proyecto se divide en dos enfoques:

#### A. Base de Datos Local (Room / SQLite)
La persistencia física (`animetracker_database`) se compone de dos tablas esenciales:
1. **User**: Contiene la información de cada usuario: `id` (autonumérico), `firstName`, `lastName`, `birthYear`, `email`, `username` y `passwordHash`.
2. **UserAnimeProgress**: Tabla intermedia que almacena el progreso de seguimiento del usuario con los campos: `userId` (Clave primaria compuesta), `animeId` (Clave primaria compuesta) y `status` (Texto que toma valores como "Sin empezar", "Pendiente", "Viendo" o "Completado").

```kotlin
@Entity(tableName = "user_anime_progress", primaryKeys = ["userId", "animeId"])
data class UserAnimeProgress(
    val userId: Int,
    val animeId: Int,
    val status: String // "Sin empezar", "Pendiente", "Viendo", "Completado"
)
```

#### B. Modelo de Dominio y Repositorio en Memoria
El catálogo de obras, temporadas y episodios se modela mediante clases de datos (`Models.kt`):
* **Anime**: Atributos como `id`, `name`, `synopsis`, `status`, `coverResId` (ID del recurso drawable local) y `seasons` (Lista de temporadas). Calcula dinámicamente la nota media uniendo los votos de todos sus episodios.
* **Season**: Agrupa un `id`, `name` y una lista de episodios. Calcula de forma dinámica su nota media ponderando las puntuaciones individuales de sus capítulos.
* **Episode**: Contiene un `id`, `number` (número del capítulo), `name` (título), `ratingSum` (suma acumulada de estrellas), `votesCount` (número de votos) y un valor mutable de valoración del usuario activo.

El `AnimeRepository` centraliza esta lista mutable de animes en memoria, permitiendo que las actividades lean, modifiquen y actualicen los títulos del catálogo en tiempo de ejecución.

### 7.5. Roles de usuario e implementación administrativa
Para dar mayor realismo e interés al proyecto, se ha implementado una capa de seguridad y lógica basada en roles:
* Al realizar el login, se comprueba si el nombre de usuario es `"admin"`.
* En la pantalla principal (`MainActivity`), se lee este valor de `SharedPreferences`. Si se confirma el rol de administrador (`isAdmin = true`), el sistema utiliza `View.VISIBLE` en la interfaz para mostrar el botón flotante de creación de series (`fabAddAnime`), el de listado de usuarios (`fabViewUsers`) y los botones de edición/borrado rápido sobre cada fila del listado.
* Si el rol es el de usuario estándar, se aplica `View.GONE` sobre estos controles, limitando el uso a la navegación, lectura de datos y control de progreso personal.

---

## 8. Conclusiones

La construcción de la aplicación **AnimeTracker** ha alcanzado satisfactoriamente los objetivos propuestos, entregando una aplicación móvil funcional, segura y optimizada para el uso offline.

**Logros clave**:
1. Se ha estructurado una base de datos local sólida con Room que gestiona eficientemente las credenciales y el estado de progreso de los usuarios.
2. La arquitectura basada en repositorios y el patrón MVVM ha permitido desacoplar las vistas de los datos, facilitando que pantallas complejas como las de estadísticas de perfil (`UserProfileActivity`) o las valoraciones de episodios (`SeasonDetailActivity`) obtengan e inserten información de forma asíncrona mediante corrutinas de Kotlin sin congelar la pantalla.
3. La gestión mixta de datos (catálogo mutable en memoria y relaciones persistentes en Room) demuestra una solución intermedia muy versátil para prototipos que busquen rapidez en la carga de contenidos extensos sin sobrecargar la base de datos local SQLite.

**Dificultades y soluciones**:
* *Actualización de Datos*: El principal reto fue asegurar que las modificaciones en las valoraciones de episodios o en la edición de series en una pantalla secundaria se reflejaran de inmediato en la pantalla principal al volver atrás. Se solucionó sobrescribiendo la función de ciclo de vida `onResume()` en `MainActivity` para notificar al adaptador del listado (`notifyDataSetChanged()`) y forzar la recarga visual.
* *Navegación*: Pasar IDs y nombres entre tantas pantallas requería un control estricto de los extras en los `Intents`. Se diseñó un esquema organizado de claves estándar para evitar la pérdida de parámetros en las transiciones de pantalla.

**Trabajo futuro**:
* **Migración total a Room**: Trasladar la estructura del catálogo estático de `AnimeRepository.kt` (series, temporadas y episodios) a tablas relacionales de la base de datos local Room.
* **Integración de API**: Conectar la aplicación a una API pública (como *Jikan API*) para permitir la descarga e inserción directa de nuevos animes desde internet al catálogo local en vez de depender de una lista fija en código.

---

## 9. Bibliografía

* **Android Developers**: *Persistencia de datos local utilizando Room*. Disponible en: [https://developer.android.com/training/data-storage/room](https://developer.android.com/training/data-storage/room)
* **Android Developers**: *Guardar datos estructurados en SharedPreferences*. Disponible en: [https://developer.android.com/training/data-storage/shared-preferences](https://developer.android.com/training/data-storage/shared-preferences)
* **Kotlin Foundation**: *Programación asíncrona mediante corrutinas de Kotlin*. Disponible en: [https://kotlinlang.org/docs/coroutines-overview.html](https://kotlinlang.org/docs/coroutines-overview.html)
* **Google Material Design**: *Directrices de diseño e interacción para interfaces móviles*. Disponible en: [https://m3.material.io/](https://m3.material.io/)
* **Jetpack Android**: *Ciclos de vida y persistencia de estados en ViewModels*. Disponible en: [https://developer.android.com/topic/libraries/architecture/viewmodel](https://developer.android.com/topic/libraries/architecture/viewmodel)

---

## 10. Anexos

### Anexo A: Estructura de directorios del código
A continuación, se detalla el árbol completo de clases del código fuente principal dentro del paquete `com.dam.animetracker` para facilitar la revisión del tribunal:

```text
com.dam.animetracker/
│
├── LoginActivity.kt              # Autenticación y acceso de usuarios
├── RegisterActivity.kt           # Creación de cuentas locales en la BD
├── MainActivity.kt               # Catálogo de animes y control de roles (Admin/User)
├── AnimeDetailActivity.kt        # Vista en profundidad de una serie y estado de progreso
├── SeasonDetailActivity.kt       # Desglose de episodios de una temporada y valoraciones
├── UserProfileActivity.kt        # Perfil, estadísticas de visionado y cierre de sesión
├── AdminUsersActivity.kt         # Panel de administración para el borrado de usuarios
├── AnimeFormActivity.kt          # Formulario para añadir o editar animes en el catálogo
│
├── Models.kt                     # Clases de datos del dominio (Anime, Season, Episode)
├── AnimeRepository.kt            # Catálogo mutable de 30 series cargadas en memoria
│
├── EpisodeAdapter.kt             # Adaptador para el RecyclerView de episodios
├── SeasonAdapter.kt              # Adaptador para el RecyclerView de temporadas
├── AnimeHorizontalAdapter.kt     # Adaptador para visualizaciones en carrusel
│
└── data/                         # Capa de almacenamiento persistente (Room Database)
    ├── AppDatabase.kt            # Singleton de la BD y precarga de admin/1234
    ├── User.kt                   # Entidad que representa la tabla de usuarios
    ├── UserAnimeProgress.kt      # Entidad del estado de seguimiento de series
    ├── UserDao.kt                # Métodos de acceso a datos para usuarios
    └── UserAnimeProgressDao.kt   # Métodos de acceso al progreso del catálogo
```

### Anexo B: Instrucciones de compilación y despliegue
Para importar, compilar y ejecutar el proyecto AnimeTracker, siga estos pasos:

1. **Instalar el Entorno**: Asegúrese de tener instalado **Android Studio** (Koala o posterior) con el SDK de Android 14 (API level 34) y soporte para Java 11 configurados.
2. **Importar el Proyecto**:
   * Abra Android Studio.
   * Seleccione **Open** (Abrir) y apunte al directorio `C:\Users\victo\AndroidStudioProjects\Anime Tracker`.
   * Espere a que Gradle descargue las dependencias y sincronice los archivos de configuración (esto puede tardar unos minutos en el primer inicio).
3. **Ejecutar la Aplicación**:
   * Conecte un dispositivo físico Android con la *Depuración USB* activada o inicie un emulador (AVD) con la API 24 o superior desde el Gestor de Dispositivos.
   * Pulse el botón de ejecución verde (**Run 'app'**) en la barra superior.
   * La aplicación se instalará y abrirá automáticamente en la pantalla de Login.
4. **Datos de Acceso por Defecto**:
   * **Usuario Administrador**: `admin` / **Contraseña**: `1234` (Creado por defecto al inicializar la base de datos).
   * **Registrar nuevos usuarios**: Puedes pulsar en "Registrar" para crear cualquier usuario estándar de prueba, loguearte con él y comprobar la restricción de privilegios respecto a la cuenta de administración.
