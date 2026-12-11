# CHANGELOG_AI

## 2026-11-12

### Corrección de streaming de audio cortado a los 59 segundos
- **Tarea**: Resolver el corte total de audio en el segundo 59 durante la reproducción online en iOS y el fallo donde pausar y reanudar avanzaba la barra de tiempo sin sonido.
- **Causa raíz**: El cliente `WEB_REMIX` de YouTube tiene impuesta una cuota CDN de 1 MB ($1,071,795$ bytes $\approx 59.5$ segundos en itag 140). A partir de ese byte, la CDN retornaba `HTTP 403 Forbidden`, invalidando el reproductor. La comprobación `test403Error` solo probaba `bytes=0-1`, arrojando un falso positivo.
- **Cambios**:
  - Incorporado el cliente nativo de Apple `VISIONOS` en `YouTubeClient.kt` (`xClientName: 101`, `clientVersion: 1.02`), el cual no tiene cuota temprana de 1MB ni requiere descifrado JS.
  - Añadida cabecera `Origin: https://www.youtube.com` y `X-Goog-Visitor-Id` para `VISIONOS` en `Ytmusic.kt`.
  - Actualizado `test403Error` en `Ytmusic.kt` para sondear tanto `bytes=0-1` como un rango profundo (`bytes=1200000-1200001`), descartando streams con cuota truncada.
  - Priorizado `VISIONOS` en `directUrlPlayerResponse()` de `YouTube.kt`.
- **Archivos**:
  - `core/service/kotlinYtmusicScraper/src/commonMain/kotlin/com/maxrave/kotlinytmusicscraper/models/YouTubeClient.kt`
  - `core/service/kotlinYtmusicScraper/src/commonMain/kotlin/com/maxrave/kotlinytmusicscraper/Ytmusic.kt`
  - `core/service/kotlinYtmusicScraper/src/commonMain/kotlin/com/maxrave/kotlinytmusicscraper/YouTube.kt`
- **Validación**:
  - Compilación exitosa en `iosSimulatorArm64` y `iosArm64`.
  - Verificada reproducción continua en simulador superando los 2 minutos (`subaq_enqueueAQBufferIntoAudioQueue` encolando búferes a más de 132s).
  - Verificado ciclo de Pausa -> Play: audio continúa activo y fluido.
  - Cero incidencias de `bounded audio request failed`.

---

### Compilación y empaquetado del archivo IPA para dispositivo
- **Tarea**: Generar el binario empaquetado `.ipa` listo para firma externa con `rustsign`.
- **Cambios**: Ejecutado `iosApp/build-device.sh` tras compilar el framework KMP `iosArm64`.
- **Archivos generados**: `iosApp/build/SimpMusic-unsigned.ipa` (~45 MB).
- **Validación**: Estructura `Payload/SimpMusic.app` verificada mediante `unzip -l`.

---

### Inicialización de StaffOS (Staff Engineer Operating System)
- **Tarea**: Preparar el repositorio para operar bajo la metodología y estándares de StaffOS (`https://github.com/richtunic/StaffOS`).
- **Cambios**:
  - Inicializada estructura de StaffOS (`AGENTS.md`, `skills/staffos/SKILL.md`, `.opencode/`, `commands/`, `staffos.json`).
  - Documentada la arquitectura, contexto, decisiones y estado de traspaso en `docs/`.
  - Estimación de ahorro de tokens ejecutada con éxito (~99.9% de reducción de lectura de tokens).

## [2026-12-11] Sincronización a SimpMusic v2.8.0 + Retiro de Telemetría y Promos
- Respaldado el port previo `v2.3.0` en `backup/custom-ios-v2.3` (raíz y `core`).
- Actualizada rama `dev` a `origin/dev` (`c2dd8891`, v2.8.0) y `core` a `origin/multiplatform` (`7f5fa88`).
- Retirados `SentryMetricsBridge` (`SimpMusicApp.swift`), `Sentry.init` y `reportPlayerError` (`MainViewController.kt`).
- Retirados `ReviewDialog`, `FootgunsStarDialog`, `BlogPromoDialog`, `ShareSavedLyricsDialog`, `PromoBanner` (`HomeScreen.kt`) y `LyricsPromoLine` (`LyricsPromoLine.kt`).
- Validado en simulador `iPhone 17 Pro` con compilación Gradle + Xcode limpia.
- Agregado `PlatformAlertDialog.kt` con diseño estilo Cupertino/iOS (tarjeta translúcida, texto centrado, divisores finos y botones iOS) aplicado en `HomeScreen.kt`.
- Refinados `ExplicitBadge`, `AIBadge` (`Badge.kt`) y `LiveBadge` (`AdapterItems.kt`) para iOS con esquinas redondeadas tipo cápsula/etiqueta y colores nativos.
- Verificado visualmente en el simulador `iPhone 17 Pro` tras compilación Gradle + Xcode limpia.
- Activada la interfaz Liquid Glass por defecto en iOS (`defaultLiquidGlassEnabled()` en `DataStoreManagerImpl.ios.kt`, `App.kt`, `MiniPlayer.kt` y `SettingsViewModel.kt`), verificada en instalación limpia en simulador.
- Vinculado el verificador de actualizaciones (`Ytmusic.kt`) y los enlaces de descarga (`App.kt`, `UnofficialBuildScreen.kt`, `README.md`) al nuevo repositorio `richtunic/SimpMusic-iOS`.
- Generado el paquete `dist/SimpMusic-2.8.0-ios-unsigned.ipa` (32 MB, `iosArm64` Release, firmado ad-hoc con entitlements vacíos para compatibilidad con Feather/AltStore/SideStore/TrollStore).
