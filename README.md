# Sound Switch

An Android home-screen widget with three controls:

- **Bluetooth** opens Android's Bluetooth settings. Android 13 and newer do not allow ordinary apps to silently enable or disable Bluetooth.
- **Ring** switches between Normal and Vibrate.
- **Media** mutes or unmutes the music stream without changing its volume level.

Open the app once after installation for setup guidance. If Android blocks a ringer change, use its **Open Do Not Disturb access** button and allow Sound Switch. Add the widget through your launcher’s Widgets menu.

For direct installation, download `SoundSwitch-1.0.apk` from this repository and open it on your phone.

Build a debug APK with JDK 17 and Android SDK 35 using `./gradlew assembleDebug` (or `gradlew.bat assembleDebug` on Windows). The installable file is `app/build/outputs/apk/debug/app-debug.apk`. On your phone, open the APK and allow installation from that source when prompted. The phone's actual Bluetooth control remains in system settings.

Licensed under the [MIT License](LICENSE).
