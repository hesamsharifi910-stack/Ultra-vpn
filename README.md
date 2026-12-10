# Ultra-vpn — Starter Scaffold

This repository is the initial Android project scaffold for Ultra-vpn.

## Planned modules
- Tor
- Geph
- Fox
- Store

**Important:** this starter does not yet contain working Tor, Geph, or Fox VPN engines. The module cards are UI placeholders only. Real VPN operation requires auditing and integrating the corresponding source code, native libraries, licenses, Android service lifecycle, ABI support, and network configuration.

## Build
The GitHub Actions workflow builds a debug APK on pushes and pull requests to `main`.

1. Push this repository to GitHub.
2. Open the **Actions** tab.
3. Select **Android CI** and wait for the workflow to finish.
4. Download the `ultra-vpn-debug-apk` artifact.

## Current Android configuration
- Kotlin
- Android Gradle Plugin 8.6.1
- Gradle 8.7 (provided by GitHub Actions)
- JDK 17
- compileSdk / targetSdk 35
- minSdk 26
- Application ID: `com.hesam.ultravpn`

The application ID is a provisional value. Change it before the first release if a different ID is required.

## Scope discipline
Only Tor, Geph, Fox, and Store are included in the initial product plan. Do not add unrelated modules or features without an explicit request.
