# 07 · Cambios de la revisión

> **Aviso.** «Hecho» significa diseñado y escrito en el prototipo. **No significa probado:** no tenía permiso para ejecutar código y lo he revisado leyéndolo. Antes de publicar hay que abrirlo en un móvil.

**Hecho** · **Simulado**: se ve, pero no hace lo real · **Parcial**: falta algo, y digo qué · **No hecho**

## 1. Punto por punto

### Decisiones

| Punto | Estado | Detalle |
|---|---|---|
| Color C en prototipo y documentos | Hecho | A y B, descartadas con motivo en `colores/OPCIONES.md` |
| Rutinas se queda | Hecho | Quinta pestaña |
| Reordenar igual de rápido o más | Hecho | Un toque por puesto, como ahora, y «Hacer ahora» para saltos largos. Justificado en `02`, paso 3 |
| Nutrición, pantalla principal | Hecho | Todo a la vista, sin submenús |
| Si falta un dato, vacío | Hecho | «Sin anotar» o «Sin dato» |

### Mantener

| Punto | Estado | Detalle |
|---|---|---|
| Vacío si no se marca; «Hecha: 100 kg × 12» | Hecho | |
| Barra fija, Ajustes a la vista, «Empezar sesión» antes de la lista | Hecho | |
| 48 px o más, pocos tamaños, color con icono y palabra | Hecho | Los iconos de duda y «más» no llevan palabra visible, solo etiqueta para lectores de pantalla |
| «Ninguna» en molestias | Hecho | |
| Clases y formatos del motor | Hecho | En Rutinas. Falta comprobarlo con el motor real |

### Corregir

| # | Punto | Estado | Detalle |
|---|---|---|---|
| 1 | Semáforo | Hecho | «Solo sensación, sin semáforo». Con datos, dice cuántos de 5 |
| 2 | Esfuerzo en la última serie | Hecho | Se guarda antes de preguntar. Se salta en fijas y por segundos |
| 3 | Esfuerzo en el descanso | Hecho | Debajo del crono. Un toque. En Rutinas sigue el selector, porque el motor lo lee |
| 4 | Doble toque | Hecho | Posición distinta y 700 ms sin toques |
| 5 | Objetivo del plan en el descanso | Hecho | La última vez, a 12 px |
| 6 | Ninguna serie hecha sin marcar | Hecho | «obj. 12» en gris. Los kilos sí salen con el valor del plan |
| 7 | Kcal al sustituir | Hecho | Si falta la cifra, «sin dato». Nada elegido por defecto |
| 8 | Motivo opcional | Hecho | «Bajón pre-entreno», el primero |
| 9 | Objetivo 10 km | Hecho | Fase, avance y qué falta. La cifra de la fase 2 es un ejemplo fijo |

### Quitar

| Punto | Estado | Detalle |
|---|---|---|
| «RPE 9» junto al RIR | Hecho | Fuera del prototipo, el comparador y los documentos. RPE solo en running, de 0 a 5 |
| Bienvenida | Hecho | |
| «Borrar todo» | Hecho | **Aparcado**, no descartado |

### Incluir

| Punto | Estado | Dónde y qué falta |
|---|---|---|
| Nota de cada ejercicio | Hecho | Sesión y Rutinas |
| Corregir cualquier serie | Hecho | Tocándola en Sesión o en el resumen; en Rutinas, en su casilla |
| Apuntar un día pasado | Hecho | El jueves 7 está vacío para probarlo |
| Ejercicios por segundos | Hecho | Plancha frontal |
| Reordenar desde Sesión | Hecho | «Ejercicio 2 de 6 ▾». Flechas; «Hacer ahora» solo está en Rutinas |
| Pausar o finalizar | Hecho | |
| Avisos, rehabilitación, objetivos, cambio de semana | Hecho | Solo hay tres semanas. Los objetivos son cifras fijas |
| Temporizador de intervalos | Hecho | Ajustes › «Hoy toca running» |
| Voz | Hecho | Usa la voz del navegador. Con otra app abierta puede callarse |
| Metrónomo | Parcial | Suena al trotar y ajusta el ritmo. Faltan el volumen y «cuándo suena», que la app sí tiene |
| Editar una carrera | Hecho | Rutinas › miércoles 6 |
| FC máxima, cadencia, calzado, terreno, notas | Hecho | |
| Carga aguda y crónica | Hecho | Se recalcula con las carreras del ejemplo |
| Resumen para Itamae | Hecho | |
| Adherencia, kcal semanales, próximos días | Parcial | Se ven, con cifras fijas: no cambian con lo que anotes |
| Control del viernes | Hecho | Peso y grasa. La foto es solo un recordatorio, como ahora |
| intervals.icu | Simulado | Conexión, estado y lectura |
| Alarma con otra app abierta | Simulado | Se ve el aviso y se prueba el sonido |
| Pantalla encendida | Parcial | Pide el bloqueo real. Puede no funcionar al abrir el archivo suelto |
| Historial de check-ins | Hecho | Ajustes, «¿Cómo estás hoy?» y Progreso › Cuerpo |
| Botón de dudas | Simulado | Copia dónde vas; no abre el proyecto |

### Color C

| Punto | Estado | Detalle |
|---|---|---|
| Descanso, Running, Progreso y Nutrición | Hecho | En el prototipo |
| Running oscuro con contrastes | Hecho | «C de noche». Calculados a mano; el comparador los recalcula |
| Distinguir botón, opción y título | Hecho | `01`, punto 4 |

### No hecho

- **Probarlo.** Ni prototipo ni comparador se han abierto.
- **Lo que la app ya tiene y el prototipo no enseña:** selector de periodo en Progreso, series por semana, calendario del semáforo, gráficos de VFC y sueño, tarjetas de todas las fases, «Subir todo mi historial», foto de los avatares y reiniciar el descanso. Hay que conservarlo.
- **Botón «atrás» de Android:** no cierra las hojas en el prototipo.

---

## 2. Solo aspecto

Se puede publicar primero. No cambia qué se guarda ni cuándo.

- Paleta C, C de noche y colores de los gráficos.
- Letra, espaciado, radios, sombras e iconos en lugar de emojis.
- Botón, opción marcada y título diferenciados.
- Tamaño de los botones.
- Cinta en lugar de las barras actuales.
- Textos de `05` que no describen un comportamiento nuevo.
- Barra fija y Ajustes como pestaña. Es navegación: no toca datos, pero sí cómo se cambia de vista.
- «Empezar sesión» antes de la lista.

**Tres cuidados**
1. **No adelantar textos que prometen algo nuevo.** «Se guarda solo», «Solo sensación, sin semáforo» o «obj. 12» deben salir con su cambio, no antes.
2. **El motor lee de la pantalla.** Las clases y el orden de las casillas de Rutinas no se pueden tocar.
3. **El fondo oscuro también está en `manifest.json` y en la app de Android.** Hay que generarla de nuevo. Hasta entonces se verá un destello oscuro al abrir.

---

## 3. Cambia datos o funcionamiento

### 3.1 Sin tocar datos guardados

| Cambio | Dato que usa | ¿Migración? |
|---|---|---|
| Doble toque | Ninguno | No |
| Orden: repetir toque, «Hacer ahora», desde Sesión | `sensei_order_FECHA`, mismo formato | No |
| Descanso: objetivo del plan; si falta, no usar la última vez (línea 1673) | Lee el plan y `sensei_history` | No |
| Sesión: proponer el objetivo, no la última vez (línea 2554) | Lee el plan | No |
| Cronómetro de segundos | Guarda en `reps`, como ahora | No |
| Apuntar un día pasado sin arrancar el descanso | `sensei_progress_FECHA`, `sensei_history` | No |
| Calzado y terreno sin rellenar (4500-4501) | `sensei_last_calzado` pasa a ser sugerencia | No |
| Interruptores de voz y pantalla | Dos claves nuevas `senseicfg_` | No. Sin clave, encendidos, como ahora |

### 3.2 Cambian lo que se guarda o cómo se lee

| Cambio | Dato afectado | ¿Migración? |
|---|---|---|
| **Semáforo sin datos medidos** | `sensei_checkin_FECHA`: `semaforo` admite un valor nuevo, «sin», y `sensacion` puede ir vacía. Se sube a sensei-data | **No reescribir; sí adaptar la lectura.** Progreso recalcula la luz de todos los días: al cambiar `computeSemaforo`, los antiguos sin datos dejarán de salir verdes. Hay que quitar el «buena» por defecto (3803) y añadir «sin» al calendario (4198), que hoy fallaría |
| **Serie hecha solo si se marca** | `sensei_progress_FECHA` y `sensei_history`. Hoy basta con que haya repeticiones (1496, 2073) | **Regla por fecha.** Días anteriores al cambio: se respetan como están. Desde el cambio, manda `done`. Sin esa regla, abrir y guardar un día antiguo podría borrar series |
| **Esfuerzo vacío** | `rir` en ambos sitios. Pasa a «—» si no se toca | **No es posible limpiar lo antiguo.** El RIR del plan y el real son iguales. Conviene anotar la fecha del cambio y no mezclar periodos al analizar |
| **Repeticiones fijas sin esfuerzo** | `rir` a «—». El plan ya lo indica con «FIJO» en el texto | No. Es más seguro un campo propio en el plan |
| **Nada elegido en Nutrición** | `sensei_nutrition_history`: `items` solo lleva lo marcado | **No es posible limpiar lo antiguo.** Los «tal cual» sin tocar no se distinguen. El resumen ya sabe escribir «sin registrar» |
| **Kcal del cambio** | Mismo historial: `kcal_aprox` nuevo en cada sustitución. **Y `nutrition.json`:** los equivalentes son texto y necesitan kcal | **Sí, en el menú.** Lo prepara Itamae; la app debe aceptar los dos formatos. Sustituciones antiguas: sin kcal propias, «sin dato». La media de semanas pasadas cambiará |
| **Motivo vacío** | `extras[].motivo`: vacío en vez de «otro» (3486) | No. Los «otro» antiguos son ambiguos y se quedan |
| **Proteína sin responder** | `proteinaPostEntreno`: vacío en vez de «no» (3495) | No. Los «no» antiguos son ambiguos. El resumen debe distinguir vacío de «no» |
| **Guardar con cada toque y anotar ayer** | Mismo historial | No. Ayer necesita calcular bien la fecha (1051) |
| **Control del viernes en Nutrición** | `peso` y `grasa` siguen en `sensei_checkin_FECHA` | No. Pero puede haber peso sin check-in: la portada y el historial deben admitirlo |
| **RPE de 0 a 5** | `rpe` admite 0; hoy, de 1 a 5 | No. Ojo: varias partes tratan el 0 como «sin dato» |
| **«Ninguna» distinto de «sin anotar»** | `dolores`: hoy es una lista vacía en los dos casos | No. Las listas vacías antiguas son ambiguas |
| **Editar o apuntar carreras** | `sensei_history`: falta guardar los **minutos totales**. Hoy solo se usan para la carga y se pierden | No reescribir. En una carrera antigua con RPE, los minutos salen de carga ÷ RPE. Sin RPE, «sin dato» |
| **Fase de los 10 km** | La fase 1 sale de `repeticiones` y `bloqueMin`, ya guardados. La fase 2 necesita un campo nuevo: km sin parar. La meta está en `progreso.json`, en sensei-data | No para la fase 1. Para la 2, campo nuevo vacío |

### 3.3 Fuera del brief, pero te afecta

Nutrición **no se sube** a sensei-data: `buildDayLog` solo envía fuerza, running y check-in. Al usarla a diario, o se añade o sigue dependiendo del texto para Itamae y de las copias. Es una decisión tuya: subiría más datos personales a tu repositorio privado.

---

## 4. Orden recomendado

De menor a mayor riesgo. **Antes de cada fase, guardar una copia del historial.**

| Fase | Qué | Riesgo | Se da por buena si |
|---|---|---|---|
| **0** | Abrir el prototipo en el móvil y en el gimnasio | Ninguno | Funciona y se lee |
| **1** | Aspecto (apartado 2) | Bajo | Una sesión completa guarda lo mismo que antes |
| **2** | Funcionamiento sin datos (3.1) | Bajo-medio | Orden y descanso correctos en una semana real |
| **3** | Semáforo, motivo, proteína y molestias vacías | Medio | El historial antiguo se abre y nada nuevo sale verde sin datos |
| **4** | Nutrición: sin elegir, kcal del cambio y ayer. Antes, kcal de Itamae | Medio | El total cuadra a mano dos días |
| **5** | Running: editar, minutos, RPE 0 y fase 1 | Medio | La carga coincide antes y después |
| **6** | Fuerza: serie hecha solo si se marca y esfuerzo vacío | **Alto** | Una copia de días antiguos se abre y se guarda sin perder series |
| **7** | Fase 2 de los 10 km y, si quieres, subir Nutrición | Medio | — |

La fase 6 va casi al final porque toca el historial de fuerza, el más valioso. Es también la que más se acerca a tu regla de oro: si te urge, puede ir tras la 3, pero nunca junto con otra.

**Quien lea sensei-data** debe saber antes de las fases 3 y 6 que llegarán `semaforo: "sin"` y RIR «—».
