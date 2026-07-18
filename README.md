# Registro de Empleados App 🚀

Aplicación móvil nativa desarrollada en Android para la gestión eficiente del registro de empleados de una empresa, controlando datos clave del personal y permitiendo la actualización reactiva de la lista.

## 🛠️ Tecnologías Utilizadas

- **Lenguaje:** Kotlin
- **Framework de UI:** Jetpack Compose (Modern Toolkit)
- **Patrón de Diseño:** State Hoisting
- **Estilos:** Material Design 3 con paleta de colores personalizada mediante *Material Design Theme Builder*.

---
## 📁 Estructura del Proyecto

El código se encuentra organizado bajo una arquitectura limpia y modular de la siguiente manera:

```text
com.example.registrodeempleados/
│
├── model/
│   └── Employee.kt         # Clase de datos (Data Class) que representa el objeto Empleado con ID único.
│
├── ui.theme/
│   ├── Color.kt            # Definición de la paleta de colores generada por Material Theme Builder.
│   ├── Theme.kt            # Configuración de los temas dinámicos (Soporte nativo para Tema Claro y Tema Oscuro).
│   └── Type.kt             # Configuración de la tipografía del sistema que incorpora la fuente local Abril Fatface.
│
└── MainActivity.kt         # Actividad principal que unifica la UI y realiza el seguimiento del Ciclo de Vida del sistema.
```

---

## ⚙️ Cómo Ejecutar la Aplicación

### Requisitos Previos
- Android Studio (Versión Jellyfish 2023.3.1 o superior).
- Android SDK instalado con soporte para API 35 (compileSdk / targetSdk).
- Conexión a un dispositivo físico Android o un Emulador con API 24 o superior.

### Pasos para el Despliegue
1. **Clonar el repositorio:**
   Ejecutar el siguiente comando en la terminal para descargar el código fuente:
   git clone https://github.com/tu-usuario/iapdm-oto-2026-gabriela-fretes.git

2. **Abrir el proyecto:**
   Iniciar Android Studio, seleccionar la opción **File > Open** y elegir la carpeta raíz del proyecto clonado.

3. **Sincronizar Gradle:**
   Esperar a que Android Studio descargue las dependencias del sistema y finalice la indexación (Gradle Build Sync).

4. **Ejecutar la aplicación:**
   Hacer clic en el botón verde de **Run (Play)** ubicado en la barra de herramientas superior para compilar e instalar la app en el emulador o dispositivo físico seleccionado.

