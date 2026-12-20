# Ethiopic Wear

Wear OS tile and watch face complication that show today's Ethiopian date in Geez numerals.

- **Tile**: weekday, large day number, month and year. Refreshes after midnight.
- **Complication**: short text (day + month) and long text (weekday, month, day + year).

Build with the included GitHub Actions workflow (Actions tab, Build APK, Run workflow) or Android Studio.

## Install on a watch
Wear OS watches have no browser installer, so the APK is installed with adb over Wi-Fi:
1. On the watch: Settings, About, tap Build number 7 times. Then Developer options, enable ADB debugging and Wireless debugging.
2. In Wireless debugging, choose "Pair new device" and note the pairing code, address and port.
3. On a computer with adb: `adb pair <address:port>`, then `adb connect <address:port>`, then `adb install app-debug.apk`.

## Use
- Tile: swipe on the watch face, scroll to the end and tap + (or long-press a tile, then add), pick "Ethiopian date".
- Complication: long-press the watch face, tap Edit, choose a complication slot and pick "Ethiopian date".
