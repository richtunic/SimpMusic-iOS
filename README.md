<div align="center">
  <img src="https://raw.githubusercontent.com/maxrave-dev/SimpMusic/dev/fastlane/metadata/android/en-US/images/featureGraphic.png" alt="SimpMusic Banner" width="760">
  <h1>SimpMusic for iOS</h1>
  <p>
    <strong>An open-source, ad-free YouTube Music client for iOS</strong> — powered by Compose Multiplatform, Kotlin/Native, and native <code>AVAudioEngine</code>.
  </p>
  <p>
    <img src="https://img.shields.io/badge/Platform-iOS%2017%2B-000000?style=for-the-badge&logo=apple&logoColor=white" alt="Platform iOS">
    <img src="https://img.shields.io/badge/Base-SimpMusic%20v2.8.0-1DB954?style=for-the-badge" alt="Base SimpMusic v2.8.0">
    <img src="https://img.shields.io/badge/UI-Liquid%20Glass-0A84FF?style=for-the-badge" alt="Liquid Glass UI">
    <img src="https://img.shields.io/badge/Telemetry-None-34C759?style=for-the-badge" alt="Zero Telemetry">
  </p>
</div>

---

> [!IMPORTANT]
> **Huge thanks to [@maxrave-dev](https://github.com/maxrave-dev) and all contributors of the original [SimpMusic](https://github.com/maxrave-dev/SimpMusic) project!**
> This repository is an **iOS-focused port and privacy-hardened build** based on SimpMusic `v2.8.0`, tailored for smooth sideloading (`.ipa`), **Liquid Glass** enabled by default, iOS-native alerts/badges, and zero telemetry or startup popups.

---

## Table of Contents

- [How It Works](#how-it-works)
- [What We Have vs. What We Don't Have](#what-we-have-vs-what-we-dont-have)
- [Screenshots](#screenshots)
- [Installing the IPA (Free Methods)](#installing-the-ipa-free-methods)
- [FAQ](#faq)
- [Building from Source (For Contributors)](#building-from-source-for-contributors)
- [Credits & License](#credits--license)

---

## How It Works

SimpMusic for iOS combines **Compose Multiplatform (`1.13.0`)** and **Kotlin `2.5.0`** shared business logic with a native **Swift / AVFoundation** audio & system integration layer:

1. **Direct YouTube Music Streaming (`VISIONOS` InnerTube Client):**
   Because JVM-based extractors (like NewPipe) cannot run on iOS/Native, this build resolves direct AAC/HLS streams natively through YouTube's `VISIONOS` InnerTube client. This avoids the 1 MB (~59-second) CDN throttle and plays full tracks without requiring browser cookies or `poToken`.
2. **Native `AVAudioEngine` Playback:**
   Audio is decoded and played through `AVAudioEngine`, enabling gapless transitions, **AutoMix** tempo/pitch ramps without dropouts, Lock Screen & Control Center controls (`MPNowPlayingInfoCenter`), and background playback.
3. **iOS-First Polish:**
   - **Liquid Glass** interface enabled out of the box.
   - **iOS-native styled alert dialogs** and refined capsule badges (`LIVE`, `AI`, `E`).
   - **Zero Telemetry / Zero Nags:** Sentry crash/metrics reporting, usage statistics prompts, review/star dialogs, and remote promo banners are completely removed.

---

## What We Have vs. What We Don't Have

### ✅ What We Have (Working & Tested)
- **Stable Streaming & Background Playback:** Full-length YouTube Music streaming with no known crashes or playback errors.
- **Liquid Glass UI by Default:** Translucent floating navigation bar, mini-player, and iOS-styled dialogs/badges.
- **Synced Lyrics & Translation:** LRCLIB, Musixmatch, YouTube transcripts, word-by-word eLRC, and keyless AI translation via Kilo.
- **Offline Downloads & Smart Downloads:** Download songs/playlists locally and automatically cache your most-played tracks.
- **Library & Playlist Import:** Import playlists from **Spotify** and **Apple Music** links, plus local playlists and favorites.
- **Files App Integration:** Dedicated `SimpMusic` folder in the iOS **Files** app with automatic backups.
- **Scrobbling & Extras:** Last.fm, ListenBrainz, SponsorBlock, ReturnYouTubeDislike, Radio Builder, Listen Together, YouTube Comments, and AMOLED / Dark / Light themes.
- **100% Clean Launch:** No metrics consent prompts, no Sentry SDK reporting, no review popups, and no promo banners.

### ❌ What We Don't Have (Current Limitations)
- **Apple CarPlay UI:** You **can** play audio through CarPlay (via Bluetooth/USB audio and standard Now Playing/steering-wheel controls), **but** SimpMusic does **not** currently appear as an interactive app screen inside Apple CarPlay.
- **App Store Distribution:** Not published on the Apple App Store; must be installed via `.ipa` sideloading or Xcode.
- **Telemetry / Remote Config Promos:** Intentionally removed in this build.

---

## Screenshots

<div align="center">
  <table>
    <tr>
      <td align="center"><strong>Home & MiniPlayer</strong></td>
      <td align="center"><strong>Now Playing</strong></td>
      <td align="center"><strong>Search & Moods</strong></td>
    </tr>
    <tr>
      <td><img src="docs/screenshots/02-home-playing.png" width="240" alt="Home Screen"></td>
      <td><img src="docs/screenshots/03-now-playing.png" width="240" alt="Now Playing"></td>
      <td><img src="docs/screenshots/04-search.png" width="240" alt="Search"></td>
    </tr>
    <tr>
      <td align="center"><strong>Live Search Results</strong></td>
      <td align="center"><strong>Library</strong></td>
      <td align="center"><strong>Settings (Liquid Glass)</strong></td>
    </tr>
    <tr>
      <td><img src="docs/screenshots/05-search-results.png" width="240" alt="Search Results"></td>
      <td><img src="docs/screenshots/06-library.png" width="240" alt="Library"></td>
      <td><img src="docs/screenshots/07-settings.png" width="240" alt="Settings"></td>
    </tr>
  </table>
</div>

---

## Installing the IPA (Free Methods)

Since SimpMusic is not on the App Store, you can install the `.ipa` file on your iPhone or iPad for free using any standard iOS sideloading tool. Simply download the latest `.ipa` from our [**Releases page**](https://github.com/richtunic/SimpMusic-iOS/releases/latest) and load it with one of the tools below:

<div align="center">
  <table>
    <tr>
      <td align="center" width="170">
        <a href="https://altstore.io/">
          <img src="https://img.shields.io/badge/AltStore-007AFF?style=for-the-badge&logo=apple&logoColor=white" alt="AltStore">
        </a>
        <br><sub>Free 7-day signing via AltServer (Windows / macOS)</sub>
      </td>
      <td align="center" width="170">
        <a href="https://sidestore.io/">
          <img src="https://img.shields.io/badge/SideStore-5856D6?style=for-the-badge&logo=icloud&logoColor=white" alt="SideStore">
        </a>
        <br><sub>On-device Wi-Fi refresh without a PC after initial setup</sub>
      </td>
      <td align="center" width="170">
        <a href="https://sideloadly.io/">
          <img src="https://img.shields.io/badge/Sideloadly-FF9500?style=for-the-badge&logo=apple&logoColor=white" alt="Sideloadly">
        </a>
        <br><sub>Simple USB / Wi-Fi IPA installer for Windows & macOS</sub>
      </td>
    </tr>
    <tr>
      <td align="center" width="170">
        <a href="https://github.com/khcrysalis/Feather">
          <img src="https://img.shields.io/badge/Feather-34C759?style=for-the-badge&logo=swift&logoColor=white" alt="Feather">
        </a>
        <br><sub>On-device signer for personal/enterprise certificates</sub>
      </td>
      <td align="center" width="170">
        <a href="https://github.com/opa334/TrollStore">
          <img src="https://img.shields.io/badge/TrollStore-AF52DE?style=for-the-badge&logo=apple&logoColor=white" alt="TrollStore">
        </a>
        <br><sub>Permanent signing on supported iOS versions (no 7-day limit)</sub>
      </td>
      <td align="center" width="170">
        <a href="https://developer.apple.com/xcode/">
          <img src="https://img.shields.io/badge/Xcode-147EFB?style=for-the-badge&logo=xcode&logoColor=white" alt="Xcode">
        </a>
        <br><sub>Build & run directly on your device from source</sub>
      </td>
    </tr>
  </table>
</div>

> **Tip:** If you use a free Apple ID with **AltStore**, **SideStore**, or **Sideloadly**, Apple limits free developer certificates to 3 active apps and requires refreshing every 7 days (SideStore can automate this over Wi-Fi).

---

## FAQ

<details>
<summary><strong>Does it work reliably without errors or the 59-second audio cutoff?</strong></summary>
<br>
Yes. All core features (Home, Search, streaming playback, synced lyrics, Now Playing, Library, and Settings) are tested and working cleanly. The <code>VISIONOS</code> InnerTube client + <code>AVAudioEngine</code> pipeline prevents the 1 MB / 59-second cutoff.
</details>

<details>
<summary><strong>Do I need to log in to YouTube Music?</strong></summary>
<br>
No. Anonymous playback works out of the box. You can optionally sign in from Profile/Settings if you want to sync your personal YouTube Music playlists, liked songs, and recommendations.
</details>

<details>
<summary><strong>Does Apple CarPlay work?</strong></summary>
<br>
<strong>Audio playback works</strong> when connected to CarPlay (you can play, pause, skip, and see track info on the CarPlay Now Playing screen), but there is <strong>no dedicated CarPlay browse/app interface</strong> inside CarPlay yet.
</details>

<details>
<summary><strong>Does this build send any analytics, crash reports, or usage metrics?</strong></summary>
<br>
No. Sentry initialization, metrics bridges, and usage-statistics/promo/review popups have been completely disabled in this iOS build.
</details>

<details>
<summary><strong>Can I turn off Liquid Glass if I prefer the classic look?</strong></summary>
<br>
Yes. Liquid Glass is enabled by default on iOS, and you can toggle or adjust its tint anytime in <strong>Settings → Interface</strong>.
</details>

---

## Building from Source (For Contributors)

### Prerequisites
- macOS with **Xcode 26+**
- **JDK 21**
- Git submodules initialized (`git submodule update --init --recursive`)

### Build for iOS Simulator
```bash
# 1. Build the Kotlin Multiplatform framework
python3 scripts/build-ios-framework.py :iosFramework:linkDebugFrameworkIosSimulatorArm64

# 2. Build the Xcode app
xcodebuild -project iosApp/SimpMusic.xcodeproj \
  -scheme SimpMusic \
  -configuration Debug \
  -sdk iphonesimulator \
  -derivedDataPath build/ios-sim \
  CODE_SIGNING_ALLOWED=NO \
  SKIP_KOTLIN_BUILD=YES \
  build
```

### Build Unsigned `.ipa` for Device (`arm64`)
```bash
# 1. Build the Release Kotlin framework
python3 scripts/build-ios-framework.py :iosFramework:linkReleaseFrameworkIosArm64

# 2. Archive with Xcode (unsigned)
xcodebuild archive \
  -project iosApp/SimpMusic.xcodeproj \
  -scheme SimpMusic \
  -configuration Release \
  -archivePath build/ios/SimpMusic.xcarchive \
  CODE_SIGNING_ALLOWED=NO \
  SKIP_KOTLIN_BUILD=YES
```

---

## Credits & License

- **Original Project & Creator:** [maxrave-dev/SimpMusic](https://github.com/maxrave-dev/SimpMusic) — All credit for SimpMusic's architecture, UI, and multiplatform engine goes to **[@maxrave-dev](https://github.com/maxrave-dev)** and the upstream contributors.
- **License:** Licensed under the **GNU General Public License v3.0 (GPL-3.0)** — see [LICENSE](LICENSE) for details.
