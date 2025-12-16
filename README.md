# 📱 Aplicación Cálculo de Edad

Aplicación Android desarrollada en Kotlin que permite calcular la edad de una persona basándose en su fecha de nacimiento, mostrando información detallada como años, meses, días vividos, día de la semana de nacimiento y próximo cumpleaños.

## 📋 Características

### ✨ Funcionalidades Principales

- **Selección de Fecha Intuitiva**: DatePicker visual para seleccionar la fecha de nacimiento sin errores de formato
- **Cálculo Preciso de Edad**: Calcula años, meses y días exactos considerando años bisiestos
- **Información Adicional**:
  - Día de la semana en que naciste (Lunes, Martes, etc.)
  - Total de días vividos desde el nacimiento
  - Próximo cumpleaños con días restantes y fecha exacta
- **Compartir Resultados**: Botón para compartir tu edad por cualquier app (WhatsApp, Telegram, Email, etc.)
- **Diseño Material Design**: Interfaz moderna con Cards, colores personalizados y animaciones

### 🎨 Características Técnicas

- **ViewBinding**: Vinculación segura de vistas sin findViewById()
- **Intents**: Comunicación entre actividades pasando datos
- **DatePickerDialog**: Selector de fecha nativo de Android
- **Java Time API**: Cálculos precisos de fechas (LocalDate, Period, ChronoUnit)
- **Material Design Components**: Cards, Buttons, TextInputLayout
- **Internacionalización**: Todos los textos en strings.xml para fácil traducción

## 🏗️ Estructura del Proyecto

```
ClculodeEdad/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/clculodeedad/
│   │   │   │   ├── MainActivity.kt          # Pantalla principal
│   │   │   │   └── SecondActivity.kt        # Pantalla de resultados
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   ├── activity_main.xml    # Layout pantalla principal
│   │   │   │   │   └── activity_second.xml  # Layout pantalla resultados
│   │   │   │   ├── values/
│   │   │   │   │   ├── strings.xml          # Textos de la app
│   │   │   │   │   ├── colors.xml           # Paleta de colores
│   │   │   │   │   └── themes.xml           # Temas de la app
│   │   │   │   └── ...
│   │   │   └── AndroidManifest.xml          # Configuración de la app
│   │   └── ...
│   └── build.gradle.kts                     # Configuración del módulo
└── build.gradle.kts                         # Configuración del proyecto
```

## 📱 Pantallas de la Aplicación

### 1. MainActivity - Pantalla Principal

**Componentes:**
- `TextView`: Título de la aplicación
- `MaterialCardView`: Card contenedor con diseño elevado
- `TextInputLayout` + `TextInputEditText`: Campo de entrada de fecha con icono de calendario
- `MaterialButton`: Botón "Calcular Edad" con icono

**Funcionalidades:**
- Al tocar el campo de fecha, se abre un DatePickerDialog
- Validación de fecha (no permite fechas futuras ni mayores a 120 años)
- Formato de fecha: dd/MM/yyyy
- Al presionar "Calcular Edad", abre SecondActivity pasando la fecha

### 2. SecondActivity - Pantalla de Resultados

**Componentes:**
- `TextView`: Título "Resultado del Cálculo"
- **Card de Fecha de Nacimiento**: Muestra la fecha ingresada
- **Card Principal de Edad**: Fondo azul con la edad en años, meses y días
- **Card de Información Adicional**:
  - Día de la semana de nacimiento
  - Días totales vividos
  - Próximo cumpleaños
- **Botones**:
  - `btnShare`: Compartir resultado
  - `btnBack`: Volver a MainActivity

**Funcionalidades:**
- Recibe la fecha mediante Intent
- Calcula automáticamente toda la información
- Permite compartir el resultado
- Botón para volver a la pantalla principal

## 🔧 Requisitos Técnicos

### Versiones
- **compileSdk**: 36
- **minSdk**: 33
- **targetSdk**: 36
- **Kotlin**: Compatible con versión del plugin
- **Java**: 11

### Dependencias Principales
```kotlin
dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
}
```

### Permisos
No se requieren permisos especiales para ejecutar la aplicación.

## 🚀 Instalación y Ejecución

### Requisitos Previos
1. Android Studio Arctic Fox o superior
2. SDK de Android instalado (API 33 o superior)
3. Dispositivo Android o Emulador con API 33+

### Pasos para Ejecutar

1. **Clonar o descargar el proyecto**
   ```bash
   cd c:\proyectosFluttersCurso\ClculodeEdad
   ```

2. **Abrir en Android Studio**
   - File → Open → Seleccionar la carpeta del proyecto

3. **Sincronizar Gradle**
   - Esperar a que Gradle sincronice las dependencias
   - Si hay errores, hacer clic en "Sync Now"

4. **Ejecutar la aplicación**
   - Seleccionar un dispositivo o emulador
   - Presionar el botón "Run" (▶️) o `Shift + F10`

## 💡 Uso de la Aplicación

### Paso 1: Seleccionar Fecha de Nacimiento
1. Abrir la aplicación
2. Tocar el campo de fecha
3. Se abrirá un calendario
4. Seleccionar tu fecha de nacimiento
5. La fecha se mostrará en formato dd/MM/yyyy

### Paso 2: Calcular Edad
1. Presionar el botón "Calcular Edad"
2. La app abrirá la pantalla de resultados automáticamente

### Paso 3: Ver Resultados
Verás la siguiente información:
- **Tu edad exacta** en años, meses y días
- **Día de la semana** en que naciste
- **Total de días** que has vivido
- **Próximo cumpleaños** con días restantes

### Paso 4: Compartir (Opcional)
1. Presionar el botón "Compartir"
2. Seleccionar la app con la que quieres compartir
3. El mensaje incluirá tu edad, fecha de nacimiento y días vividos

## 🎨 Paleta de Colores

```xml
<color name="primary_blue">#2196F3</color>        <!-- Azul principal -->
<color name="primary_dark">#1976D2</color>        <!-- Azul oscuro -->
<color name="accent_purple">#9C27B0</color>       <!-- Púrpura acentuado -->
<color name="text_primary">#212121</color>        <!-- Texto principal -->
<color name="text_secondary">#757575</color>      <!-- Texto secundario -->
<color name="background_light">#F5F5F5</color>    <!-- Fondo claro -->
<color name="card_background">#FFFFFF</color>     <!-- Fondo de cards -->
```

## 📚 Conceptos de Android Utilizados

### 1. ViewBinding
Permite acceder a las vistas de forma segura sin usar `findViewById()`:
```kotlin
private lateinit var binding: ActivityMainBinding
binding = ActivityMainBinding.inflate(layoutInflater)
setContentView(binding.root)
```

### 2. Intents
Comunicación entre actividades:
```kotlin
val intent = Intent(this, SecondActivity::class.java)
intent.putExtra("BIRTH_DATE", birthDateString)
startActivity(intent)
```

### 3. DatePickerDialog
Selector de fecha nativo:
```kotlin
DatePickerDialog(context, listener, year, month, day)
```

### 4. Java Time API
Cálculos precisos de fechas:
```kotlin
val birthDate = LocalDate.parse(dateString, formatter)
val period = Period.between(birthDate, currentDate)
val daysLived = ChronoUnit.DAYS.between(birthDate, currentDate)
```

### 5. Material Design Components
- `MaterialCardView`: Cards con elevación
- `MaterialButton`: Botones con iconos
- `TextInputLayout`: Campos de texto mejorados

## 🔍 Lógica de Cálculo

### Cálculo de Edad
```kotlin
val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
val birthDate = LocalDate.parse(birthDateString, formatter)
val currentDate = LocalDate.now()
val period = Period.between(birthDate, currentDate)

// Años, meses y días
val years = period.years
val months = period.months
val days = period.days
```

### Día de la Semana de Nacimiento
```kotlin
val dayOfWeek = birthDate.dayOfWeek
// Se convierte a texto en español
```

### Días Totales Vividos
```kotlin
val daysLived = ChronoUnit.DAYS.between(birthDate, currentDate)
```

### Próximo Cumpleaños
```kotlin
var nextBirthday = birthDate.withYear(currentDate.year)
if (nextBirthday.isBefore(currentDate) || nextBirthday.isEqual(currentDate)) {
    nextBirthday = nextBirthday.plusYears(1)
}
val daysUntilBirthday = ChronoUnit.DAYS.between(currentDate, nextBirthday)
```

## 🛡️ Validaciones Implementadas

1. **Campo vacío**: Muestra Toast si no se ingresa fecha
2. **Formato de fecha**: Valida formato dd/MM/yyyy
3. **Fecha futura**: No permite fechas posteriores al día actual
4. **Rango de edad**: Límite de 120 años hacia atrás
5. **Fecha mínima en DatePicker**: Configurada en el calendario

## 🌟 Mejoras Futuras Sugeridas

- [ ] Animaciones entre transiciones de actividades
- [ ] Guardar historial de búsquedas con SharedPreferences o Room Database
- [ ] Modo oscuro (Dark Theme)
- [ ] Widgets para mostrar edad en pantalla de inicio
- [ ] Notificaciones de cumpleaños
- [ ] Comparar edades de múltiples personas
- [ ] Soporte para múltiples idiomas (inglés, portugués, etc.)
- [ ] Estadísticas (signo zodiacal, generación, etc.)

## 📝 Notas Importantes

- La aplicación requiere API 33 como mínimo (Android 13)
- Los cálculos consideran automáticamente años bisiestos
- El formato de fecha es estricto: dd/MM/yyyy
- ViewBinding debe estar habilitado en build.gradle.kts

## 👨‍💻 Desarrollo

### Habilitar ViewBinding
En `app/build.gradle.kts`:
```kotlin
android {
    ...
    buildFeatures {
        viewBinding = true
    }
}
```

### Registrar Activities
En `AndroidManifest.xml`:
```xml
<activity android:name=".MainActivity" android:exported="true">
    <intent-filter>
        <action android:name="android.intent.action.MAIN" />
        <category android:name="android.intent.category.LAUNCHER" />
    </intent-filter>
</activity>
<activity android:name=".SecondActivity" android:exported="false" />
```

## 🐛 Troubleshooting

### Error: "Cannot resolve symbol 'databinding'"
**Solución**: Rebuild del proyecto
```
Build → Clean Project
Build → Rebuild Project
```

### Error: "Unresolved reference: R"
**Solución**: Sincronizar Gradle
```
File → Sync Project with Gradle Files
```

### Error en emulador
**Solución**: Verificar que el emulador tenga API 33 o superior

## 📄 Licencia

Este proyecto fue desarrollado con fines educativos para el curso de Flutter y Android.

## 👤 Autor

Desarrollado como práctica de Android Development

---

**¡Disfruta calculando tu edad! 🎂**
