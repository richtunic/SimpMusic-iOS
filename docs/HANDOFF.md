# HANDOFF

## Última tarea
Sincronización completa con el repositorio oficial de **SimpMusic (`origin/dev` v2.8.0, commit `c2dd8891`)** y submódulo **`core` (`origin/multiplatform`, commit `7f5fa88`)**, integración del soporte oficial de iOS (`iosApp/SimpMusic.xcodeproj`, `iosFramework`, `AVAudioEngine`, Liquid Glass, archivos en Files, importación Spotify/Apple Music), y eliminación total de telemetría, Sentry, métricas de uso, banners promocionales y diálogos de reseña/estrella/contribución de letras.

## Respaldo de la versión anterior
- La versión personalizada anterior (`v2.3.0` con `AVPlayerBridge.swift` y `ChunkedAudioResourceLoader.swift`) quedó respaldada intacta en la rama `backup/custom-ios-v2.3` (tanto en el repo raíz como en `core`).

## Archivos modificados en esta sesión
1. [SimpMusicApp.swift](file:///Users/richtunic/Documents/Proyectos/SimpMusic%20iOS/iosApp/SimpMusic/SimpMusicApp.swift): Eliminado `SentryMetricsBridge` y la llamada a `iosSetMetricsBridge`.
2. [MainViewController.kt](file:///Users/richtunic/Documents/Proyectos/SimpMusic%20iOS/composeApp/src/iosMain/kotlin/com/maxrave/simpmusic/MainViewController.kt): Deshabilitado `Sentry.init`, `sentryBridge?.appOpen()` y `reportPlayerError`.
3. [HomeScreen.kt](file:///Users/richtunic/Documents/Proyectos/SimpMusic%20iOS/composeApp/src/commonMain/kotlin/com/maxrave/simpmusic/ui/screen/home/HomeScreen.kt): Retirados `ReviewDialog`, `FootgunsStarDialog`, `BlogPromoDialog`, `ShareSavedLyricsDialog` y `PromoBanner`.
4. [LyricsPromoLine.kt](file:///Users/richtunic/Documents/Proyectos/SimpMusic%20iOS/composeApp/src/commonMain/kotlin/com/maxrave/simpmusic/ui/component/LyricsPromoLine.kt): Deshabilitada la línea promocional remota bajo las letras.

## Estado actual
- **Estado**: Completada
- **Compilación**:
  - `:iosFramework:linkDebugFrameworkIosSimulatorArm64`: **BUILD SUCCESSFUL** (Kotlin 2.5.0 / Compose Multiplatform 1.13.0).
  - `iosApp/SimpMusic.xcodeproj` (`SimpMusic`, `Debug`, `iphonesimulator`): **BUILD SUCCEEDED**.
- **Simulador (`iPhone 17 Pro`, `10A6CFE5-C5CF-4314-97A3-47D54E546BA7`)**:
  - Instalada y lanzada `com.maxrave.simpmusic` v2.8.0 (`build/ios-sim/Build/Products/Debug-iphonesimulator/SimpMusic.app`).
  - Verificada carga de Home con interfaz Liquid Glass, navegación inferior flotante y catálogo de YouTube Music en `app.log`.
  - Confirmada ausencia de diálogos de métricas, telemetría, reseñas o banners promocionales.

## Comandos útiles
- **Compilar framework Kotlin (simulador)**:
  ```bash
  python3 scripts/build-ios-framework.py :iosFramework:linkDebugFrameworkIosSimulatorArm64
  ```
- **Compilar app Xcode (simulador)**:
  ```bash
  xcodebuild -project iosApp/SimpMusic.xcodeproj -scheme SimpMusic -configuration Debug -sdk iphonesimulator -destination 'id=10A6CFE5-C5CF-4314-97A3-47D54E546BA7' -derivedDataPath build/ios-sim CODE_SIGNING_ALLOWED=NO build
  ```
- **Generar framework Release para dispositivo (`arm64`)**:
  ```bash
  python3 scripts/build-ios-framework.py :iosFramework:linkReleaseFrameworkIosArm64
  ```
