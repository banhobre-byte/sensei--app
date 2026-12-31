# 02 · Flujo de usuario

La app la usa solo Fernando. No hay bienvenida: abre directamente en Hoy.

## 1. Qué se rompe en el flujo actual

| # | Problema | Dónde (`index.html`) |
|---|---|---|
| 1 | Para cambiar de sección hay que volver al menú | 601, 637, 653 |
| 2 | Ajustes solo existe en Rutinas, tras un icono de 30 px | 603 |
| 3 | En sesión hay hasta 7 botones bajo la serie | 2557-2591 |
| 4 | El final es un texto para copiar, y pausar enseña el mismo resumen | 2031-2060 |
| 5 | Nutrición no deja anotar ayer | 1051-1057 |
| 6 | Tras «Subir», otro ejercicio queda bajo el dedo: el segundo toque deshace el primero | 1324-1337 |

### Datos que la app rellena sola

Choca con la regla de oro: si falta un dato, se deja vacío.

| Qué pasa | Línea |
|---|---|
| Un check-in vacío sale verde. Un registro sin sensación se lee como «buena» | 2172, 3803, 4284 |
| Una serie con repeticiones escritas aparece hecha y se guarda, aunque no la marques | 1496, 2073 |
| El modo sesión propone las repeticiones de la última vez, no las del plan | 2554 |
| El RIR del plan se guarda como RIR real | 1504-1509 |
| Nutrición da por elegido «tal cual» y, al cambiar, la primera alternativa | 3353, 3389 |
| Un alimento sustituido suma las kcal del original | 3255 |
| Motivo sin tocar se guarda como «Otro» | 3486 |
| Proteína sin responder se guarda como «No» | 3495 |
| Calzado y terreno de la carrera salen rellenos | 4500-4501 |

## 2. Flujo propuesto

```
Barra fija:  Hoy · Rutinas · Nutrición · Progreso · Ajustes

Hoy → Sesión ⇄ Descanso (+ esfuerzo) → última serie → esfuerzo → Resumen → Hoy
Rutinas → ordenar · marcar en lista · apuntar un día pasado · otra semana
Hoy o Rutinas → Running → Datos de la carrera
```

### Paso 1 · Abrir

- **Ve:** el día, la semana, cómo está, la sesión y su botón.
- **Hace:** un toque en su estado, si quiere.
- **Se iría si:** la app sacara conclusiones que él no ha dado.

### Paso 2 · Semáforo: medido no es lo mismo que sentido

Todas las combinaciones. `{n}` es cuántos datos medidos hay, de cinco.

| Datos medidos | Sin responder | Bien | Regular | Mal |
|---|---|---|---|---|
| **Ninguno** | Sin luz: «¿Cómo estás hoy?» | Gris, persona: «Solo sensación, sin semáforo» | Amarillo: «Amarillo por sensación · 0 de 5 datos» | Rojo: «Rojo por sensación · 0 de 5 datos» |
| **Sin el mínimo, en rango** | Gris, triángulo: «Faltan datos» | Gris, triángulo: «Faltan datos» | Amarillo: «Amarillo por sensación · {n} de 5 datos» | Rojo: «Rojo por sensación · {n} de 5 datos» |
| **Sin el mínimo, 1-2 fuera** | Amarillo: «Amarillo · faltan datos · {n} de 5» | Amarillo: «Amarillo · faltan datos · {n} de 5» | Amarillo: «Amarillo · faltan datos · {n} de 5» | Rojo: «Rojo por sensación · {n} de 5 datos» |
| **Con el mínimo, en rango** | Verde: «Verde: entrena normal» | Verde: «Verde: entrena normal» | Amarillo: «Amarillo por sensación · {n} de 5 datos» | Rojo: «Rojo por sensación · {n} de 5 datos» |
| **Con el mínimo, 1-2 fuera** | Amarillo: «Amarillo: no subas cargas» | Amarillo: «Amarillo: no subas cargas» | Amarillo: «Amarillo: no subas cargas» | Rojo: «Rojo por sensación · {n} de 5 datos» |
| **3 o más fuera, con o sin el mínimo** | Rojo: «Rojo: mejor descansa» | Rojo: «Rojo: mejor descansa» | Rojo: «Rojo: mejor descansa» | Rojo: «Rojo: mejor descansa» |

- Medidos son cinco: sueño, pulso, VFC, temperatura y TSB. Siempre se dice cuántos hay.
- **Los umbrales de la maqueta son de ejemplo.** En la app se quedan los actuales: no se toca `SEMAFORO` (`index.html:2145`).
- **Mínimo: VFC, pulso en reposo y temperatura, los tres.** Son las señales del cuerpo esa mañana. El TSB sale del entrenamiento y el sueño es solo una parte: suman, pero no sustituyen.
- **El verde solo sale con el mínimo.** «Bien» más un TSB en rango dice «Faltan datos».
- **«Mal» y «Regular» mandan sobre lo que falte.** Con datos, el título sigue diciendo «por sensación» y cuántos hay, salvo que lo medido ya dé esa luz.
- **Lo que falta no puede mejorar lo medido.** Aunque falte el mínimo, tres fuera es rojo y uno o dos, amarillo. Debajo salen el motivo y qué falta: «Sueño corto. Faltan VFC, pulso en reposo y temperatura.»
- **Gris solo si lo medido está en rango y falta el mínimo**, o si solo hay «Bien».
- Sin sensación, sale la luz que toque y «Sensación: sin anotar».
- **Consecuencia que debes conocer:** la VFC y la temperatura no llegan por intervals.icu (`index.html:2231`). Hay que escribirlas a mano. El día que no lo hagas, no habrá verde.

### Paso 3 · Ordenar los ejercicios

Tres botones con palabra en cada ejercicio de Rutinas: **Subir · Bajar · Hacer ahora**.

**Por qué toque y no arrastrar.** Con sudor, la pantalla pierde el dedo o detecta toques de más. Si pasa a mitad de un arrastre, el ejercicio cae donde no era. Además, el arrastre compite con el desplazamiento de la lista. Un toque corto falla menos y se repite sin mirar.

| Caso | Ahora | Propuesta |
|---|---|---|
| Mover un puesto | 1 toque | 1 toque |
| Mover tres puestos | 3 toques, buscando el botón cada vez | 3 toques en el mismo sitio |
| Traer el último al siguiente turno | Hasta 5 toques | 1: «Hacer ahora» |
| Ordenar dentro de la sesión | No se puede | Lista de ejercicios, con flechas |

Dos toques seguidos **en el mismo sitio de la pantalla**, en menos de 1,2 segundos, mueven el mismo ejercicio aunque ya no esté bajo el dedo. Mismo sitio es a 24 px o menos y sin desplazar la lista. Si el segundo toque cae en otro ejercicio, se mueve ese, por rápido que sea. En Rutinas, el movido se rodea en azul. «Hacer ahora» lo pone delante del primer pendiente; no toca lo ya hecho.

### Paso 4 · La serie

- **Ve:** nota del ejercicio (objetivo, tempo, «si molesta, para»), los kilos y repeticiones **del plan**, y «Hecha: 100 kg × 12».
- **Hace:** corrige si hizo otra cosa y pulsa. Hasta entonces no hay nada hecho.
- **Por segundos:** «Empezar cronómetro» → «Parar» → «Hecha: 27 s», con lo medido. También puede escribirlo.
- **Si el plan da un rango** («3 series de 10 a 12»), la casilla propone el mínimo.
- **Lastre de 50 kg o más en dominadas o fondos:** antes de guardar pregunta «¿Es lastre o tu peso?». «Es mi peso» guarda la serie sin lastre. Si cierra sin responder, no se guarda nada.
- **Se iría si:** guardara algo que no hizo. Toda serie marcada se corrige tocándola.

### Paso 5 · Descanso

De arriba abajo: crono, mandos, serie hecha, esfuerzo y siguiente objetivo.

- **Esfuerzo:** cinco botones de 56 px, de RIR 0 a RIR 4, **debajo** del crono. Un toque. Otro toque en el mismo lo quita. Si no toca, queda vacío.
- **Nunca** se pregunta en repeticiones fijas ni en ejercicios por segundos.
- **Siguiente serie:** en grande, el objetivo del plan. Debajo, en 12 px, «Última vez hiciste 10». Si el plan no marca repeticiones, lo dice; no pone las de la última vez.

**Doble toque.** Dos protecciones:
1. **Posición.** «Hecha» está abajo del todo. «Empezar ya» está arriba, junto al crono y con otro aspecto. Donde estaba «Hecha» queda la tarjeta del objetivo, que no se pulsa.
2. **Tiempo.** Durante 700 ms tras cambiar de pantalla no se acepta ningún toque.

La posición es la principal, porque se entiende. El tiempo cubre móviles pequeños, donde la posición puede variar. Descarté pedir confirmación: añade un toque cada vez que quieras saltar un descanso.

La primera vez aparece además la pregunta del aviso, al final de la pantalla. Ahí solo protegen los 700 ms.

### Paso 6 · Última serie y cierre

**«Última» es la única serie pendiente**, esté donde esté en la lista. Un ejercicio saltado no está pendiente.

1. **Antes de hacerla:** «Última serie de la sesión», en el descanso, en la serie y en Rutinas. La voz lo dice al acabar el descanso.
2. **Pulsa «Hecha».** No arranca el descanso. Las series ya están guardadas.
3. **«¿Cuántas te quedaban?»** Un toque responde y pasa al resumen. También puede «Seguir sin responder».
4. **Resumen**, con voz («Sesión completa») y vibración.

Si la última es de repeticiones fijas o por segundos, no se pregunta el esfuerzo.

| Situación | Qué pasa |
|---|---|
| Finaliza y quedan series | «Te quedan 2 series de elevación de talones» · «Volver» · «Finalizar así» |
| Quedan series de varios ejercicios | «Te quedan 5 series» y la lista |
| Hizo todo menos un ejercicio que saltó | La misma pregunta, con «Lo saltaste.» |
| «Volver» | A donde estaba. Si ese ejercicio ya está hecho o saltado, al primero al que le faltan series |
| «Finalizar así» | Esfuerzo de la última serie hecha, si falta, y resumen de sesión parcial |
| «Pausar» | Vuelve a Hoy. **Nunca enseña el resumen** |

### Paso 6 bis · Cómo se compara

Cada ejercicio, con la última sesión en que hizo **ese mismo ejercicio**. Nunca con otro.

| Hoy frente a la última vez | Estado |
|---|---|
| Más kilos y las mismas repeticiones o más | Mejora |
| Mismos kilos y más repeticiones | Mejora |
| Mismos kilos y mismas repeticiones | Igual |
| Mismos kilos y menos repeticiones | Por debajo |
| Menos kilos y las mismas repeticiones o menos | Por debajo |
| Más kilos y menos repeticiones, o al revés | No comparable |
| Distinto número de series | No comparable |
| Unas series con más kilos y otras con menos | No comparable |
| Faltan los kilos en una de las dos | No comparable |
| No hay sesión anterior | Primera vez |

Esta tabla vale para los días normales y para los que no traen `tipoCarga`. La app no lo deduce del texto ni de la fecha.

**En consolidación, descarga y vuelta manda el plan.** Se mira por este orden y se para en lo primero que se cumpla:

| Orden | Hoy frente al plan | Estado |
|---|---|---|
| a | Más kilos en alguna serie, o más series | Por encima del plan |
| b | Hizo todas las series y todos los kilos, y más repeticiones en total que la suma de `repsMax` | Por encima del plan |
| b, excepción | Lo mismo, pero todas las series tienen RIR real y ninguno es menor que el previsto | Según el plan |
| c | Hizo las series y los kilos, y llegó a la suma de `repsMin` | Según el plan. Solo en consolidación, si mejora la última vez, «Mejora» |
| d | El plan no trae repeticiones, pero hizo las series y los kilos | La tabla de arriba, y «Igual» pasa a «Según el plan». En descarga y vuelta, «Mejora» también |
| e | No llegó a las series, a los kilos o a las repeticiones | La tabla de arriba, con lo que faltó. En descarga y vuelta, en vez de «Mejora», «Por debajo» |

**Cuando no llega al plan** (caso e):

| Qué da la tabla de arriba | Consolidación | Descarga y vuelta |
|---|---|---|
| Mejora | Mejora | **Por debajo**: «Por debajo de lo previsto: 27 de 30 repeticiones» |
| Igual | Igual: «El plan pedía 34; hiciste 32» | Lo mismo |
| Por debajo | Por debajo | Por debajo, con «Por debajo de lo previsto: …» |
| No comparable o Primera vez | Sin cambios | Sin cambios |

- **Si faltaron kilos o series**, el detalle lo dice: «85 de 90 kg», «2 de 3 series». Si faltó más de una cosa, salen todas.
- **Con menos kilos que el plan** se enseñan además lo hecho y lo previsto.
- **Ejemplo.** Plan 90 kg × 10 a 12, hoy 80 kg × 15. Última vez 90 × 10: «No comparable». Última vez 80 × 10: «Mejora» en consolidación; «Por debajo» en descarga y vuelta.
- **Descarga y vuelta nunca dan «Mejora»**, ni récord, ni «Lo mejor del día».
- **Kilos vacíos en el plan, en peso corporal:** son 0, sin lastre. Añadir lastre es «Por encima del plan». En los demás ejercicios, vacío es que el plan no lo dice.
- **La excepción de b no vale** si falta algún RIR o si las repeticiones son fijas (`repsMin` igual a `repsMax`).
- **RIR real menor que el previsto:** se enseñan los dos, «RIR 2 · plan 3», sin cambiar el estado. Si solo pasa en algunas series, dice en cuántas.
- **`cargaFija`:** subir kilos es «Por encima del plan» también en un día normal.
- **«Por encima del plan»** es neutro. Enseña lo hecho y lo previsto sin tener que tocar.
- **Lo previsto se lee del plan**, no de la pantalla, donde se mezcla con lo que escribe Fernando.

**Reglas comunes**
- **Repeticiones:** el total del ejercicio. Los kilos, serie a serie, tal como se anotaron.
- **Peso corporal:** se comparan repeticiones. Si hay lastre, cuenta como kilos.
- **Lastre de 50 kg o más en dominadas y fondos:** es su peso corporal. Se lee como «sin lastre» en totales, récords y comparaciones. El historial no se reescribe.
- **RIR distinto al de la última vez:** sale en las dos columnas. No cambia el estado. Si falta uno, «RIR sin dato».
- **Hace 6 meses y 1 año:** la sesión más cercana, con 3 semanas de margen y su fecha real. Fuera del margen, «Sin dato».
- **Récord:** mejor que todas las anteriores con el mismo número de series, y hacen falta al menos dos. Si no hay, la primera mejora del día. Si tampoco hay, no sale nada. Lo que sale «Por encima del plan» o «Según el plan» no compite.

**Kilos totales.** No deciden ningún estado ni incluyen el peso corporal. El lastre sí cuenta.

| Ejercicio | Cuenta |
|---|---|
| `kgPor` = «lado» (elevaciones laterales, 10 kg por mancuerna; curl martillo) | Doble |
| `kgPor` = «total» (remo unilateral, remo convergente, press inclinado en máquina, curl femoral de pie) | Una vez |
| Con kilos y sin `kgPor`, sea cual sea | Una vez, con el aviso «Falta confirmar cómo se anota: {ejercicio}» |
| Sin peso externo | No suma |

Sensei pondrá `kgPor` en todos los ejercicios con carga. También hace falta en dominadas y fondos: si llevan lastre, son kilos.

### Paso 7 · Comer

- Nada viene elegido. Cada alimento: Comido · Cambio · No comí.
- Al cambiar, las kcal se recalculan en la línea y en el total: «270 → 230 kcal».
- Si la alternativa no trae kcal, pone «sin dato» y arriba «Faltan las kcal de 1 alimento». No copia las del original.
- Fuera del plan: motivo opcional. Sin tocar, «Motivo sin anotar».
- «Resumen para Itamae» enseña el texto antes de copiarlo.
- **Decidido:** se guarda en el móvil con cada toque y se subirá a sensei-data agrupado, solo desde el cambio. El texto para Itamae queda como respaldo.

### Paso 8 · Correr

- **Solo se corre en verde.** Entonces, «Empezar carrera» es el botón principal.
- En rojo, en amarillo, en gris o sin check-in: aviso con el motivo y «Correr igualmente», secundario. No se bloquea: decide él.
- En rojo se propone movilidad y descanso; en amarillo, un paseo de 30 minutos en llano. En gris o sin check-in, hay un enlace para completar los datos. En «Amarillo · faltan datos» no: completarlos no lo pondría en verde.
- Pantalla oscura, encendida, con voz y metrónomo a un toque.
- Al acabar se guarda lo medido: rondas enteras, caminata entre rondas, km y minutos. Lo demás nace vacío.
- El terreno se elige con tres botones, Cinta · Calle · Otro. Ninguno viene marcado.
- El calzado no se rellena solo: hay un botón «Usar las últimas».
- Una carrera guardada se puede editar. Un día pasado se puede apuntar.

### Paso 9 · Volver tras unos días

La semana enseña lo hecho y los huecos. Tocar un hueco abre Rutinas en ese día, lista para apuntar. No arranca el descanso. Sin rachas ni culpa.

## 3. Camino a los 10 km

| Fase | Se mide en | Se pasa cuando |
|---|---|---|
| 1. Minutos de trote | Rondas de 10 minutos en una carrera en cinta | Completa **una carrera limpia** de 10'/1' × 8 (80 minutos), en cinta |
| 2. Distancia continua | Kilómetros sin parar | Llega a 10 km |

**Carrera limpia.** Tiene que cumplir todo:

| Criterio | Cumple si |
|---|---|
| Rondas | 8 enteras, de 10 minutos |
| Caminata entre rondas | 1 minuto |
| Pulso | FC media de 138 o menos, medida con banda |
| Esfuerzo | RPE de 3 o menos sobre 5 en la última ronda |
| Molestias ese día | «Ninguna» |
| Molestias al día siguiente | No |
| Cinta | En cinta y sin paradas |

Los techos, 138 y 3, son los de `metas.running` (`fcMax` y `rpeMax`), confirmados por Sensei.

- **Solo se juzgan las carreras en cinta.** La tarjeta de fase no usa las demás.
- **Calle u «Otro»:** «Mantenimiento: no cuenta para cerrar la fase», en gris. No es ni limpia ni no limpia. Sus minutos y su carga sí cuentan.
- **Sin terreno anotado:** «Falta el dato». No decide la fase hasta que Fernando diga dónde fue.
- **Marcada con `valida: false` en `progreso.json`:** nunca es limpia, aunque cumpla los siete criterios. La app ya lo hace y debe seguir.
- **Uno no se cumple:** «Carrera no limpia». Sigue en la fase 1.
- **Ninguno falla, pero falta algún dato:** «Faltan datos». No se da por buena. El pulso sin banda cuenta como dato que falta.
- **El día de la carrera nunca se puede cerrar la fase:** las molestias del día siguiente se saben mañana.

Progreso › Running enseña la fase, dónde está y cada criterio con «Cumple», «No cumple» o «Falta el dato».

## 4. Coste en toques

| Tarea | Ahora | Propuesta |
|---|---|---|
| Registrar una serie según el plan | 1 | 1 |
| Registrarla con esfuerzo real | 2 | 2, el segundo descansando |
| Anotar una comida según plan | 1 para todo el día, sin comprobar | 1 por comida |
| Ir de Nutrición a Progreso | 2 | 1 |
| Corregir una serie antigua en sesión | Salir a la lista | 1 toque para abrirla |
