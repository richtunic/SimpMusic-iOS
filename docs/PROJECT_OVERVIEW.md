# PROJECT_OVERVIEW

## Nombre del proyecto
**SimpMusic iOS**

## Objetivo
Cliente moderno de streaming y reproducción de música para iOS desarrollado con **Compose Multiplatform** y un arnés nativo en **Swift / AVFoundation**, con soporte para YouTube Music, listas de reproducción locales, letras sincronizadas, ecualización y scrobbling.

## Usuarios objetivo
Usuarios de iOS que buscan una alternativa ligera, personalizable y sin anuncios para reproducir su catálogo musical de YouTube Music y bibliotecas personales, con soporte para sideloading (AltStore, SideStore, TrollStore, rustsign).

## Funcionalidades actuales
- **Reproducción de audio en streaming**: Resolución de streams directos itag 140 AAC vía cliente `VISIONOS` sin límites de cuota temprana de 1MB.
- **Cargador por fragmentos para AVPlayer**: `ChunkedAudioResourceLoader.swift` gestiona bloques de 256 KB sobre `googlevideo.com` evitando rechazos de rangos abiertos de AVPlayer.
- **Interfaz Compose Multiplatform**: Now Playing screen, Miniplayer, Exploración, Biblioteca local, Búsqueda y Gestión de listas de reproducción.
- **Integración con el sistema iOS**: `AVPlayerBridge.swift` sincroniza con `MPNowPlayingInfoCenter`, centro de control y eventos de interrupción de audio.
- **Empaquetado de dispositivo**: Script automatizado `iosApp/build-device.sh` que compila para arquitectura `arm64` y genera un `.ipa` no firmado listo para firmar.

## Funcionalidades pendientes / En mejora
- Transición suave y crossfade en reproducción continua de cola.
- Descargas locales offline optimizadas para almacenamiento en contenedor de iOS.
- Soporte para widgets de reproducción y Live Activities (Dynamic Island).

## Stack tecnológico
- **Lenguaje**: Kotlin 2.x, Swift 5.x
- **UI**: Compose Multiplatform (Jetpack Compose para iOS / Desktop / Android), SwiftUI (Root container)
- **Audio**: AVFoundation (`AVPlayer`, `AVAssetResourceLoaderDelegate`, `AVAudioSession`)
- **Red y Scraping**: Ktor Client con motor nativo Darwin / Okio, InnerTube Scraper en Kotlin Common
- **Base de datos**: AndroidX Room (KMP SQLite)
- **Inyección de dependencias**: Koin

## Restricciones importantes
- **Extracción en iOS**: NewPipe no compila para iOS/Native. Toda extracción en iOS ocurre a través de los clientes nativos InnerTube (`VISIONOS`, `WEB_REMIX`, etc.) y descifrado de firmas sin dependencias JVM.
- **Restricción de CDN googlevideo**: Clientes Web estándar (`WEB_REMIX`) están limitados a 1 MB (~59 segundos de audio) sin botguard o cookies de navegador completas. El cliente `VISIONOS` no sufre este límite.
- **Firma de código**: El proyecto se compila con `CODE_SIGNING_ALLOWED=NO` para permitir la firma externa mediante herramientas de sideloading como `rustsign`.
