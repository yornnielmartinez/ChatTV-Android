# chat TV

Aplicación Android basada en Discord Web, pensada para Android TV, móviles y tablets.

## Requisitos
- Android Studio reciente
- JDK 17
- Android SDK 35

## Compilar
1. Abre esta carpeta en Android Studio.
2. Espera la sincronización de Gradle.
3. Ejecuta la configuración `app` en un dispositivo Android.
4. Para generar la APK: **Build > Build Bundle(s) / APK(s) > Build APK(s)**.

## Modos
- **TV:** controles grandes y navegación con mando.
- **Móvil:** vista adaptada a pantallas táctiles.
- **PC:** solicita la interfaz web de escritorio mediante User-Agent.

## Notas
Esta app es un contenedor WebView de https://discord.com/login, no un cliente oficial de Discord. La compatibilidad de Discord Web, voz, vídeo y autenticación depende de la versión de Android System WebView y del dispositivo. No se guardan contraseñas en la aplicación.
