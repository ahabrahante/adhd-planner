# MVP — App de planificación para TDAH

Documento para desarrollar la primera versión con OpenCode.

Basado en tres elementos de *The Adult ADHD Tool Kit: Using CBT to Facilitate Coping Inside and Out*, de J. Russell Ramsay y Anthony L. Rostain:

1. **Comprehensive To-Do List** — lista integral de tareas.
2. **Daily To-Do List** — lista diaria de tareas.
3. **Daily Planner** — planificador diario.

> Este documento describe solo el MVP. No añadir funciones fuera de este alcance sin una decisión explícita posterior.

---

## 1. Objetivo

Crear una aplicación de teléfono sencilla que una los tres elementos anteriores en un solo flujo diario.

La idea es que sea como una libreta en el bolsillo: siempre disponible, difícil de perder y sin fricción para usarla.

El flujo principal es:

```text
Capturar todo
    ↓
Elegir las tareas de hoy
    ↓
Ponerles una hora de inicio y fin
    ↓
Recibir un aviso antes de cada tarea
```

La app debe ayudar a externalizar la planificación. No debe convertirse en un gestor de proyectos ni en una app de productividad llena de opciones.

## 2. Principios del producto

1. **Simple antes que completa.** Si una función no ayuda a capturar, elegir para hoy o planificar con hora, queda fuera del MVP.
2. **Privada por diseño.** Sin cuenta, sin servidor, sin nube, sin analíticas y sin rastreo.
3. **Local primero.** Todos los datos se guardan en el dispositivo y la app funciona sin internet.
4. **Código abierto y libre.** Cualquiera debe poder revisar el código y comprobar que la app no envía datos a ningún sitio.
5. **Pocas decisiones.** Capturar una tarea debe llevar segundos. Configurar la app no debe ser una tarea más.
6. **Avisar sin castigar.** Recordatorios mediante notificaciones, no alarmas intrusivas.

## 3. Alcance del MVP

### Incluido

- Lista integral de tareas.
- Lista diaria de tareas.
- Planificador diario con hora de inicio y fin.
- Sesión diaria de planificación de 10 minutos.
- Temporizador de 600 segundos para la sesión de planificación.
- Notificación local 10 o 15 minutos antes de cada tarea planificada.
- Notificación local antes de la sesión de planificación.
- Marcar tareas como hechas.
- Exportar e importar los datos en un archivo local.
- Ajustes mínimos: anticipación del aviso y hora habitual de planificación.

### Fuera del MVP

No implementar en esta versión:

- Cuentas de usuario.
- Sincronización entre dispositivos.
- Servidor, nube o copias automáticas en internet.
- Proyectos, etiquetas, categorías, prioridades complejas o tableros.
- Plugins o extensiones.
- Colaboración o tareas compartidas.
- Estadísticas, rachas, puntos o gamificación.
- Inteligencia artificial.
- Integración con calendarios externos.
- Versión para escritorio, web o iOS.
- Temas visuales configurables más allá de un diseño claro y legible.

## 4. Plataforma y tecnología recomendada

### Plataforma del MVP

- **Android solamente.**

Motivo: reduce el alcance y permite hacer bien las notificaciones locales y el temporizador en el teléfono que se va a usar a diario.

### Stack recomendado

- **Lenguaje:** Kotlin.
- **Interfaz:** Jetpack Compose.
- **Base de datos local:** Room sobre SQLite.
- **Notificaciones:** notificaciones locales de Android, programadas en el dispositivo.
- **Trabajo programado:** mecanismos locales de Android adecuados para avisos a una hora concreta, respetando los permisos del sistema.
- **Exportación/importación:** archivo JSON elegido por el usuario mediante el selector de archivos de Android.
- **Sin dependencias de red para funcionar.** La app no necesita permiso de internet para el MVP.

No usar un backend. No usar servicios de analíticas, publicidad, informes de fallos en la nube ni notificaciones push de un servidor.

### Licencia recomendada

- **GPL-3.0-or-later**, si se quiere que las versiones derivadas sigan siendo libres.
- Incluir el archivo `LICENSE` desde el primer repositorio público.
- Revisar que todas las dependencias sean compatibles con la licencia elegida.

La licencia puede cambiarse antes de publicar el proyecto, pero debe quedar decidida antes de aceptar contribuciones externas.

## 5. Pantallas

La navegación principal tendrá tres secciones. Deben poder alcanzarse con un toque.

```text
[ Integral ] [ Hoy ] [ Planificador ]
```

La sesión de planificación y los ajustes serán pantallas secundarias.

### 5.1. Lista integral

Es el lugar para capturar todo lo que hay que hacer, sin tener que organizarlo en ese momento.

Debe permitir:

- Añadir una tarea escribiendo solo su título.
- Ver las tareas pendientes.
- Editar el título de una tarea.
- Borrar una tarea, con confirmación o posibilidad de deshacer.
- Marcar una tarea como hecha.
- Enviar una tarea a la lista de hoy.
- Ver si una tarea ya está seleccionada para hoy.

Reglas:

- El título es el único campo obligatorio.
- No pedir fecha, prioridad, categoría ni descripción al capturar.
- Las tareas hechas no deben estorbar en la lista principal. Pueden ocultarse o mostrarse en una sección separada y sencilla.
- Añadir una tarea debe ser posible en menos de 5 segundos desde que se abre la pantalla, sin contar el tiempo de escribir.

### 5.2. Lista diaria — Hoy

Es la selección pequeña de tareas para el día actual, tomada de la lista integral.

Debe permitir:

- Ver solo las tareas elegidas para hoy.
- Añadir tareas desde la lista integral.
- Quitar una tarea de hoy sin borrarla de la lista integral.
- Marcar una tarea de hoy como hecha.
- Pasar una tarea de hoy al planificador asignándole hora de inicio y fin.
- Ver claramente cuáles ya tienen hora y cuáles todavía no.

Reglas:

- Una tarea puede estar en la lista integral sin estar en la lista de hoy.
- Quitarla de hoy no la borra ni la marca como hecha.
- Si una tarea de hoy se marca como hecha, también queda hecha en la lista integral.
- La pantalla debe favorecer una lista corta. No imponer un límite duro en el MVP, pero mostrar el número de tareas elegidas para hoy.

### 5.3. Planificador diario

Muestra las tareas de hoy que tienen hora, ordenadas por hora de inicio.

Debe permitir:

- Ver la hora de inicio, la hora de fin y el título de cada tarea.
- Asignar o cambiar la hora de inicio y fin de una tarea de hoy.
- Quitar la hora de una tarea sin quitarla de la lista de hoy.
- Marcar una tarea planificada como hecha.
- Ver la sesión de planificación de 10 minutos como un bloque más del día.
- Identificar visualmente el bloque actual y el siguiente, sin colores estridentes.

Reglas:

- La hora de fin debe ser posterior a la hora de inicio.
- Si dos bloques se solapan, avisar de forma sencilla, pero no bloquear al usuario en el MVP.
- Cambiar la hora de una tarea debe reprogramar su notificación.
- Quitar la hora o marcarla como hecha debe cancelar su notificación pendiente.
- El planificador es del día actual. No construir un calendario semanal o mensual en el MVP.

### 5.4. Planificación de 10 minutos

Es la sesión diaria para revisar la lista integral, elegir las tareas de hoy y ponerles hora.

Debe permitir:

- Configurar una hora habitual para planificar.
- Recibir una notificación 10 o 15 minutos antes de esa hora, según el ajuste general.
- Iniciar un temporizador de **600 segundos** en cuenta atrás.
- Ver el tiempo restante en formato `MM:SS`.
- Pausar y reanudar el temporizador.
- Reiniciar el temporizador.
- Terminar la sesión antes de que llegue a cero.
- Durante la sesión, moverse entre la lista integral, la lista de hoy y el planificador sin perder el temporizador.

Reglas:

- El temporizador es de 600 segundos. No convertirlo en un temporizador genérico configurable en el MVP.
- Al llegar a cero, mostrar un aviso sencillo de que terminó el tiempo de planificación.
- El aviso de fin no debe ser una alarma intrusiva.
- La sesión de planificación no crea una tarea normal en la lista integral.

### 5.5. Ajustes mínimos

Solo estos ajustes en el MVP:

- Anticipación de las notificaciones: **10 minutos** o **15 minutos**.
- Hora habitual de planificación diaria.
- Activar o desactivar las notificaciones.
- Exportar datos.
- Importar datos.

No añadir más ajustes sin una razón clara relacionada con el flujo principal.

## 6. Flujo diario esperado

1. Llega la notificación de planificación, 10 o 15 minutos antes de la hora elegida.
2. El usuario abre la app e inicia el temporizador de 600 segundos.
3. Revisa la lista integral.
4. Elige las tareas de hoy.
5. Les asigna hora de inicio y fin en el planificador.
6. Cuando el temporizador llega a cero, termina de planificar y empieza el día.
7. Antes de cada tarea planificada llega una notificación local.
8. Al terminar una tarea, la marca como hecha.
9. Las tareas no terminadas siguen existiendo en la lista integral para poder elegirlas otro día.

Durante el día, si aparece algo nuevo, se captura directamente en la lista integral sin interrumpir lo que se está haciendo para clasificarlo.

## 7. Notificaciones

- Son **notificaciones locales**, programadas en el propio teléfono.
- No usar notificaciones push ni ningún servidor.
- Anticipación global: 10 o 15 minutos, elegida en ajustes.
- Se aplican a:
  - Cada tarea de hoy con hora de inicio.
  - La sesión diaria de planificación.
- El texto debe ser breve. Ejemplo: `En 10 minutos: Llamar a…`.
- Al tocar la notificación, abrir la pantalla relacionada: planificador o planificación.
- Pedir el permiso de notificaciones de Android en un momento comprensible, explicando para qué se usará.
- Si el usuario deniega el permiso, la app debe seguir funcionando sin notificaciones.
- Reprogramar los avisos cuando cambie la hora, la anticipación o la hora de planificación.
- Cancelar el aviso si la tarea se borra, se marca como hecha o se le quita la hora.
- Tener en cuenta el reinicio del teléfono: los avisos futuros deben seguir programados o reprogramarse al abrir la app o al arrancar el sistema, según lo que permita Android.

## 8. Datos y privacidad

### Reglas de privacidad

- Todos los datos se guardan localmente en el dispositivo.
- Sin cuenta de usuario.
- Sin servidor.
- Sin nube.
- Sin analíticas.
- Sin publicidad.
- Sin rastreo.
- Sin enviar títulos de tareas fuera del teléfono.
- La app debe funcionar completamente sin conexión.
- No pedir permisos que no sean necesarios para las funciones del MVP.

### Exportar e importar

Como no hay nube, exportar es la forma de no perder la libreta si se cambia o se pierde el teléfono.

- Exportar a un archivo JSON en la ubicación que elija el usuario.
- Importar desde un archivo JSON elegido por el usuario.
- Antes de importar, avisar de que puede sustituir los datos actuales y pedir confirmación.
- El formato debe incluir una versión, por ejemplo `"version": 1`, para poder evolucionar sin romper copias antiguas.

## 9. Modelo de datos mínimo

Modelo orientativo. OpenCode puede ajustar nombres y detalles técnicos, pero no debe añadir entidades para funciones fuera del MVP.

### Task

```text
id: identificador único
title: texto obligatorio
isDone: booleano
createdAt: fecha y hora de creación
completedAt: fecha y hora o nulo
selectedForDate: fecha o nulo
plannedStart: hora o nulo
plannedEnd: hora o nulo
```

Notas:

- `selectedForDate` indica si la tarea está en la lista diaria de una fecha concreta.
- `plannedStart` y `plannedEnd` solo tienen sentido para la tarea seleccionada para ese día.
- Al pasar a un nuevo día, las tareas no hechas no deben desaparecer de la lista integral.
- Las tareas planificadas de días anteriores no deben seguir mostrando notificaciones.

### Settings

```text
reminderMinutesBefore: 10 o 15
planningTime: hora habitual de planificación
notificationsEnabled: booleano
```

### Planning session

La sesión de planificación puede tratarse como un bloque especial del planificador, no como una tarea normal.

```text
date: fecha
plannedStart: hora
durationSeconds: 600
```

El estado del temporizador en curso puede mantenerse en memoria o guardarse localmente si hace falta para que no se pierda al cambiar de pantalla.

## 10. Diseño de interfaz

- Una sola cosa clara por pantalla.
- Texto grande y legible.
- Botones grandes y fáciles de tocar.
- Captura de tareas siempre visible o a un toque en la lista integral.
- Sin menús escondidos para las acciones principales.
- Sin exceso de colores. Usar color solo para distinguir estado: pendiente, hoy, planificada, hecha y bloque actual.
- La app debe entenderse sin tutorial.
- Evitar animaciones que distraigan o ralenticen el uso.
- Respetar el modo claro/oscuro del sistema si no complica el MVP.

## 11. Orden de implementación

Implementar por hitos pequeños y comprobables. No construir todo de una vez.

### Hito 1 — Base local

- Crear el proyecto Android con Kotlin y Jetpack Compose.
- Crear la base de datos local con Room.
- Crear la navegación con las tres secciones principales.
- Añadir `LICENSE` y un `README.md` breve.
- Comprobar que la app abre y funciona sin internet.

### Hito 2 — Lista integral

- Añadir, editar, borrar y marcar tareas como hechas.
- Guardar los datos localmente y recuperarlos al cerrar y abrir la app.

### Hito 3 — Lista diaria y planificador

- Enviar tareas de la lista integral a hoy.
- Quitar tareas de hoy sin borrarlas.
- Asignar, cambiar y quitar hora de inicio y fin.
- Mostrar el planificador ordenado por hora.

### Hito 4 — Planificación y temporizador

- Configurar la hora habitual de planificación.
- Mostrar la sesión de planificación en el planificador.
- Implementar el temporizador de 600 segundos con pausa, reanudación, reinicio y fin anticipado.

### Hito 5 — Notificaciones locales

- Ajuste global de 10 o 15 minutos.
- Notificación antes de cada tarea planificada.
- Notificación antes de la planificación.
- Cancelación y reprogramación al cambiar o completar tareas.
- Manejo del permiso de notificaciones denegado.

### Hito 6 — Exportar e importar

- Exportar JSON a un archivo elegido por el usuario.
- Importar JSON con confirmación previa.
- Comprobar que una copia exportada puede importarse en una instalación limpia.

### Hito 7 — Cierre del MVP

- Revisar permisos: solo los necesarios.
- Revisar que no haya red, analíticas ni rastreo.
- Probar el flujo diario completo.
- Corregir errores que impidan usarla a diario.
- No añadir funciones nuevas en este hito.

## 12. Criterios de aceptación del MVP

El MVP está terminado cuando se cumple todo esto:

- [ ] Puedo añadir una tarea a la lista integral escribiendo solo el título.
- [ ] Puedo cerrar y abrir la app sin perder las tareas.
- [ ] Puedo elegir tareas de la lista integral para hoy.
- [ ] Puedo quitar una tarea de hoy sin borrarla de la lista integral.
- [ ] Puedo poner hora de inicio y fin a una tarea de hoy.
- [ ] Veo las tareas planificadas ordenadas por hora.
- [ ] Puedo marcar una tarea como hecha desde hoy o desde el planificador.
- [ ] Puedo configurar la hora habitual de planificación.
- [ ] Puedo iniciar un temporizador de 600 segundos para planificar.
- [ ] Puedo pausar, reanudar, reiniciar y terminar antes el temporizador.
- [ ] Recibo una notificación local 10 o 15 minutos antes de una tarea planificada, según el ajuste elegido.
- [ ] Recibo una notificación local antes de la sesión de planificación.
- [ ] Si cambio la hora de una tarea, su notificación se reprograma.
- [ ] Si marco una tarea como hecha o le quito la hora, su notificación se cancela.
- [ ] La app funciona sin internet.
- [ ] La app no pide cuenta ni envía datos fuera del teléfono.
- [ ] Puedo exportar mis datos a un archivo local.
- [ ] Puedo importar ese archivo y recuperar mis datos.
- [ ] El código está en un repositorio con una licencia libre y un `README.md` que explica qué hace y qué no hace la app.

## 13. Prompt inicial para OpenCode

Copiar y pegar al empezar el desarrollo:

```text
Lee el documento mvp-app-tdah-planificador.md completo antes de escribir código.

Vamos a construir solo el MVP descrito ahí: una app Android privada, local, de código abierto y libre, que une la lista integral de tareas, la lista diaria y el planificador diario de The Adult ADHD Tool Kit.

Reglas:
- No añadas funciones fuera del MVP.
- Sin cuenta, sin servidor, sin nube, sin analíticas, sin rastreo y sin internet para funcionar.
- Todos los datos deben guardarse localmente en el dispositivo.
- Mantén la interfaz simple: Integral, Hoy y Planificador.
- Incluye la sesión de planificación de 10 minutos con temporizador de 600 segundos.
- Las notificaciones deben ser locales, 10 o 15 minutos antes según un ajuste global.

Empieza solo por el Hito 1. Antes de implementarlo, dime en pocas líneas qué archivos vas a crear y qué decisiones técnicas vas a tomar. Después implementa el Hito 1, compila o ejecuta las comprobaciones disponibles y dime cómo probarlo. No avances al Hito 2 hasta que yo te lo pida.
```

## 14. Decisiones pendientes

Estas decisiones no bloquean el MVP y pueden tomarse durante el desarrollo:

- Nombre definitivo de la app.
- Licencia exacta, si no se usa GPL-3.0-or-later.
- Si las tareas hechas se ocultan o se muestran en una sección separada.
- Si al llegar a cero el temporizador vibra suavemente o solo muestra un aviso visual.
- Publicación futura en F-Droid u otra tienda, fuera del MVP.
