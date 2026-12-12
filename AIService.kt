barki-ai/
├── .github/
│   └── workflows/
│       └── android-apk.yml
├── build.gradle.kts
├── gradle.properties
├── settings.gradle.kts
└── app/
    ├── build.gradle.kts
    ├── proguard-rules.pro
    └── src/
        └── main/
            ├── AndroidManifest.xml
            ├── java/com/barki/ai/
            │   ├── AIService.kt
            │   ├── AppControl.kt
            │   ├── BackgroundService.kt
            │   ├── CameraManager.kt
            │   ├── MainActivity.kt
            │   ├── TTSManager.kt
            │   └── VoiceAssistant.kt
            └── res/
                ├── drawable/
                │   └── ic_barki_arc.xml
                ├── values/
                │   ├── colors.xml
                │   ├── strings.xml
                │   └── themes.xml
                └── xml/
                    ├── backup_rules.xml
                    └── data_extraction_rules.xml
