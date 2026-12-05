# ⛩️ Otodama (音霊) — Aplicación Android

> **El Wikiloc musical y emocional.**  
> Proyecto de la 1ª Evaluación de **Programación Multimedia y Dispositivos Móviles (PMDM)** — 2º DAM (Fundación San Valero / SEAS, Curso 2026–2027).  
> Conectada con la API REST de Acceso a Datos: [`otodama-api-spring-boot`](https://github.com/SV-jgb-2/otodama-api-spring-boot).

---

## 🌸 Propósito de la Aplicación

En la tradición japonesa, **Otodama (音霊)** representa el espíritu y la energía emocional que habitan en los sonidos, la música y la voz humana.

Mientras que en plataformas como *Wikiloc* los usuarios comparten rutas deportivas GPS, en **Otodama** construimos un **mapa colaborativo de memoria sonora y emocional**: cada rincón del mundo guarda canciones, cápsulas de voz íntimas y notas escritas ancladas a unas coordenadas físicas y a un estado de ánimo.

### Glosario del Universo Otodama
Para mantener el código limpio siguiendo estándares técnicos internacionales, **todas las clases, paquetes y endpoints están en inglés**, mientras que la interfaz de usuario conserva los términos japoneses y sus kanjis sin traducir (`translatable="false"`), acompañados de subtítulos traducidos en Español e Inglés:

| Concepto (Código) | Término en UI | Kanji | Significado |
| :--- | :--- | :---: | :--- |
| **App** | **Otodama** | 音霊 | Espíritu y alma del sonido |
| **Mi Refugio** (`Refuge`) | **Kakurega** | 隠れ家 | Santuario personal donde gestionas tus creaciones |
| **Rincón / Lugar** (`Spot`) | **Ibasho** | 居場所 | Lugar especial al que uno pertenece |
| **Canción** (`Song`) | **Hibiki** | 響き | Eco o resonancia musical (previews de 30s) |
| **Micro-Podcast** (`Podcast`) | **Kotodama** | 言霊 | Cápsula de voz anclada a un lugar |
| **Nota escrita** (`Note`) | **Tanzaku** | 短冊 | Nota o pensamiento colgado en un rincón |
| **Emoción** (`Emotion`) | **Kokoro** | 心 | Estado emocional que da color al mapa |
| **Ruta** (`Route`) | **Michi** | 道 | Senda sonora compuesta por varios rincones |

---

## 🏗️ Arquitectura MVP y Estructura de Paquetes

La aplicación sigue estrictamente el patrón **MVP (Model–View–Presenter)** para desacoplar las pantallas de Android de la lógica de presentación y del acceso a datos:

```text
com.svalerojgb.otodama
├── adapter/     # Adaptadores personalizados de RecyclerView
├── api/         # Cliente Retrofit (OtodamaApi), interfaz de endpoints y LocalDateAdapter
├── contract/    # Contratos MVP (View / Presenter / Model) por pantalla
├── db/          # Persistencia local offline en el dispositivo (Room / SQLite)
├── domain/      # Modelos y DTOs alineados con la API OpenAPI de Otodama
├── model/       # Implementaciones de acceso a datos (API REST y BD local)
├── presenter/   # Lógica de presentación desacoplada de Android UI
└── view/        # Activities y Fragments pasivos
```

---

## 🎨 Diseño Adaptativo (Material 3 · Día y Noche) e Internacionalización

* **Tokens Semánticos de Color (Día y Noche):**  
  Implementado con `res/values/colors.xml` (paleta *Washi* y verde *Tokiwa-iro*) y `res/values-night/colors.xml` (paleta nocturna *Sumi* y salvia) compartiendo los mismos nombres semánticos (`bg_screen`, `bg_card`, `text_title`, `text_subtitle`, `btn_primary_bg`, `accent_warm`, `border_subtle`, `state_error`) bajo un único tema `Theme.Otodama` (`Theme.Material3.DayNight.NoActionBar`).
* **6 Emociones (*Kokoro*) en tonos pastel armónicos:**  
  Calma (`#6FA8DC`), Nostalgia (`#9D85C4`), Euforia (`#F2A65A`), Sanación (`#7BC47F`), Misterio (`#4A5D78`) e Inspiración (`#E07A9A`).
* **Soporte Bilingüe (ES / EN):**  
  Textos externalizados en `res/values/strings.xml` (Español por defecto) y `res/values-en/strings.xml` (Inglés), sin cadenas *hardcodeadas*.

---

## 🛠️ Stack Tecnológico

* **Lenguaje:** Java 11
* **Android SDK:** `minSdk = 30` (Android 11) · `targetSdk = 37`
* **UI:** Material Components 3, `ConstraintLayout`, `RecyclerView`
* **Red / API REST:** Retrofit 3 (`3.0.0`) + Gson Converter + `LocalDateAdapter`
* **Productividad:** Lombok (`compileOnly` + `annotationProcessor`)
* **Backend asociado:** Spring Boot + PostgreSQL / API Mock WireMock (`otodama-api-spring-boot`)

---

## 🚀 Cómo Poner en Marcha el Proyecto

### 1. Requisitos previos
* **Android Studio** (versión reciente compatible con AGP 9.x / Gradle 9.x).
* Un emulador Android (API 30+) o dispositivo físico.
* El servidor de la API de Otodama (Spring Boot o WireMock) escuchando en el puerto **`8080`**.

### 2. Clonar y abrir
```bash
git clone https://github.com/SV-jgb-2/otodama-android.git
cd otodama-android
git switch develop
```
1. Abre la carpeta del proyecto en **Android Studio** (`File → Open`).
2. Espera a que finalice la sincronización de Gradle (**Sync Project with Gradle Files**).
3. Asegúrate de tener levantada la API (o WireMock) en el puerto `8080`.  
   > **Nota sobre el emulador:** `OtodamaApi` apunta por defecto a `http://10.0.2.2:8080/`, que es el alias con el que el emulador Android accede al `localhost` de tu equipo.
4. Pulsa **Run (`Shift + F10`)** para lanzar la app en el emulador.

---

## 🌿 Flujo de Trabajo (Git Flow)

El desarrollo se gestiona mediante **Git Flow**, **Issues** y **Milestones** en GitHub:
* `main`: versiones estables / entregas.
* `develop`: rama de integración continua.
* `feature/<n-issue>-<descripcion>`: ramas de funcionalidad fusionadas mediante Pull Request hacia `develop`.
