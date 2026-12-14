# Aviso de modificaciones (GPL v3, sección 5)

TrackShield es una obra derivada de **NetGuard 2.337** (https://github.com/M66B/NetGuard),
© 2015–2026 Marcel Bokhorst (M66B), licenciada bajo GNU GPL v3.
Los archivos originales conservan sus avisos de copyright. Fecha de las modificaciones: 14 de diciembre de 2026.

## Archivos nuevos
- `app/src/main/java/eu/faircode/netguard/TrackerStats.java`: contador en memoria de bloqueos.
- `app/src/main/java/eu/faircode/netguard/ActivityTrackers.java`: pantalla de rastreadores bloqueados.
- `app/src/main/assets/hosts_base.txt`: lista base de dominios.
- `app/src/main/res/drawable/ts_ic_*.xml`: íconos vectoriales.
- `app/src/main/res/values/ts_colors.xml`
- `.github/workflows/build.yml`: compilación en GitHub Actions.

## Archivos modificados
- `build.gradle`, `gradle.properties`, `app/build.gradle`: id de aplicación `com.trackshield.app`, firma opcional, sin R8, sin jcenter, sin URL de actualizaciones.
- `ApplicationEx.java`: copia la lista base y activa el filtrado en el primer arranque.
- `ActivityMain.java`, `res/layout/main.xml`: tarjeta con el interruptor de protección contra rastreadores.
- `ServiceSinkhole.java`: bloqueo de subdominios, conteo de bloqueos, sin revisión de actualizaciones.
- `Util.java`: sin consulta a ipinfo.io.
- `IAB.java`: funciones "Pro" habilitadas.
- `AndroidManifest.xml`: registro de `ActivityTrackers`.
- `res/values/strings.xml`: nombre de la app y textos nuevos (en español).
- `res/mipmap-anydpi-v26/ic_launcher*.xml`: ícono adaptativo vectorial.

## Eliminados
- Material de tienda y capturas, scripts de `tools/`, Gradle wrapper (el workflow instala Gradle 8.9).
- El motor de red nativo en C (`app/src/main/jni/netguard`) **no se modificó**.
