# chat TV

Aplicación Android basada en Discord Web, pensada para Android TV, móviles y tablets.

## Compilación automática con GitHub Actions

Cada push a `main` (y cada Pull Request dirigido a `main`) ejecuta la compilación Android. También puedes iniciarla manualmente desde **Actions → Build chat TV APK → Run workflow**.

Cuando termine:
1. Abre la pestaña **Actions** del repositorio.
2. Entra en la ejecución más reciente de **Build chat TV APK**.
3. En **Artifacts**, descarga `chat-tv-debug-apk`.
4. Descomprime el ZIP y encontrarás `app-debug.apk`.

La APK de depuración sirve para instalar y probar; no es una APK firmada para publicar en Google Play.

## Sesión de Discord y datos

La app habilita cookies, cookies de terceros y almacenamiento DOM de WebView. Android WebView mantiene esos datos en el almacenamiento privado de la aplicación y el código sincroniza las cookies al pausar o cerrar la app. En condiciones normales, la sesión puede seguir iniciada al volver a abrirla.

**Importante:** Discord puede invalidar una sesión, pedir de nuevo el inicio de sesión o limitar WebView. No se puede garantizar que la sesión nunca caduque. No guardamos ni enviamos la contraseña por separado: el inicio de sesión ocurre directamente en la página de Discord y los datos de sesión quedan gestionados por WebView. No borres los datos de la aplicación ni uses “Borrar almacenamiento” si quieres conservar la sesión.

## Requisitos y modos

- Android Studio reciente y JDK 17.
- Android SDK 35.
- **TV:** controles grandes y navegación con mando.
- **Móvil:** vista adaptada a pantallas táctiles.
- **PC:** solicita la interfaz web de escritorio mediante User-Agent.

Esta app es un contenedor WebView de https://discord.com/login, no un cliente oficial de Discord. La compatibilidad de Discord Web, especialmente voz y vídeo, depende de Android System WebView y del dispositivo.
