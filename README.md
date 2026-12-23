# ADHD Planner (MVP)

App Android local para planificación diaria inspirada en *The Adult ADHD Tool Kit* (Ramsay & Rostain).

## Qué hace (MVP)
- Lista integral de tareas (captura rápida, solo título).
- Lista diaria ("Hoy") elegida desde la integral.
- Planificador diario con hora de inicio y fin.
- Sesión de planificación de 10 minutos (temporizador 600 s).
- Notificaciones locales 10/15 minutos antes (tareas y planificación).
- Exportar/importar datos a JSON local.

## Qué NO hace (MVP)
- Sin cuenta, sin servidor, sin nube, sin analíticas, sin rastreo.
- Sin internet para funcionar. Sin sincronización entre dispositivos.
- Sin proyectos/etiquetas/estadísticas/gamificación/IA/calendario externo.

## Privacidad
Todos los datos quedan en el dispositivo (Room/SQLite). La app no declara permiso de internet.

## Estado
Hito 1 (base): proyecto Android (Kotlin + Jetpack Compose + Room), navegación `Integral / Hoy / Planificador`, licencia y README. Funciones de tareas/notificaciones/exportación se implementan en hitos siguientes.

## Compilar
Requiere Android SDK y JDK 17+.
```bash
./gradlew assembleDebug
```

## Licencia
GPL-3.0-or-later. Ver `LICENSE`.
