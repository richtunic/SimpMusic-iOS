# ARCHITECTURE

## Estructura general

El proyecto está organizado en una arquitectura multiplataforma con separación estricta de responsabilidades:

```txt
SimpMusic iOS (Root)
│
├── composeApp/                     # Lógica de presentación y pantallas Compose compartidas
│   ├── src/commonMain/kotlin/      # UI Compose, ViewModels, estados de NowPlaying, Library, etc.
│   └── src/iosMain/kotlin/         # MainViewController, IosPlaybackBridgeAccess, bootstrap
│
├── core/                           # Submódulo central con la lógica de negocio y datos
│   ├── service/kotlinYtmusicScraper/ # Scraper multiplataforma de YouTube InnerTube
│   ├── data/                       # Repositorios, base de datos Room, DataStore y mediaplayer bridges
│   └── domain/                     # Modelos de dominio, interfaces de repositorios y bridges de audio
│
└── iosApp/                         # Arnés nativo de la aplicación iOS (Xcode project)
    ├── iosApp.swift                # Punto de entrada de la aplicación SwiftUI
    ├── AVPlayerBridge.swift        # Implementación nativa de DomainIosAudioPlayerBridge
    ├── ChunkedAudioResourceLoader.swift # Delegado AVAssetResourceLoader con fragmentos de 256 KB
    └── build-device.sh             # Script de empaquetado para generar SimpMusic-unsigned.ipa
```

---

## Flujo de Reproducción de Audio en iOS

1. **Selección de pista**: El usuario pulsa una pista en la UI de Compose.
2. **Resolución de Stream (`YouTube.kt`)**:
   - `customPlayer(videoId)` solicita la información del reproductor.
   - Si NewPipe no está disponible (caso iOS), se llama a `directUrlPlayerResponse()`.
   - Se consulta a YouTube con el cliente `VISIONOS` (`clientVersion: 1.02`, `xClientName: 101`) enviando `X-Goog-Visitor-Id` y origen `https://www.youtube.com`.
   - `test403Error(url)` valida que la CDN responda `HTTP 206` tanto para el inicio (`bytes=0-1`) como para un rango superior al límite de 1MB (`bytes=1200000-1200001`).
3. **Paso al reproductor nativo (`IosMediaPlayer.kt` -> `IosPlaybackBridgeAccess` -> `NativeAudioPlayerBridge`)**:
   - Kotlin transfiere la URL resuelta al puente nativo de Swift vía `setSource(url, playWhenReady)`.
4. **Alimentación por fragmentos (`ChunkedAudioResourceLoader`)**:
   - La URL se redirige mediante un esquema virtual (`simpmusic-audio://`).
   - `ChunkedAudioResourceLoader` descarga el audio en fragmentos secuenciales de 256 KB solicitados bajo demanda por `AVPlayer`.
   - Esto evita bloqueos de `googlevideo.com` por peticiones abiertas de tamaño de archivo completo.
5. **Control de transporte e interfaz**:
   - `NativeAudioPlayerBridge` actualiza `MPNowPlayingInfoCenter` con título, artista, duración y carátula.
   - Las órdenes del centro de control y pantalla de bloqueo se transmiten de vuelta al puente de audio.

---

## Base de datos y Almacenamiento

- **Motor**: Room KMP (SQLite nativo en iOS vía libsqlite3).
- **Ruta en iOS**: `~/Library/Developer/CoreSimulator/Devices/.../data/Containers/Data/Application/<UUID>/Documents/Music Database`
- **Tablas clave**: `song`, `queue`, `playlist`, `local_playlist`, `lyrics`, `GoogleAccountEntity`.

---

## Decisiones Importantes de Compilación

- **Framework estático**: `ComposeApp.framework` se compila como framework estático (`isStatic = true`) con `-lsqlite3`.
- **Firma de código**: Desactivada a nivel de compilación (`CODE_SIGNING_ALLOWED=NO`) para permitir sideloading con herramientas independientes como `rustsign`.
