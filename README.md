<div align="center">

# 📱 Ecosistema Móvil de Divulgación Científica — UTEQ

**Aplicación nativa Android para la consulta interactiva de revistas indexadas, artículos académicos y contenido multimedia institucional en tiempo real.**

![Kotlin](https://img.shields.io/badge/Kotlin-2.2-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-SDK_35+-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Supabase](https://img.shields.io/badge/Supabase-Backend_Cloud-3ECF8E?style=for-the-badge&logo=supabase&logoColor=white)
![Ktor](https://img.shields.io/badge/Ktor-Client_HTTP-087CFA?style=for-the-badge&logo=ktor&logoColor=white)

</div>

---

## 🏛️ Información Académica

| Campo | Detalle |
| :--- | :--- |
| **Institución** | Universidad Técnica Estatal de Quevedo (UTEQ) |
| **Facultad** | Facultad de Ciencias de la Computación |
| **Carrera** | Telemática |
| **Asignatura** | Sistemas Móviles y Ubicuos |
| **Docente** | Ing. Cristian Gabriel Zambrano Vega |
| **Estudiante** | Elkyn Saúl Mora Guerra |

---

## 🚀 Descripción del Proyecto

Esta solución móvil centraliza la producción científica y académica de la **Universidad Técnica Estatal de Quevedo**, combinando el consumo de servicios editoriales OJS mediante **Volley** con una arquitectura moderna en la nube respaldada por **Supabase (PostgreSQL)** y **Ktor**.

Su interfaz está optimizada bajo lineamientos de **Material Design**, garantizando tiempos de respuesta ágiles, carga progresiva de recursos visuales y lectura directa de documentos científicos desde cualquier dispositivo Android.

---

## 📸 Capturas de la Aplicación

| 📖 Listado de Revistas | 📑 Ediciones de Revista | 🔬 Artículos Científicos |
| :---: | :---: | :---: |
| <img src="docs/revistas.jpg" width="250" alt="Listado de Revistas UTEQ"> | <img src="docs/ediciones.jpg" width="250" alt="Ediciones de Revista"> | <img src="docs/articulos.jpg" width="250" alt="Artículos Científicos"> |
| *Catálogo principal con las revistas institucionales activas.* | *Historial de volúmenes, fechas de publicación e identificadores DOI.* | *Detalle de autores, resumen y acceso directo a formatos PDF y HTML.* |

---

## ✨ Módulos y Funcionalidades

* **📚 Catálogo Editorial UTEQ:** Exploración dinámica de revistas científicas (*Ciencias Sociales y Económicas*, *Ciencia y Tecnología*, *InGenio*), sus volúmenes históricos y artículos indexados.
* **📄 Visor Académico Integrado:** Apertura directa de publicaciones en formato **PDF** y renderizado seguro en **HTML** dentro de la aplicación mediante `WebView` controlado.
* **☁️ Módulos Dinámicos en Supabase:**
  * **📰 Noticias Institucionales:** Actualizaciones académicas sincronizadas desde la base de datos en la nube.
  * **🎬 Canal Multimedia (YouTube):** Listado de conferencias, ponencias y material audiovisual educativo.
  * **🗓️ Revistas Mensuales:** Destacados editoriales del mes con portadas cargadas de forma asíncrona.

---

## 🛠️ Stack Tecnológico y Arquitectura

* **Lenguaje:** Kotlin con programación asíncrona basada en **Coroutines** (`lifecycleScope`).
* **Backend as a Service (BaaS):** **Supabase** (`postgrest-kt`) para consultas estructuradas en tiempo real.
* **Red y Serialización:** **Ktor Client (OkHttp)**, **Volley** y **Kotlinx Serialization** para el mapeo seguro de modelos JSON (`Noticia`, `VideoYoutube`, `RevistaMensual`).
* **Gestión Multimedia:** **Glide** para caché inteligente y renderizado fluido de portadas y miniaturas.
* **UI / UX:** `RecyclerView` con adaptadores reutilizables, tarjetas personalizadas y paletas institucionales.

---

## ⚙️ Instalación y Despliegue Local

1. Clonar el repositorio:
   ```bash
   git clone [https://github.com/RakYn7/AppRevistasCientificas-Supabase.git](https://github.com/RakYn7/AppRevistasCientificas-Supabase.git)
