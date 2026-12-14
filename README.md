# TrackShield

App personal para Android que limita que empresas y apps vean lo que haces en Internet. Es una versión modificada de [NetGuard](https://github.com/M66B/NetGuard) (GPL v3) con una capa de protección contra rastreadores al estilo de DuckDuckGo.

Funciona como una VPN **local**: el túnel termina en tu teléfono, sin servidor propio, sin cuenta y sin analítica.

## Qué hace

- **Protección contra rastreadores** (interruptor en la pantalla principal). Bloquea por nombre de dominio, y también sus subdominios, los rastreadores y anuncios de **todas** las apps. Incluye una lista base y puede descargar una más grande desde *Ajustes → Descargar archivo hosts*.
- **Cortafuegos por app** (el de NetGuard). Bloquea Wi-Fi y/o datos móviles por app, con reglas por pantalla encendida, roaming, etc.
- **Rastreadores bloqueados**. Toca la tarjeta de protección para ver los dominios bloqueados en esta sesión y cuántas veces. Los datos solo viven en memoria.
- **Sin conexiones propias**. Se quitó el aviso de actualizaciones (GitHub) y la consulta de organización de una IP (ipinfo.io). Solo se conecta a internet cuando tú descargas una lista de bloqueo.

## Cambios respecto a NetGuard

Ver [NOTICE.md](NOTICE.md). En resumen: nuevo nombre e id (`com.trackshield.app`), interruptor y pantalla de rastreadores, bloqueo de subdominios, lista base incluida, funciones "Pro" habilitadas, sin revisión de actualizaciones ni consultas externas, íconos vectoriales propios.

## Compilar con GitHub

1. Crea un repositorio y sube esta carpeta a la rama `main`.
2. Entra a **Actions → Compilar APK** (se ejecuta con cada `push`, o con *Run workflow*).
3. Al terminar, descarga el APK en **Artifacts → TrackShield-debug**.
4. Para publicar una versión crea una etiqueta `v1.0.0`; el APK se adjunta en **Releases**.

El workflow instala Java 17, el SDK de Android, el NDK 25.2 y CMake (el motor de red está escrito en C) y usa Gradle 8.9. **No se ha compilado todavía**: si falla, copia el error de Actions y se corrige.

## Usar

1. Instala el APK y ábrelo. La primera vez la protección ya viene activada.
2. Enciende el interruptor de arriba a la derecha (la VPN). Android pide permiso para crear la VPN.
3. Para que no se apague sola: *Ajustes → Red → VPN → TrackShield → VPN siempre activada*.
4. Para dejar una app **fuera** de todo (sin cortafuegos ni filtro), abre su fila y desmarca *Aplicar reglas y condiciones*.

## Límites

- Bloquea por **nombre de dominio**. Una app que use DNS cifrado propio (DoH), una IP fija o el *DNS privado* de Android en modo estricto puede saltarse el filtro. Si usas DNS privado, déjalo en "Automático" o "Desactivado".
- Android no dice qué app hizo cada consulta DNS, por eso los rastreadores bloqueados se muestran en conjunto, no por app como hace DuckDuckGo.
- No inspecciona HTTPS ni descifra nada.
- Bloquear un rastreador puede romper alguna app (anuncios integrados, enlaces de seguimiento). Si pasa, excluye esa app como se explica arriba.
- Permiso `QUERY_ALL_PACKAGES` (para listar tus apps): válido por APK, no para Google Play.
- La versión es *debug*: sirve para uso personal. Para una versión *release* firmada crea un `keystore.properties` (ver `app/build.gradle`).

## Licencia

GNU General Public License v3 (ver [LICENSE](LICENSE)). Copyright de NetGuard: © 2015–2026 Marcel Bokhorst (M66B). Si compartes el APK, debes ofrecer también este código fuente.
