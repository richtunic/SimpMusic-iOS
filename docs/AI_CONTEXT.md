# AI_CONTEXT

## Resumen corto

- **Proyecto**: SimpMusic iOS
- **Stack**: Kotlin Multiplatform (KMP 2.x), Compose Multiplatform, Swift / SwiftUI, AVFoundation (`AVPlayer`), Room / SQLite, Ktor Client, Okio, Koin DI.
- **Arquitectura**: Clean Architecture modularizada. Submódulo `core` con `:core:service:kotlinYtmusicScraper`, `:core:data`, `:core:domain`, además de `:composeApp` e `iosApp`.
- **Base de datos**: Room SQLite en contenedor de la aplicación (`Documents/Music Database`).
- **Autenticación**: Soporte para cookies de sesión de YouTube (`SAPISID`, `__Secure-3PAPISID`, `authuser`, `visitorData`).
- **Integraciones**: YouTube InnerTube API (clientes `VISIONOS`, `WEB_REMIX`, `MWEB`, `IOS`, `ANDROID_MUSIC`), Spotify API, LastFM, TIDAL, AutoEq, SponsorBlock.

## Principios StaffOS

- **Seguridad primero**: Sin credenciales ni claves privadas en el código fuente.
- **Código mínimo y quirúrgico**: Cero código inflado (*anti-slop*), resolver la causa raíz sin reescribir archivos innecesariamente ni añadir dependencias superfluas.
- **Cambios reversibles y respetuosos**: No descartar ni sobrescribir cambios no confirmados del usuario.
- **Validación obligatoria**: Todo cambio debe compilarse con Gradle (`compileKotlinIosArm64`, `compileKotlinIosSimulatorArm64`), verificarse con `xcodebuild` y validarse empíricamente en el simulador o dispositivo.
- **Documentación viva**: Mantener siempre actualizados `docs/AI_CONTEXT.md`, `docs/HANDOFF.md` y `docs/DECISIONS.md`.

## Reglas de desarrollo en SimpMusic iOS

- **No usar**:
  - Extractores JVM exclusivos (como NewPipe en iOS; iOS usa el extractor nativo de URLs directas de InnerTube con cliente `VISIONOS`).
  - Peticiones open-ended completas a googlevideo directas sin `ChunkedAudioResourceLoader` (AVPlayer puede ser rechazado).
  - Validaciones de rango superficiales (YouTube impone un tope de 1MB en ciertos clientes como `WEB_REMIX`).
  - Refactors masivos no solicitados.

## Prioridades actuales

1. **Estabilidad de reproducción en streaming para iOS**: Mantener activo el cliente `VISIONOS` con sonda de rango profundo para evitar bloqueos CDN de 1MB.
2. **Ciclo de empaquetado para sideloading**: Asegurar que `build-device.sh` genere de forma reproducible `SimpMusic-unsigned.ipa` para firma externa (ej. `rustsign`).
3. **Manejo de segundo plano y Now Playing**: Integración fluida con `MPNowPlayingInfoCenter` y `MPRemoteCommandCenter`.
