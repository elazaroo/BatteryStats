# Battery Stats / Estadísticas Batería / Bateria Estatistikak

[![Android](https://img.shields.io/badge/Android-11%2B-green.svg)](https://android.com)
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9.0-purple.svg)](https://kotlinlang.org)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-1.5-blue.svg)](https://developer.android.com/jetpack/compose)

[English](#english) | [Español](#español)

---

<a name="english"></a>
## 🇬🇧 English

### 📱 About

**Battery Stats** is a free Android application that provides comprehensive real-time monitoring of your device's battery status with detailed metrics and device information. Built with **Jetpack Compose** and **Material Design 3**, it offers a modern, intuitive interface with all essential battery data in a single scrollable view.

### ✨ Key Features

#### 📊 Real-time Measurements
- **Battery Level** - Animated visual indicator with percentage
- **Voltage** - Live voltage measurement (V)
- **Temperature** - Battery temperature monitoring (°C)
- **Current** - Charge/discharge current with +/- indicator (mA)
- **Power** - Real-time power consumption/delivery (W)
- **Charge/Discharge Speed** - Dynamic speed indicator (%/h)
- **Energy Capacity** - Total energy capacity (Wh)

#### 🔋 Battery Information
- **Status** - Charging, Discharging, Full, etc.
- **Health** - Battery condition (Good, Overheated, etc.)
- **Technology** - Battery type (Li-poly, Li-ion, etc.)
- **Connection** - AC, USB, Wireless, or Unplugged
- **Current Capacity** - Available capacity (mAh)
- **Maximum Capacity** - Design capacity (mAh)
- **Battery Health** - Percentage of original capacity
- **Time Estimate** - Smart estimation for charging/discharging

#### 📱 Device Information
- Manufacturer and model
- Android version
- SDK/API level

#### 📄 PDF Report Generation
- **Professional PDF Reports** - Generate comprehensive battery reports in PDF format
- **Complete Data** - Includes all measurements, battery info, and device details
- **Styled Output** - Maintains consistent formatting and design
- **Auto-save** - Saves to Documents/BatteryStats folder
- **Timestamped** - Each report includes generation date and time
- **Developer Signature** - Includes "Made by Eneko Lazaro Alba" and LinkedIn link
- **No Permissions** - Works without any special permissions

### 🌍 Multi-language Support
### 🌍 Multi-language Support

The app automatically adapts to your device's language:
- 🇬🇧 **English** - "Battery Stats"
- 🇪🇸 **Spanish** - "Estadísticas Batería"
- 🇪🇺 **Basque** - "Bateria Estatistikak"

All UI elements and measurements are fully translated.

### 🎨 Design Highlights

- **Material Design 3** with dynamic color scheme
- **Single-screen** design - no complex navigation needed
- **Smooth animations** for all value transitions and gauges
- **Intelligent indicators**:
  - Shows **+** for charging current (green)
  - Shows **-** for discharging current (orange)
  - Dynamic labels (Charge Speed ↔ Discharge Speed)
- **Color-coded gauges**:
  - 🔴 Red: Critical/low values
  - 🟠 Orange: Medium values
  - 🟢 Green: Optimal values

### 📋 Requirements

- **Android 11 (API 30)** or higher
- No special permissions required for monitoring
- No ads, no in-app purchases

### 🛠️ Technologies & Architecture

- **Kotlin** - Modern programming language
- **Jetpack Compose** - Declarative UI framework
- **Material 3** - Latest design system
- **ViewModel** - MVVM architecture
- **StateFlow** - Reactive state management
- **Coroutines** - Asynchronous operations
- **BroadcastReceiver** - Battery status monitoring

### 📂 Project Structure

```
app/src/main/
├── java/com/elazaroo/batterystats/
│   ├── MainActivity.kt
│   ├── data/
│   │   ├── BatteryInfo.kt
│   │   └── DeviceInfo.kt
│   ├── viewmodel/
│   │   └── BatteryViewModel.kt
│   └── ui/
│       ├── components/
│       │   ├── BatteryLevelIndicator.kt
│       │   ├── GaugeChart.kt
│       │   └── InfoCard.kt
│       ├── screens/
│       │   └── BatteryStatsScreen.kt
│       └── theme/
│           ├── Color.kt
│           ├── Theme.kt
│           └── Type.kt
└── res/
    ├── values/strings.xml           # English
    ├── values-es/strings.xml        # Spanish
    └── values-eu/strings.xml        # Basque
```

### 🚀 How to Build

1. Clone the repository
2. Open the project in **Android Studio Hedgehog** (2023.1.1) or later
3. Wait for Gradle sync to complete
4. Click **Run** ▶️ or press `Shift + F10`
5. Select your device or emulator (Android 11+)

### 💡 Smart Features

- **Context-aware UI**: Shows relevant data based on battery state
  - Charging: Shows charge speed and time until full
  - Discharging: Shows discharge speed and remaining time
  - Full: Hides time estimation
- **Precise calculations**: Uses actual battery capacity for accurate estimates

### 👨‍💻 Developer

**Eneko Lazaro Alba**

[![LinkedIn](https://img.shields.io/badge/LinkedIn-Connect-blue)](https://linkedin.com/in/enekolazaroalba)

### 📝 License

This is a free demonstration project showcasing Android development best practices.

---

<a name="español"></a>
## 🇪🇸 Español

### 📱 Acerca de

**Estadísticas Batería** es una aplicación Android gratuita que proporciona monitorización completa en tiempo real del estado de la batería de tu dispositivo con métricas detalladas e información del dispositivo. Construida con **Jetpack Compose** y **Material Design 3**, ofrece una interfaz moderna e intuitiva con todos los datos esenciales de batería en una única vista con scroll.

### ✨ Características Principales

#### 📊 Mediciones en Tiempo Real
- **Nivel de Batería** - Indicador visual animado con porcentaje
- **Voltaje** - Medición de voltaje en directo (V)
- **Temperatura** - Monitorización de temperatura de batería (°C)
- **Corriente** - Corriente de carga/descarga con indicador +/- (mA)
- **Potencia** - Consumo/entrega de potencia en tiempo real (W)
- **Velocidad de Carga/Descarga** - Indicador de velocidad dinámico (%/h)
- **Capacidad Energética** - Capacidad energética total (Wh)

#### 🔋 Información de la Batería
- **Estado** - Cargando, Descargando, Completa, etc.
- **Salud** - Condición de la batería (Buena, Sobrecalentada, etc.)
- **Tecnología** - Tipo de batería (Li-poly, Li-ion, etc.)
- **Conexión** - AC, USB, Inalámbrico o Desconectado
- **Capacidad Actual** - Capacidad disponible (mAh)
- **Capacidad Máxima** - Capacidad de diseño (mAh)
- **Salud de Batería** - Porcentaje de capacidad original
- **Tiempo Estimado** - Estimación inteligente de carga/descarga

#### 📱 Información del Dispositivo
- Fabricante y modelo
- Versión de Android
- Nivel de SDK/API

#### 📄 Generación de Informes PDF
- **Informes PDF Profesionales** - Genera informes completos de batería en formato PDF
- **Datos Completos** - Incluye todas las mediciones, información de batería y detalles del dispositivo
- **Salida con Estilo** - Mantiene formato y diseño consistente
- **Auto-guardado** - Guarda en la carpeta Documents/BatteryStats
- **Marcas de tiempo** - Cada informe incluye fecha y hora de generación
- **Firma del Desarrollador** - Incluye "Hecho por Eneko Lazaro Alba" y enlace a LinkedIn
- **Sin Permisos** - Funciona sin permisos especiales

### 🌍 Soporte Multi-idioma
### 🌍 Soporte Multi-idioma

La aplicación se adapta automáticamente al idioma de tu dispositivo:
- 🇬🇧 **Inglés** - "Battery Stats"
- 🇪🇸 **Español** - "Estadísticas Batería"
- 🇪🇺 **Euskera** - "Bateria Estatistikak"

Todos los elementos de UI y mediciones están completamente traducidos.

### 🎨 Diseño Destacado

- **Material Design 3** con esquema de colores dinámico
- **Diseño de pantalla única** - sin navegación compleja necesaria
- **Animaciones suaves** para todas las transiciones de valores y medidores
- **Indicadores inteligentes**:
  - Muestra **+** para corriente de carga (verde)
  - Muestra **-** para corriente de descarga (naranja)
  - Etiquetas dinámicas (Velocidad de Carga ↔ Velocidad de Descarga)
- **Medidores con código de colores**:
  - 🔴 Rojo: Valores críticos/bajos
  - 🟠 Naranja: Valores medios
  - 🟢 Verde: Valores óptimos

### 📋 Requisitos

- **Android 11 (API 30)** o superior
- No requiere permisos especiales para monitorización
- Sin anuncios, sin compras integradas

### 🛠️ Tecnologías y Arquitectura

- **Kotlin** - Lenguaje de programación moderno
- **Jetpack Compose** - Framework de UI declarativo
- **Material 3** - Sistema de diseño más reciente
- **ViewModel** - Arquitectura MVVM
- **StateFlow** - Gestión de estado reactiva
- **Coroutines** - Operaciones asíncronas
- **BroadcastReceiver** - Monitorización de estado de batería
- **Canvas API** - Generación de bitmap personalizado para exportar

### 💡 Características Inteligentes

- **UI consciente del contexto**: Muestra datos relevantes según el estado de la batería
  - Cargando: Muestra velocidad de carga y tiempo hasta completar
  - Descargando: Muestra velocidad de descarga y tiempo restante
  - Completa: Oculta estimación de tiempo
- **Cálculos precisos**: Usa la capacidad real de la batería para estimaciones precisas

### 👨‍💻 Desarrollador

**Eneko Lazaro Alba**

[![LinkedIn](https://img.shields.io/badge/LinkedIn-Conectar-blue)](https://linkedin.com/in/enekolazaroalba)

### 📝 Licencia

Este es un proyecto de demostración gratuito que muestra las mejores prácticas de desarrollo Android.

---

**Made with ❤️ using Jetpack Compose**

  - 🟢 Verde: Valores óptimos

### 📋 Requisitos

- Android 11 (API 30) o superior
- No requiere permisos especiales

### 🛠️ Tecnologías

- **Kotlin** - Lenguaje de programación
- **Jetpack Compose** - UI declarativa moderna
- **Material 3** - Componentes de diseño
- **ViewModel** - Gestión de estado
- **StateFlow** - Flujo de datos reactivo
- **BroadcastReceiver** - Monitorización de batería

### 📂 Estructura del Proyecto

```
app/src/main/
├── java/com/elazaroo/batterystats/
│   ├── MainActivity.kt
│   ├── data/
│   │   ├── BatteryInfo.kt
│   │   └── DeviceInfo.kt
│   ├── viewmodel/
│   │   └── BatteryViewModel.kt
│   └── ui/
│       ├── components/
│       │   ├── BatteryLevelIndicator.kt
│       │   ├── GaugeChart.kt
│       │   └── InfoCard.kt
│       ├── screens/
│       │   └── BatteryStatsScreen.kt
│       └── theme/
│           ├── Color.kt
│           ├── Theme.kt
│           └── Type.kt
└── res/
    ├── values/strings.xml           # Inglés
    ├── values-es/strings.xml        # Español
    └── values-eu/strings.xml        # Euskera
```

### 🚀 Cómo Compilar

1. Abre el proyecto en **Android Studio Hedgehog** o superior
2. Espera a que se complete la sincronización de Gradle
3. Haz clic en **Run** ▶️ o presiona `Shift + F10`
4. Selecciona tu dispositivo o emulador

### 💡 Cómo Cambiar el Idioma

La aplicación detecta automáticamente el idioma del sistema. Para cambiar:

1. Ve a **Ajustes** del dispositivo
2. Selecciona **Idiomas** o **Idioma y región**
3. Cambia el idioma del sistema
4. La aplicación se actualizará automáticamente

### 📝 Licencia

Este es un proyecto de demostración de versión gratuita construido con las mejores prácticas de Android.

---

## 📸 Screenshots / Capturas de Pantalla

The app features:
- Large battery indicator with percentage
- Four circular gauges for Voltage, Temperature, Current, and Power
- Information cards for battery health, technology, connection, and capacity
- Device information section
- All in a single scrollable screen

La app incluye:
- Indicador de batería grande con porcentaje
- Cuatro medidores circulares para Voltaje, Temperatura, Corriente y Potencia
- Tarjetas de información para salud, tecnología, conexión y capacidad de batería
- Sección de información del dispositivo
- Todo en una única pantalla con scroll

---

## 👨‍💻 Developer / Desarrollador

Built with ❤️ using Android Jetpack Compose and Material Design 3

Construido con ❤️ usando Android Jetpack Compose y Material Design 3

**Version / Versión:** 1.0  
**Min SDK:** 30 (Android 11)  
**Target SDK:** 35

---

**Battery Stats** - Complete battery monitoring for Android devices  
**Estadísticas Batería** - Monitorización completa de batería para dispositivos Android

