# 07 · Cambios de la revisión

> **Aviso.** «Hecho» significa diseñado y escrito en el prototipo o en los documentos. **No significa probado por mí:** no tenía permiso para ejecutar el código, ni siquiera para comprobar la sintaxis. Sensei abrió el prototipo en un móvil simulado, hasta el apartado 8, y funciona. **Los seis retoques del apartado 9 son posteriores y nadie los ha ejecutado.** Donde los apartados 0 a 8 digan «sin ejecutar» o «probarlo», se refieren a mí y a su momento.

**Hecho** · **Simulado**: se ve, pero no hace lo real · **Parcial**: falta algo, y digo qué · **No hecho**

Índice: 0, los cinco retoques · 1, los ocho arreglos y las cuatro decisiones · 2, la revisión anterior · 3, solo aspecto · 4, navegación · 5, cambia datos o funcionamiento · 6, orden recomendado · 7, final de sesión y resumen · 8, respuestas de Sensei · **9, los últimos seis retoques (lo último, 31 de diciembre)**.

## 0. Cinco retoques

| # | Punto | Estado | Detalle |
|---|---|---|---|
| 1 | Amarillo aunque falten datos | Hecho | Con 1 o 2 datos fuera y sin el mínimo: «Amarillo · faltan datos · 2 de 5». Gris solo si lo medido está en rango. Tabla completa en `02`, paso 2. Para verlo: Estados del prototipo › «Amarillo, faltan datos» |
| 2 | Terreno con botones | Hecho | Cinta · Calle · Otro, sin nada elegido. Cómo se leen los textos antiguos, en 5.5 |
| 3 | Calle, mantenimiento | Hecho | «Mantenimiento: no cuenta para cerrar la fase», en gris. Suma minutos y carga. La tarjeta de fase usa solo carreras en cinta. Para verlo: Estados del prototipo › «En la calle» |
| 4 | `valida: false` | Hecho | Nunca es limpia. Fila propia en 5.2 y regla en `02`, punto 3. También en el prototipo: «Marcada no válida» |
| 5 | Orden de publicación | Hecho en documento | La versión de pruebas pasa a la fase 0, antes de publicar nada (6). La copia previa sale como archivo y no se restaura con una sesión en marcha (6.1). El prototipo hace las dos cosas con sus datos de ejemplo |

**No hecho**
- **Probarlo.** Los cambios de estos retoques tampoco se han ejecutado: no tenía permiso para lanzar scripts.
- **Crear la versión de pruebas.** Está descrita, no montada. Queda fuera de la carpeta `rediseno/`.
- **Ver `progreso.json`.** No está en esta copia. Lo que digo de él sale del encargo y de cómo lo lee `index.html`.

### Confirmado, sin cambios

- Mínimo de tres datos para el verde: VFC, pulso en reposo y temperatura.
- Fase 1 solo en cinta.
- Pulso sin banda = falta el dato.
- RPE de la última ronda, aparte del de toda la carrera.
- Caminata de 1 minuto comprobada y solo rondas enteras.
- `metas.running` tiene `fcMax` 138 y `rpeMax` 3. Confirmado por Sensei.
- Los umbrales del semáforo de la maqueta son de ejemplo. En la app se quedan los actuales: **no se toca `SEMAFORO`** (`index.html:2145`). Cambian las reglas que lo usan, no sus cifras.

### Lo que he interpretado en estos retoques

- **«Otro» se trata como «Calle».** La tarjeta usa solo carreras en cinta, así que tampoco cierra la fase ni sale en rojo.
- **Sin terreno no decide la fase.** Si tiene más rondas que la de la tarjeta, sale un aviso gris, «Falta el dato: terreno», con un botón para completarlo.
- **«Regular» con 1 o 2 datos fuera** enseña la luz de lo medido, no «por sensación». El color es el mismo.
- **Calle y `valida: false` a la vez:** manda la calle. Sale «Mantenimiento» y tampoco es limpia.

## 1. Ocho arreglos y cuatro decisiones

### Arreglos

| # | Punto | Estado | Detalle |
|---|---|---|---|
| 1 | Running fuera del verde | Hecho | «Correr igualmente», secundario, y un aviso con el motivo encima. En verde, «Empezar carrera», principal. Igual en Hoy y en Rutinas. Ocho estados en Ajustes › Estados del prototipo › «Hoy toca running» |
| 2 | Verde con un solo dato | Hecho | Mínimo: VFC, pulso en reposo y temperatura, los tres. Sin ellos y con lo medido en rango, «Faltan datos» y cuáles. Con algo fuera, retoque 1. Reglas en `02`, paso 2 |
| 3 | Fase 1 de 10 km | Hecho | Siete criterios, cada uno con «Cumple», «No cumple» o «Falta el dato». Tres estados para verlo: no limpia, faltan datos y limpia |
| 4 | Reordenar | Hecho | La repetición solo vale en el mismo sitio. Mecanismo abajo |
| 5 | «Ninguna» | Hecho en documento | Campo propio `molestiasEstado`. Fila de 5.2 |
| 6 | Valor «sin» | Hecho en documento | Lista completa de sitios en 5.3 |
| 7 | Copias | Hecho en documento | Las dos, en 6.1. La versión aislada es la fase 0; la restauración que sustituye, la 3, antes de cualquier fase de datos |
| 8 | Fase 1 de publicación | Hecho en documento | Solo aspecto. Barra fija y orden de «Empezar sesión», en la fase 2 |

**Cómo funciona ahora el reordenado**
- **El fallo:** la regla miraba solo el tiempo y la dirección. «Subir» en un ejercicio y enseguida «Subir» en otro movía el primero.
- **Ahora:** cada toque guarda el punto de la pantalla. El siguiente toque repite el mismo ejercicio solo si cae a 24 px o menos, antes de 1,2 segundos y sin haber desplazado la lista.
- **En cualquier otro sitio** manda el botón tocado, aunque sea al instante.
- **Al repetir** no importa qué ha quedado bajo el dedo, así que tampoco se marca una serie por error.
- **Límites:** si quieres mover justo el ejercicio que acaba de caer bajo el dedo, espera 1,2 segundos. Si bajo el dedo queda un botón desactivado, el navegador ignora el toque y no pasa nada.

### Decisiones

| Decisión | Estado | Dónde queda |
|---|---|---|
| Fase 1 con una carrera limpia de 10'/1' × 8 | Hecho | Prototipo; `02`, punto 3; `03`, Progreso; 5.2 |
| Semáforo solo con sensación | Hecho | Prototipo; `02`, paso 2; `05`. Mal: «Rojo por sensación · 0 de 5 datos». Regular: amarillo. Bien: gris |
| Kcal de los equivalentes en campo aparte | Hecho en documento | 5.2. En el prototipo ya sale «sin dato» si falta. **No hecho:** el campo en `nutrition.json`, que no podía tocar, y las cifras, que son de Itamae |
| Nutrición a sensei-data, agrupada | Hecho en documento | 5.4. El prototipo solo lo dice en un texto; no sube nada |

### Lo que interpreté, ya confirmado

- **Tres datos fuera dan rojo aunque falte el mínimo.** Lo que falta no puede mejorarlo. Con uno o dos fuera, por lo mismo, amarillo: retoque 1.
- **Pulso sin banda = faltan datos.** No cuenta como cumplido ni como incumplido.
- **El RPE de la última ronda es un dato aparte.** El que ya existe es de toda la carrera y de él sale la carga. Usar uno solo falsearía el otro.
- **La caminata de 1 minuto también se comprueba**, porque la meta es 10'/1'.
- **Una ronda cuenta solo si es entera.** La app da por buena media ronda (`index.html:5031`). Así, ocho rondas de 5 minutos pasarían por 80 minutos.

### Fuera de los ocho puntos

- En rojo, Rutinas enseñaba «Empezar sesión» como principal y Hoy no. Ahora los dos lo ponen secundario.
- El prototipo guarda con una clave nueva. Lo que tuvieras anotado en la versión anterior no aparece.

---

## 2. La revisión anterior, punto por punto

### Decisiones

| Punto | Estado | Detalle |
|---|---|---|
| Color C en prototipo y documentos | Hecho | A y B, descartadas con motivo en `colores/OPCIONES.md` |
| Rutinas se queda | Hecho | Quinta pestaña |
| Reordenar igual de rápido o más | Hecho | Un toque por puesto, como ahora, y «Hacer ahora» para saltos largos. Corregido en el arreglo 4 |
| Nutrición, pantalla principal | Hecho | Todo a la vista, sin submenús |
| Si falta un dato, vacío | Hecho | «Sin anotar», «Sin dato» o «Faltan datos» |

### Mantener

| Punto | Estado | Detalle |
|---|---|---|
| Vacío si no se marca; «Hecha: 100 kg × 12» | Hecho | |
| Barra fija, Ajustes a la vista, «Empezar sesión» antes de la lista | Hecho | |
| 48 px o más, pocos tamaños, color con icono y palabra | Hecho | Los iconos de duda y «más» no llevan palabra visible, solo etiqueta para lectores de pantalla |
| «Ninguna» en molestias | Hecho | Necesita campo propio: arreglo 5 |
| Clases y formatos del motor | Hecho | En Rutinas. Falta comprobarlo con el motor real |

### Corregir

| # | Punto | Estado | Detalle |
|---|---|---|---|
| 1 | Semáforo | Hecho | Rehecho en el arreglo 2 y en la decisión sobre la sensación |
| 2 | Esfuerzo en la última serie | Hecho | Se guarda antes de preguntar. Se salta en fijas y por segundos |
| 3 | Esfuerzo en el descanso | Hecho | Debajo del crono. Un toque. En Rutinas sigue el selector, porque el motor lo lee |
| 4 | Doble toque | Hecho | Posición distinta y 700 ms sin toques |
| 5 | Objetivo del plan en el descanso | Hecho | La última vez, a 12 px |
| 6 | Ninguna serie hecha sin marcar | Hecho | «obj. 12» en gris. Los kilos sí salen con el valor del plan |
| 7 | Kcal al sustituir | Hecho | Si falta la cifra, «sin dato». Nada elegido por defecto |
| 8 | Motivo opcional | Hecho | «Bajón pre-entreno», el primero |
| 9 | Objetivo 10 km | Hecho | Rehecho en el arreglo 3. La cifra de la fase 2 es un ejemplo fijo |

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
| Temporizador de intervalos | Hecho | Ajustes › Estados del prototipo › «Hoy toca running» |
| Voz | Hecho | Usa la voz del navegador. Con otra app abierta puede callarse |
| Metrónomo | Parcial | Suena al trotar y ajusta el ritmo. Faltan el volumen y «cuándo suena», que la app sí tiene |
| Editar una carrera | Hecho | Rutinas › miércoles 6 |
| FC máxima, cadencia, calzado, terreno, notas | Hecho | |
| Carga aguda y crónica | Hecho | Se recalcula con las carreras del ejemplo |
| Resumen para Itamae | Hecho | Se queda como respaldo cuando Nutrición se suba sola |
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

## 3. Solo aspecto (fase 1)

No cambia qué se guarda, cuándo, ni dónde está cada cosa.

- Paleta C, C de noche y colores de los gráficos.
- Letra, espaciado, radios, sombras e iconos en lugar de emojis.
- Botón, opción marcada y título diferenciados.
- Tamaño de los botones.
- Cinta en lugar de las barras actuales.
- Textos de `05` que no describen un comportamiento nuevo.

**Tres cuidados**
1. **No adelantar textos que prometen algo nuevo.** «Faltan datos», «Amarillo · faltan datos», «Rojo por sensación», «Mantenimiento: no cuenta para cerrar la fase», «Solo sensación, sin semáforo», «Se guarda aquí con cada toque» u «obj. 12» salen con su cambio, no antes.
2. **El motor lee de la pantalla.** Las clases y el orden de las casillas de Rutinas no se pueden tocar.
3. **El fondo oscuro también está en `manifest.json` y en la app de Android.** Hay que generarla de nuevo. Hasta entonces se verá un destello oscuro al abrir.

## 4. Navegación (fase 2, en otra publicación)

- Barra fija con Hoy, Rutinas, Nutrición, Progreso y Ajustes.
- «Empezar sesión» antes de la lista.

Va aparte porque cambia dónde está cada cosa. Si algo falla, se sabe si ha sido el color o el recorrido, y se puede deshacer uno sin el otro.

---

## 5. Cambia datos o funcionamiento

### 5.1 Sin cambiar el formato de lo guardado

| Cambio | Dato que usa | ¿Migración? |
|---|---|---|
| Doble toque | Ninguno | No |
| Orden: repetir solo en el mismo sitio, «Hacer ahora», desde Sesión | `sensei_order_FECHA`, mismo formato | No |
| Descanso: objetivo del plan; si falta, no usar la última vez (línea 1673) | Lee el plan y `sensei_history` | No |
| Sesión: proponer el objetivo, no la última vez (línea 2554) | Lee el plan | No |
| Cronómetro de segundos | Guarda en `reps`, como ahora | No |
| Apuntar un día pasado sin arrancar el descanso | `sensei_progress_FECHA`, `sensei_history` | No |
| Calzado sin rellenar (4501) | `sensei_last_calzado` pasa a ser sugerencia | No |
| Interruptores de voz y pantalla | Dos claves nuevas `senseicfg_` | No. Sin clave, encendidos, como ahora |

### 5.2 Cambian lo que se guarda o cómo se lee

| Cambio | Dato afectado | ¿Migración? |
|---|---|---|
| **Semáforo con mínimo de datos** | `sensei_checkin_FECHA`: `semaforo` admite un valor nuevo, «sin», para los dos grises. Cuál de los dos es se sabe contando los datos guardados. «Amarillo · faltan datos» se guarda como `amarillo`, sin valor nuevo. `SEMAFORO` no se toca. `sensacion` puede ir vacía. Se sube a sensei-data | **No reescribir; sí adaptar todos los lectores: 5.3.** Progreso recalcula todos los días, así que los verdes antiguos sin VFC, pulso o temperatura pasarán a «Faltan datos». Los amarillos por 1 o 2 datos fuera siguen amarillos |
| **Serie hecha solo si se marca** | `sensei_progress_FECHA` y `sensei_history`. Hoy basta con que haya repeticiones (1496, 2073) | **Regla por fecha.** Días anteriores al cambio: se respetan como están. Desde el cambio, manda `done`. Sin esa regla, abrir y guardar un día antiguo podría borrar series |
| **Esfuerzo vacío** | `rir` en ambos sitios. Pasa a «—» si no se toca | **No es posible limpiar lo antiguo.** El RIR del plan y el real son iguales. Conviene anotar la fecha del cambio y no mezclar periodos al analizar |
| **Repeticiones fijas sin esfuerzo** | `rir` a «—». El plan ya lo indica con «FIJO» en el texto | No. Es más seguro un campo propio en el plan |
| **Nada elegido en Nutrición** | `sensei_nutrition_history`: `items` solo lleva lo marcado | **No es posible limpiar lo antiguo.** Los «tal cual» sin tocar no se distinguen. El resumen ya sabe escribir «sin registrar» |
| **Kcal del cambio** | Mismo historial: `kcal_aprox` nuevo en cada sustitución. **Y `nutrition.json`:** campo aparte en cada alimento, por ejemplo `equivalentes_kcal`, con el texto del equivalente y su cifra. `equivalentes` sigue siendo la misma lista de textos | **No.** El formato actual no cambia: una app antigua ignora el campo nuevo. Lo que no se pueda estimar no se pone y sale «sin dato». Sustituciones antiguas: sin kcal propias, «sin dato». La media de semanas pasadas cambiará |
| **Motivo vacío** | `extras[].motivo`: vacío en vez de «otro» (3486) | No. Los «otro» antiguos son ambiguos y se quedan |
| **Proteína sin responder** | `proteinaPostEntreno`: vacío en vez de «no» (3495) | No. Los «no» antiguos son ambiguos. El resumen debe distinguir vacío de «no» |
| **Guardar con cada toque y anotar ayer** | Mismo historial | No. Ayer necesita calcular bien la fecha (1051) |
| **Control del viernes en Nutrición** | `peso` y `grasa` siguen en `sensei_checkin_FECHA` | No. Pero puede haber peso sin check-in: los lectores de 5.3 deben admitirlo |
| **RPE de 0 a 5** | `rpe` admite 0; hoy, de 1 a 5 | No. Ojo: 3830, 3831, 4167 y 4533 tratan el 0 como «sin dato» |
| **«Ninguna» distinto de «sin anotar»** | Afecta a `dolores`, en las carreras de `sensei_history`. **Campo nuevo: `molestiasEstado`**, con «ninguna», «si» o ausente. «Ninguna» **nunca se escribe en `dolores`**: la app cuenta como dolor cualquier texto de esa lista (3828) y la carrera dejaría de ser limpia | **No reescribir; se lee así.** `dolores` con texto = hubo molestias. `dolores` vacío y sin campo nuevo = sin anotar, porque no se sabe si respondiste. Consecuencia: carreras antiguas que hoy salen «Limpia» pasarán a «Faltan datos» |
| **Editar o apuntar carreras** | `sensei_history`: falta guardar los **minutos totales**. Hoy solo se usan para la carga y se pierden | No reescribir. En una carrera antigua con RPE, los minutos salen de carga ÷ RPE. Sin RPE, «sin dato» |
| **Carrera limpia (fase 1)** | `repeticiones`, `bloqueMin`, `fcMedia` y `terreno` ya existen. **Campos nuevos, vacíos por defecto:** RPE de la última ronda, banda sí o no, paradas sí o no, minutos caminando y molestias al día siguiente | **No reescribir.** Una carrera antigua queda en «Faltan datos» hasta completarla. Hay que cambiar el cálculo de `limpia` (3829-3831) y contar solo rondas enteras (5031) |
| **Carreras marcadas como no válidas** | `valida: false`, en las carreras de `progreso.json` (sensei-data). **Ya existe** y la app lo respeta (3830) | **No, y no se puede perder.** Con `valida: false`, **nunca es limpia**, aunque cumpla los siete criterios. Si no existe o es `true`, deciden los criterios: `true` no la hace limpia. Se conserva al mezclar con la carrera del móvil (3819-3824) y al editarla. No quita minutos ni carga |
| **Terreno con botones** | `terreno`, en `sensei_history`. Mismo campo: «Cinta», «Calle», «Otro» o vacío. Deja de rellenarse solo desde el plan (4405 y 4500) | **No reescribir; se lee con las reglas de 5.5** |
| **Calle, mantenimiento** | Ninguno nuevo: sale de `terreno` | No. Cambia el cálculo de `limpia` (3829-3831): en «Calle» u «Otro» no es ni limpia ni no limpia. Minutos y carga siguen contando |
| **Techos de la carrera limpia** | `metas.running` de `progreso.json`, en sensei-data: `fcMax` 138 y `rpeMax` 3 | No. Valores confirmados por Sensei |
| **Fase 2 de los 10 km** | Campo nuevo: km sin parar | No. Vacío hasta que haya dato |

### 5.3 Quién lee hoy el semáforo

He buscado `semaforo`, `computeSemaforo` y `loadCheckin` en `index.html`. Hoy casi todos hacen «si no es verde ni amarillo, es rojo». Con «sin» **dirían rojo**.

| Sitio | Líneas | Qué pasaría con «sin» | Qué hacer |
|---|---|---|---|
| **Portada, tarjeta de estado** | 2746-2754 | Título «Rojo · descanso» y anillo de rojo | Título según los datos, anillo vacío |
| **Cabecera de Rutinas** | 4318-4330 | «Check-in de hoy: Rojo — descanso», con punto gris | Texto propio |
| Punto de la tarjeta de inicio (`ciDotHome`) | 581, 4326 | Punto sin color | Dejarlo gris a propósito |
| **Ventana del check-in, al reabrirla** | 4287-4291 | «🔴 Luz roja…» | Texto propio |
| Ventana del check-in, al calcular | 2214-2219 | Caja sin color | Estilo gris |
| Últimos 7 días, en esa ventana | 4350 | Sin punto y sin palabra | Añadir la palabra |
| **Progreso › Cuerpo, calendario** | 4197-4201 | **La pantalla falla:** busca un color que no existe | Añadir «sin» y su leyenda |
| Progreso › Resumen, «Mañanas en verde» | 4070-4073 | Los días sin luz cuentan en el total | Contar solo días con luz y decir cuántos no la tienen |
| Cálculo para Progreso | 3796-3811 | Recalcula cada día; sin sensación pone «buena» (3803) | Quitar ese relleno |
| Colores | 318-320, 357-363, 436 | No hay regla para «sin» | Añadirla |
| Subida a sensei-data | 3027-3028, 3119-3120 | Sube `semaforo: "sin"` tal cual | Avisar a quien lo lea |

**Donde se calcula y se guarda:** `computeSemaforo` (2147-2175) y `calcCheckin` (2185-2221). La ventana marca «Buena» de antemano (820-821, 4284 y 4295): hay que dejarla vacía.

**Lector nuevo:** «Empezar carrera» (4453) no mira el semáforo. Tampoco «Empezar sesión», en la portada (2768). La regla de correr solo en verde se añade ahí.

**No tocar:** el punto de Nutrición (3167-3173) usa la clase `verde`, pero solo indica que hay registro.

**Ya falla hoy:** el punto de «Últimos 7 días» no tiene color para ningún valor. La regla de color solo vale dentro de la cabecera (318-320).

### 5.4 Nutrición a sensei-data

Hoy no se sube: `buildDayLog` (3011-3030) solo envía fuerza, running y check-in. Decidido: se sube.

- **Agrupada.** Cada toque se guarda en el móvil y marca el día como pendiente. Propuesta: subir una vez al salir de la app y, si falla, al volver a abrirla. Nunca con cada toque.
- **Solo desde el cambio.** Se guarda la fecha de inicio. «Subir todo mi historial» (3115) tampoco enviará comidas anteriores.
- **Respaldo.** El texto para Itamae se queda como está.
- **Vacíos.** Lo no anotado se sube como no anotado, nunca como «tal cual».

### 5.5 Terreno: cómo se leen los textos antiguos

Se compara sin distinguir mayúsculas y por palabras enteras. El texto guardado no se reescribe; solo cambia si Fernando toca un botón y guarda.

| Texto antiguo | Se lee como | Ejemplos |
|---|---|---|
| Contiene la palabra «cinta» | Cinta | «Cinta», «En cinta», «Gimnasio, cinta», «Cinta 1 %» |
| Contiene «calle» o «asfalto» | Calle | «Calle», «Por la calle», «Asfalto» |
| Es solo «otro» | Otro | «Otro» |
| Nombra cinta y calle a la vez | Falta el dato | «Cinta y calle» |
| Contiene «no» o «sin» | Falta el dato | «Sin cinta». También «Cinta sin inclinación»: prefiero preguntar a suponer |
| Cualquier otro | Falta el dato | «Parque», «Pista», «Monte» |
| Vacío | Falta el dato | — |

- **Lo no reconocido se enseña:** «Falta el dato. Pusiste «Parque»». Fernando elige si lo sabe.
- **Un «Cinta» antiguo pudo ponerlo la app.** Hoy lo rellena desde el plan (4405 y 4500) y no se distingue de uno escrito a mano. Por sí solo no cierra la fase: a esas carreras les faltan los campos nuevos.

---

## 6. Orden recomendado

**Lo que entra en `main` llega solo al móvil de Fernando.** La app de Android abre la web publicada (`android-app/capacitor.config.json:6`) y `sw.js` trae siempre la última versión (54-71). Por eso la versión de pruebas va antes de publicar nada, también antes de un cambio de color.

De menor a mayor riesgo. Cada fase, en su publicación: **primero en la versión de pruebas y, si se da por buena, en `main`**. Antes de cada paso a `main`, guardar una copia del historial.

| Fase | Qué | Riesgo | Se da por buena si |
|---|---|---|---|
| **0a** | Abrir el prototipo en el móvil y en el gimnasio | Ninguno | Funciona y se lee |
| **0b** | **Versión de pruebas aislada (6.1).** Se monta sin pasar por `main` | Bajo | Está al lado de la real, con su rótulo, y anotar en ella no cambia nada en la real ni en sensei-data |
| **1** | Solo aspecto (3) | Bajo | Una sesión completa guarda lo mismo que antes |
| **2** | Navegación (4): barra fija y orden de «Empezar sesión» | Bajo | Se llega a todo lo de antes, también a Ajustes |
| **3** | **Restauración que sustituye (6.1)** | Medio | En pruebas: la copia restaurada es idéntica a la original, el archivo previo está en Descargas y con una sesión en marcha no deja restaurar |
| **4** | Funcionamiento sin cambiar el formato (5.1) | Bajo-medio | Orden y descanso correctos en una semana real |
| **5** | Semáforo y sus lectores (5.3), correr solo en verde, motivo, proteína y `molestiasEstado` | Medio | El historial antiguo se abre y nada sale verde sin el mínimo |
| **6** | Nutrición: sin elegir, kcal del cambio y ayer. Antes, el campo de kcal de Itamae | Medio | El total cuadra a mano dos días |
| **7** | Running: editar, minutos, RPE 0, terreno con botones, calle como mantenimiento y carrera limpia | Medio | La carga coincide antes y después. Una carrera sin pulso da «Faltan datos». Una en la calle no sale en rojo. Ninguna con `valida: false` sale limpia, tampoco tras editarla |
| **8** | Fuerza: serie hecha solo si se marca y esfuerzo vacío | **Alto** | Una copia de días antiguos se abre y se guarda sin perder series |
| **9** | Subir Nutrición (5.4) y fase 2 de los 10 km, por separado | Medio | Un día con veinte toques hace una subida, no veinte |

**La fase 1 no empieza sin la 0b.** **Las fases 5 a 9 no empiezan sin la 3:** todas tocan datos.

La fase 8 va casi al final porque toca el historial de fuerza, el más valioso. Es también la que más se acerca a tu regla de oro: si te urge, puede ir tras la 5, pero nunca junto con otra.

**Quien lea sensei-data** debe saber antes de las fases 5, 7, 8 y 9 que llegarán `semaforo: "sin"`, los campos nuevos de carrera, RIR «—» y las comidas.

### 6.1 Red de seguridad

**Por qué hace falta.** Guardar una copia hoy no permite volver atrás. Al importarla (2378-2412):
- Check-ins, progreso, orden y Nutrición solo se recuperan si no existen ya en el móvil.
- En el historial de fuerza y running, la copia sí reemplaza el mismo ejercicio del mismo día. Lo que se añadió después se queda.
- Resultado: tras un cambio que estropee datos, importar deja una mezcla.

**Restauración que sustituye (fase 3).** Nueva opción, junto a la de importar:
1. **No se restaura con una sesión en marcha.** Cuenta la de fuerza, abierta o en pausa, y la carrera. Sale «Termina primero la sesión o la carrera.» y no se toca nada.
2. Comprueba la copia entera antes de tocar nada.
3. **Guarda sola una copia de lo que hay ahora, como archivo fuera de la app**, en Descargas. No basta con dejarla en los datos de la app: se perdería con ellos. Sin archivo, no sigue.
4. Enseña qué se va a perder y pide confirmación. En la web no hay forma de saber si la descarga terminó, así que aquí pregunta también si el archivo está en Descargas. En Android, `guardarArchivo` avisa si falla (2351).
5. Borra los datos `sensei_` que entran en las copias y escribe los de la copia. Si algo falla, vuelve a lo anterior.
6. No toca claves ni conexiones (`senseicfg_`) ni las fotos de los avatares, que no van en la copia.
7. Descarta los días pendientes de subir de la copia (`sensei_sync_pending`). No sube nada a sensei-data sin preguntar.

**Versión de pruebas aislada (fase 0b, antes de la 1).**
- **Fuera de `main`.** Con otro repositorio o en otro servicio. Si se montara desde `main`, llegaría al móvil de Fernando.
- **Otra dirección web, no otra carpeta.** Dos carpetas del mismo dominio de GitHub Pages comparten los datos guardados. Además, el `sw.js` de una borra la caché de la otra (24-27).
- **En Android, otro identificador de app**, para que se instale al lado de la real.
- **Sin clave de sensei-data**, o apuntando a un repositorio de pruebas. Si no, subiría días de prueba encima de los reales.
- **Con una copia real cargada**, para probar con historial de verdad. No hace falta esperar a la fase 3: en una app vacía, importar como hoy no mezcla nada.
- **Con un rótulo fijo de «Pruebas»**, para no entrenar en ella por error.

---

## 7. Final de sesión y pantalla resumen

> El apartado 8 corrige partes de este: estados frente al plan, kilos totales, `tipoSemana` y dudas. Donde no coincidan, vale el 8.

Encargo del 31 de diciembre. «Hecho» es hecho en el prototipo, con datos inventados. **Sin ejecutar:** el entorno pedía un permiso para lanzar Node que no tuve, y no hay navegador. Lo he revisado leyéndolo.

Para verlo: Ajustes › Estados del prototipo › «Final de sesión y resumen».

### 7.1 Punto por punto

| Punto | Estado | Detalle |
|---|---|---|
| **1. Aviso antes de la última serie** | Hecho | En la serie, en el descanso previo, en Rutinas y por voz |
| Al marcarla, sin descanso | Hecho | Pide el RIR y pasa al resumen. Un toque en el RIR ya avanza |
| Voz y vibración | Hecho | Al llegar al resumen. Dependen del navegador y de los interruptores de Ajustes |
| «Última» es la última pendiente | Hecho | En el ejemplo queda una serie de jalón, tercero de la lista |
| «Te quedan 2 series de…» | Hecho | «Volver» y «Finalizar así» |
| Pausar no enseña el resumen | Hecho | En el prototipo ya era así. **En la app actual sí lo enseña** (2049 y 2031-2060) |
| **2a. Titular** | Hecho | Cuenta ejercicios con todas sus series |
| 2b. Cuatro cifras | Hecho | La duración sale «Sin dato» si no consta el inicio |
| 2c. Lo mejor del día | Hecho | Récord; si no hay, la primera mejora; si tampoco, nada |
| 2d. Tabla por ejercicio | Hecho | Hoy y última vez a la vista; el resto, al tocar |
| 2e. Molestias | Hecho | Se pueden marcar varias zonas. «Otra» no deja escribir cuál |
| 2f. Botones | Hecho | Fijos abajo |
| **3. Cómo se compara** | Hecho | Tabla completa en `02`, paso 6 bis |
| **4. Tono** | Hecho | Seis estados con icono y palabra, ninguno en rojo |
| **5. Regla de oro** | Hecho | El RIR del plan solo sale como «Plan». El RIR antiguo del ejemplo sale «sin dato» |
| **6. Los cinco estados** | Hecho | Y tres más: antes de la última serie, quedan series, y consolidación sin récord |
| **7. Diseño** | Hecho en parte | Color C y botones de 48 px o más. **Lo de los 5 segundos no se ha comprobado:** hay que verlo en el gimnasio |

**No hecho**
- **Probarlo**, tampoco en un móvil.
- **Llevarlo a la app.** Fuera del encargo.
- **Comparar con tu historial real.** No está en esta copia. Las sesiones de hace 6 meses y 1 año son inventadas.

### 7.2 Lo que he interpretado

- **Saltar un ejercicio también lo deja sin hacer.** Por eso al final pregunta por él.
- **Menos kilos con las mismas repeticiones o menos:** «Por debajo». Menos kilos y más repeticiones: «No comparable». El encargo no lo decía.
- **En descarga hay menos series**, así que saldría «No comparable». Ahora se mira primero el plan: 8.2.
- **Récord:** solo contra sesiones con el mismo número de series y con al menos dos anteriores. Sin rehabilitación ni repeticiones fijas.
- **Rest-pause:** «7+2» cuenta como 9 repeticiones, como ya hace Progreso (3778).
- **RIR medio del plan:** solo sobre las series en las que marcaste el tuyo.

### 7.3 Solo aspecto

Tarjetas, iconos de estado, botones fijos y colores de la pantalla. Por sí solo no se puede publicar: casi todo lo que enseña depende de 7.4.

### 7.4 Cambia datos o funcionamiento

| Cambio | Dato afectado | ¿Migración? |
|---|---|---|
| Última serie sin descanso | Ninguno. Hoy `toggleDone` lo arranca siempre (1551-1571) | No |
| Pausar sin resumen | Ninguno. `leaveSession` llama a `saveSession`, que guarda y abre la ventana: hay que separar las dos cosas | No |
| **Duración** | `sensei_session_FECHA`: hoy guarda estado, hora del último cambio y recuento. **Faltan el inicio y las pausas.** `setSessionState` reescribe el objeto entero (1985): debe conservarlos | No. Sesiones antiguas, «Sin dato» |
| **Molestias de fuerza** | `sensei_session_FECHA`: `molestiasEstado` («ninguna», «si» o ausente) y `molestias`, lista de zona y dolor. El dolor puede ir vacío. Para subirlas hay que ampliar `buildDayLog` (3011) | No. Ausente = sin anotar |
| **RIR real** | `rir` en `sensei_history`. Hasta la fase 8 no se distingue del que puso el plan | **No es posible limpiar lo antiguo.** Antes de la fecha del cambio, «RIR sin dato» |
| **Mismo ejercicio** | `sensei_history` busca por nombre exacto (1168). Si cambia el nombre, sale «Primera vez» | No reescribir. Buscar por el identificador y los alias de `exercises.json`, como hace Progreso (3839) |
| **Tipo de semana y repeticiones previstas** | Sustituidos por `tipoCarga`, `repsMin` y `repsMax`: 8.4 | No |

**Las series antiguas también tienen un límite:** una con repeticiones escritas contaba como hecha aunque no se marcara (5.2). La «última vez» puede arrastrar ese error.

### 7.5 Cuándo publicarlo

| Parte | Cuándo |
|---|---|
| Aviso de última serie, sin descanso, «Te quedan…» y pausar sin resumen | Fase 4: no cambian el formato |
| Guardar inicio, pausas y molestias | Fase 5, cuanto antes: lo que no se guarde no se recupera |
| Pantalla resumen con comparación y RIR | Después de la fase 8, cuando el RIR sea real |

### 7.6 Dudas

1. **Tipo de semana y repeticiones previstas.** Respondida: campos nuevos en el plan (8.1).
2. **Subir kilos en consolidación o descarga.** Respondida: «Por encima del plan» (8.2).
3. **Kilos en los ejercicios a una mano.** Respondida: `kgPor` (8.1), con los tres ejercicios que faltaban ya confirmados (9.1).

---

## 8. Respuestas de Sensei

> El apartado 9 corrige partes de este: reglas b y d, `kgPor` y kilos vacíos. Donde no coincidan, vale el 9.

Encargo del 31 de diciembre, sobre las dudas de 7.6. «Hecho» es hecho en el prototipo, con datos inventados, y en los documentos.

**Sin ejecutar.** Comprobar la sintaxis con Node pedía un permiso que no tuve, y no hay navegador. Los resultados que doy salen de seguir el código a mano.

Para verlo: Ajustes › Estados del prototipo › «Final de sesión y resumen», de «Descarga, más kilos» a «Carga fija, más kilos».

### 8.1 Punto por punto

| Punto | Estado | Detalle |
|---|---|---|
| **1. `tipoCarga` en cada día** | Hecho | Cuatro valores. Sin él, comparación normal. Sustituye a `tipoSemana` |
| `repsMin` y `repsMax` en cada serie | Hecho | Si faltan, regla anterior |
| `cargaFija` en cada ejercicio | Hecho | Aviso en Sesión y Rutinas. En el ejemplo, extensión de cuádriceps |
| Kilos y RIR previstos, del plan original | Hecho | El prototipo ya los tiene separados. Para la app, 8.4 |
| RIR «-» = sin RIR | Hecho | No se pregunta ni se compara |
| `reps` sigue vacío | Hecho en documento | Nunca se rellena con el objetivo: la app daría la serie por hecha (1496) |
| Rellenar los campos en el plan real | No hecho | Los rellena Sensei. Están en sensei-data, fuera de esta carpeta |
| **2. «Por encima del plan»** | Hecho | Reglas a, b, c y d en ese orden. Tabla en `02`, paso 6 bis |
| Neutro, con lo hecho y lo previsto a la vista | Hecho | Gris, icono propio |
| No compite por récord ni por «Lo mejor del día» | Hecho | |
| «RIR 2 · plan 3» | Hecho | |
| **3. `kgPor`** | Hecho | Laterales y curl martillo, lado. Curl femoral de pie, total |
| «Falta confirmar cómo se anota» | Hecho | Bajo el total y en el texto copiado. Dónde se ve ahora, en 9.1 |
| Remo convergente y press inclinado en máquina | Confirmados | «Total», según Fernando. No están en el ejemplo |
| Campo en `exercises.json` | No hecho | Lo rellena Sensei. El archivo no está en esta copia |
| **4. Lastre de 50 kg o más = sin lastre** | Hecho | Se corrige al leer. Lo guardado no cambia |
| Pregunta «¿Es lastre o tu peso?» | Hecho | Sale al marcar o corregir la serie, antes de guardar. No mientras escribe |
| **5. Los cuatro ejemplos** | Hecho | Y uno más, con carga fija |

**Lo que debe salir en cada ejemplo**

| Estado del prototipo | Ejercicio | Resultado |
|---|---|---|
| Descarga, más kilos | Remo: 95 kg, plan 90 | Por encima del plan |
| Consolidación, más reps con su RIR | Jalón: 38 repeticiones, plan de 30 a 36; RIR 2-1-1, plan 1 | Según el plan |
| Vuelta, más reps y RIR bajo | Remo: 38 repeticiones, plan de 30 a 36; RIR 2-2-1, plan 3 | Por encima del plan |
| Dominadas con 89 en el historial | 34 repeticiones hoy, 32 la última vez | Mejora, +2 repeticiones. Los 89 kg no cuentan |
| Carga fija, más kilos | Curl martillo: 16 kg, plan 14, día normal | Por encima del plan |

### 8.2 Lo que he interpretado

- **Los kilos y las series se miran aunque falten `repsMin` y `repsMax`**, porque el plan ya los trae. Lo que se queda con la regla anterior son las repeticiones.
- **«Según el plan» tampoco compite por «Lo mejor del día».** Si no, el estado diría una cosa y el titular otra.
- **«RIR 2 · plan 3» sale en cuanto una serie queda por debajo**, y enseña la más baja. Con la media, una serie dura quedaría escondida. Sale en los días de consolidación, descarga y vuelta, sea cual sea el estado.
- **Con un rango, la casilla propone el mínimo.** Proponer el máximo empujaría a llegar a él.
- **Si responde «Es lastre», se guarda una marca.** Sin ella, la regla de los 50 kg lo borraría de los cálculos.
- **Los avisos dicen «Sesión de…»**, no «Semana de…», porque el campo va en el día.

### 8.3 Solo aspecto

Icono y color de «Por encima del plan», y dónde van las líneas nuevas. No se puede publicar solo: depende de 8.4.

### 8.4 Cambia datos o funcionamiento

| Cambio | Dato afectado | ¿Migración? |
|---|---|---|
| **`tipoCarga`** | Campo nuevo en cada día del plan. `applyCloudPlan` (2955-2959) copia los días enteros, así que llega sin tocar esa función | No. Ausente = normal |
| **`repsMin`, `repsMax`** | Campos nuevos en cada serie. Enteros. `reps` sigue vacío | No. Ausentes = regla anterior |
| **`cargaFija`** | Campo nuevo en cada ejercicio del plan | No. Ausente = no es fija |
| **Leer lo previsto** | `kg` y `rir` de cada serie, en `weekDataGlobal.overrides`. Ahí siguen intactos: lo guardado se mezcla sobre una copia (1352-1373). No leerlos de esa copia ni de las casillas | No |
| **`kgPor`** | Campo nuevo en `exercises.json`, «total» o «lado». La app ya descarga y guarda ese archivo (2971-2974). El ejercicio del plan se busca ahí por nombre y alias (3839) | No. Ausente en uno con kilos = una vez y aviso |
| **Saber cuál es unilateral o con mancuernas** | Ya no hace falta: el aviso depende solo de que haya kilos y falte `kgPor` (9.1) | No |
| **Lastre de 50 kg o más** | `kg` en `sensei_history`, solo dominadas y fondos. Hay que corregirlo en cada lector: 1182-1202 (volumen y mejor serie), 1205-1229 (comparación por serie), 2888 (objetivos) y 3871 (Progreso) | **No reescribir.** Se corrige al leer |
| **Límite que ya existía** | Progreso ya descarta 60 kg o más, solo en fondos (3871). Pasa a 50, para que haya una sola regla | No |
| **Pregunta del lastre** | Marca nueva y opcional en la serie, por ejemplo `lastreOk`. `logStrengthHistory` (2063) monta la serie desde la pantalla y hoy la perdería | No. Ausente = se aplica la regla de los 50 kg |

### 8.5 Cuándo publicarlo

| Parte | Cuándo |
|---|---|
| Sensei rellena los campos del plan y `kgPor` | Cuando quiera: en lo que he leído, la app actual no usa esos campos |
| Leer el lastre de 50 kg o más como «sin lastre» | Fase 4: no cambia lo guardado |
| Pregunta del lastre | Fase 8, con las series de fuerza |
| Estados frente al plan y kilos totales | Con la pantalla resumen, después de la fase 8 |

### 8.6 Dudas

Las tres, cerradas:

1. **¿Menos kilos que el plan, pero más repeticiones que `repsMax`?** La regla b exige todas las series y todos los kilos. Si no, se compara con la última vez.
2. **¿Repetir la última vez sin llegar al plan?** «Igual», con «El plan pedía 34; hiciste 32».
3. **¿Cómo se anotan remo unilateral, remo convergente y press inclinado?** «Total» en los tres, confirmado por Fernando. El press inclinado es en máquina.

---

## 9. Últimos seis retoques

Encargo del 31 de diciembre. «Hecho» es hecho en el prototipo, con datos inventados, y en los documentos.

**Sin ejecutar.** No tuve permiso para lanzar Node ni un navegador. Los resultados salen de seguir el código a mano. Falta abrirlo a 360 px, sobre todo por el punto 6.

### 9.1 Punto por punto

| # | Punto | Estado | Detalle |
|---|---|---|---|
| 1 | Regla b | Hecho | Pide todas las series y todos los kilos. Con menos kilos, compara con la última vez y enseña «Hecho» y «Plan» |
| 2 | Repetir sin llegar | Hecho | «Igual», con «El plan pedía 34; hiciste 32». «Según el plan» solo si el plan no trae repeticiones y además hizo series y kilos |
| 3 | Descarga y vuelta, nunca «Mejora» | Hecho | «Por debajo», en gris, con las repeticiones, los kilos o las series que faltaron |
| 4 | Kilos vacíos en el plan | Hecho | En peso corporal son 0. El plan de ejemplo ya los trae vacíos, como el real |
| 5 | `kgPor` | Hecho | Regla única: con kilos y sin `kgPor`, cuenta una vez y avisa. Remo en «total», sin aviso. Laterales en «lado», a 10 kg. Todos los ejercicios de ejemplo con carga lo llevan |
| 5 | Press inclinado en máquina | Hecho | Solo aparecía en estos documentos |
| 5 | Un ejemplo sin `kgPor` | Hecho | Jalón agarre ancho, solo en «Falta confirmar cómo se anota» |
| 6 | Barra fija del resumen | Hecho | La pantalla tenía un relleno de 24 px debajo de la barra. Quitado. El margen para los gestos del móvil queda dentro de la barra |

**Lo que debe salir en cada ejemplo.** Ajustes › Estados del prototipo › «Final de sesión y resumen», los cinco últimos y uno anterior.

| Estado del prototipo | Ejercicio | Resultado |
|---|---|---|
| Consolidación, menos kilos y más reps | Remo: 80 × 15, plan 90 × 10 a 12, última vez 90 × 10 | No comparable, con «Hecho» y «Plan» |
| El mismo | Jalón: 80 × 15, mismo plan, última vez 80 × 10 | Mejora, con «Hecho» y «Plan» |
| Consolidación, 2 series de 3 | Jalón: 70 × 20-20, plan 3 series de 10 a 12 | No comparable. Antes, «Por encima del plan» |
| Descarga, sin llegar al plan | Jalón: 27 repeticiones, última vez 25 | Por debajo de lo previsto: 27 de 30 repeticiones |
| El mismo | Remo: 85 kg, plan 90, última vez 85 | Por debajo de lo previsto: 85 de 90 kg |
| Dominadas, lastre añadido | 5 kg, con los kilos del plan vacíos | Por encima del plan |
| Falta confirmar cómo se anota | Jalón, sin `kgPor` | El aviso, bajo los kilos movidos |
| Consolidación, sin récord | Dominadas: 32, plan 34, última vez 32 | Igual, «El plan pedía 34; hiciste 32» |

### 9.2 Lo que he interpretado

- **Si faltaron series, también se dice:** «2 de 3 series». Si faltó más de una cosa, salen todas.
- **«Por debajo de lo previsto» sale también cuando ya era «Por debajo»** frente a la última vez, en descarga y vuelta.
- **«Hecho» y «Plan» salen siempre que falten kilos**, no solo si además hay más repeticiones.
- **Descarga y vuelta sin repeticiones en el plan:** si hizo las series y los kilos y supera la última vez, «Según el plan». No faltó nada, así que «Por debajo» no sería verdad.
- **En descarga y vuelta no sale «Lo mejor del día».** Un récord ahí diría «Mejora» con otras palabras.

### 9.3 Solo aspecto

La barra fija del resumen (punto 6). No depende de ningún dato.

### 9.4 Cambia datos o funcionamiento

| Cambio | Dato afectado | ¿Migración? |
|---|---|---|
| **Reglas b, d y descarga y vuelta** (1, 2 y 3) | Ninguno nuevo: usa `tipoCarga`, `repsMin`, `repsMax` y los kilos del plan. Solo cambia cómo se calcula el estado | No: el estado no se guarda |
| **Kilos vacíos** (4) | `kg` de cada serie del plan (en `week.json`, `""`). Se lee como 0 solo en peso corporal. La app ya sabe cuáles son: `pesoCorporal`, del catálogo (`index.html:3845`) | No. No se escribe el 0 en el plan |
| **Kilos vacíos en el historial** | `sensei_history`, en peso corporal. **El prototipo guarda 0; la app puede guardar vacío.** Al comparar hay que leerlos igual, o saldrá «No comparable» por falta de kilos | No reescribir. Se lee como 0 |
| **`kgPor`** (5) | El campo de 8.4, ahora en todos los ejercicios con carga, también dominadas y fondos por si llevan lastre. No hace falta campo de mancuernas | No. Ausente y con kilos = una vez y aviso |

**Cuándo:** todo va con la pantalla resumen, después de la fase 8 (8.5). Sensei puede rellenar `kgPor` cuando quiera.

### 9.5 Dudas

Ninguna abierta.
