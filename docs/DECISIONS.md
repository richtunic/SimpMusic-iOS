# DECISIONS

## Registro de Decisiones de Arquitectura e Implementación

### Decisión 1: Adopción del cliente InnerTube `VISIONOS` para iOS
- **Fecha**: 2026-11-12
- **Decisión**: Integrar el cliente `VISIONOS` (`clientVersion: 1.02`, `xClientName: 101`, `deviceModel: RealityDevice17,1`) y priorizarlo en `directUrlPlayerResponse()` en [YouTube.kt](file:///Users/richtunic/Documents/Proyectos/SimpMusic%20iOS/core/service/kotlinYtmusicScraper/src/commonMain/kotlin/com/maxrave/kotlinytmusicscraper/YouTube.kt).
- **Motivo**: YouTube impone un límite de cuota temprana (`epbp=1`) a las peticiones del cliente `WEB_REMIX` sin autenticación completa de navegador de escritorio, cortando el streaming a los $1,071,795$ bytes (~59.5 segundos con itag 140) con `HTTP 403 Forbidden`. El cliente `VISIONOS` no tiene esta restricción y no requiere descifrado JS ni botguard.
- **Alternativas descartadas**:
  - `WEB_REMIX`: Capped a 1 MB en streaming anónimo.
  - `IOS`: Requiere `poToken` / botguard en peticiones sin iniciar sesión.
  - `ANDROID`: Formatos separados requieren multiplexión compleja.
- **Impacto**: La reproducción online fluye de forma ininterrumpida a lo largo de toda la duración de la canción.

---

### Decisión 2: Sonda de rango profundo en `test403Error`
- **Fecha**: 2026-11-12
- **Decisión**: Modificar `test403Error` en [Ytmusic.kt](file:///Users/richtunic/Documents/Proyectos/SimpMusic%20iOS/core/service/kotlinYtmusicScraper/src/commonMain/kotlin/com/maxrave/kotlinytmusicscraper/Ytmusic.kt) para verificar tanto `bytes=0-1` como un rango profundo (`bytes=1200000-1200001`).
- **Motivo**: Probar únicamente `bytes=0-1` arrojaba falsos positivos con URLs restringidas por YouTube, pues el inicio de la pista sí respondía 206 mientras que los fragmentos posteriores a 1 MB fallaban con 403.
- **Alternativas descartadas**:
  - Descargar 1 MB en memoria: Consume ancho de banda y retrasa el inicio de la reproducción.
- **Impacto**: Detección inmediata y precisa de URLs con cuota truncada en menos de 100 ms, permitiendo conmutar al cliente adecuado de manera transparente.

---

### Decisión 3: Carga por bloques de 256 KB en `ChunkedAudioResourceLoader`
- **Fecha**: 2026-11-12
- **Decisión**: Mantener `ChunkedAudioResourceLoader.swift` sirviendo fragmentos discretos de 256 KB sobre `googlevideo.com` bajo el esquema `simpmusic-audio://`.
- **Motivo**: AVPlayer emite solicitudes de rango abierto que la CDN de YouTube rechaza frecuentemente o cierra tras periodos cortos de inactividad. Fragmentar la petición mantiene la conexión viva y permite responder de forma determinista a saltos de reproducción (seeks).
- **Alternativas descartadas**:
  - Descargar la canción completa a disco antes de reproducir: Provoca esperas de 5 a 15 segundos antes de comenzar la reproducción.
- **Impacto**: Inicio instantáneo de reproducción y comportamiento estable en saltos temporales.

---

### Decisión 4: Flujo de empaquetado para sideloading (`build-device.sh`)
- **Fecha**: 2026-11-12
- **Decisión**: Generar el IPA no firmado mediante `xcodebuild -configuration Debug -sdk iphoneos CODE_SIGNING_ALLOWED=NO` empaquetado en `Payload/` dentro de `iosApp/build/SimpMusic-unsigned.ipa`.
- **Motivo**: Facilita la firma en un solo paso con utilidades modernas como `rustsign`, SideStore o TrollStore sin requerir certificados de desarrollo de pago durante la fase de compilación en CI/local.
- **Impacto**: Empaquetado automático en ~1 minuto listo para distribuir o probar en hardware real.

---

### Decisión 5: Adopción de SimpMusic v2.8.0 oficial (`origin/dev`) con iOS nativo
- **Fecha**: 2026-12-11
- **Decisión**: Migrar la rama `dev` a `origin/dev` (`c2dd8891`, v2.8.0) y `core` a `origin/multiplatform` (`7f5fa88`), conservando el port anterior en `backup/custom-ios-v2.3`.
- **Motivo**: El repositorio oficial incorporó soporte iOS completo (`PR #3042`), reproducción nativa con cliente `VISIONOS` en `NativePlayback.ios.kt`, motor `AVAudioEngine` para AutoMix sin cortes, interfaz Liquid Glass, carpeta `SimpMusic` en Archivos con respaldos automáticos, importación de Spotify/Apple Music y Kotlin 2.5.0 / Compose Multiplatform 1.13.0.
- **Impacto**: Paridad completa con upstream v2.8.0 manteniendo extracción `VISIONOS` sin límite de 1 MB.

---

### Decisión 6: Eliminación de telemetría, Sentry y diálogos promocionales/métricas
- **Fecha**: 2026-12-11
- **Decisión**: Deshabilitar `SentryMetricsBridge` en `SimpMusicApp.swift`, `Sentry.init`/`reportPlayerError` en `MainViewController.kt`, `LyricsPromoLine` y los diálogos de arranque (`ReviewDialog`, `FootgunsStarDialog`, `BlogPromoDialog`, `ShareSavedLyricsDialog`, `PromoBanner`) en `HomeScreen.kt`.
- **Motivo**: Requerimiento explícito de eliminar cualquier solicitud de métricas, telemetría o mensajes promocionales al abrir la app. Al dejar `Telemetry.sink == null`, tampoco se muestra el interruptor de estadísticas de uso en Ajustes.
- **Impacto**: Cero envío de métricas o reportes de fallos; arranque limpio sin ventanas promocionales.
