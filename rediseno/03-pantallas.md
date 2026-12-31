# 03 · Pantallas

Para 360-440 px de ancho. Se pueden tocar en `prototipo.html`. Todos los datos son inventados, también los umbrales del semáforo: en la app se quedan los actuales y no se toca `SEMAFORO`.

**Reglas comunes**
- Cabecera: contexto (14 px), título (28 px) y avatar de quien lleva esa parte.
- Barra fija: Hoy · Rutinas · Nutrición · Progreso · Ajustes. Se oculta en sesión y running.
- Un solo botón negro por bloque. Lo secundario va en una hoja inferior.

---

## 1. Hoy · ¿qué hago ahora?

```
Viernes, 8 de enero              (avatar)
Hoy toca Tracción
[‹]     Semana del 4 de enero      [›]
 L4✓ M5– X6✓ J7· V8· S9· D10–
┌ ¿Cómo estás hoy? ────────────────┐
│ [ Bien ] [ Regular ] [ Mal ]     │
└──────────────────────────────────┘
┌ Tracción     6 ejercicios · 18 series ┐
│ [▶        Empezar sesión       ]      │
│ Aviso de hoy. No subas cargas.        │
│ Dominadas neutras          Tu peso    │
│ Objetivo: 9-9-8-8                     │
└───────────────────────────────────────┘
Rehabilitación · Objetivos de la fase · Tu semana
```

- **Botón:** «Empezar sesión», «Seguir donde ibas» o «Ver el resumen». En rojo pasa a secundario: «Entrenar igualmente».
- **Semana:** ‹ › cambia de semana. Tocar un día lo abre en Rutinas.
- **Rehabilitación:** ejercicios, series hechas y nota. Va dentro de la sesión.
- **Objetivos de la fase:** fase, fecha de fin y dos cintas.
- **Estado:** verde, amarillo, rojo o gris. El gris dice «Solo sensación, sin semáforo» o «Faltan datos», y cuáles. Con 1 o 2 datos fuera y sin el mínimo es amarillo: «Amarillo · faltan datos · 2 de 5».
- **Día de running:** la tarjeta pasa a ser el plan de carrera. Fuera del verde, el botón es secundario y lleva aviso.
- **Vacío:** «Aún no tienes plan».

## 2. Rutinas · ¿qué hay y en qué orden?

```
┌ Remo unilateral con apoyo      1 de 4 ┐
│ Objetivo: 12-12-12-12 a 100 kg        │
│ [▲ Subir] [▼ Bajar] [⤒ Hacer ahora]   │
│ Tempo. Baja en 3 segundos.            │
│ 1  [100] [ 12  ] [RIR 2]  [✓ Hecha]   │
│ 2  [100] [obj. 12] [ — ]  [Marcar]    │
└───────────────────────────────────────┘
```

- **Objetivo y resultado separados.** El objetivo es texto gris. La casilla está vacía hasta que él escribe.
- **«Marcar» sin repeticiones no guarda:** «Escribe las repeticiones que hiciste.» Para registrar en un toque está Sesión, donde el botón dice lo que guarda.
- **Kilos:** salen con el valor del plan porque el motor lee de ahí el peso objetivo. No cuentan hasta marcar.
- **En rojo:** como en Hoy, «Entrenar igualmente», secundario.
- **Hoy:** marcar arranca el descanso y luego vuelve a la lista.
- **Día pasado:** «Sin registro. Apunta aquí lo que hiciste.» No arranca descanso.
- **Semana próxima:** «Esta semana aún no tiene plan».
- **Repeticiones fijas y segundos:** sin selector de esfuerzo a la vista.

## 3. Sesión · ¿qué serie toca?

```
[⏸]  Ejercicio 2 de 6 ▾   [?] [···]
━━━━━●──────────────────
Remo unilateral con apoyo
┌ Objetivo: 12-12-12-12 a 100 kg ┐
│ Tempo. Baja en 3 segundos.     │
│ ⚠ Nota. Si molesta, para.      │
└────────────────────────────────┘
[✓ 100 × 12] [Serie 2] [Serie 3] [Serie 4]
   Kilos 100         Repeticiones 12
   [−] [+]           [−] [+]
[✓      Hecha: 100 kg × 12       ]
```

- **Sin esfuerzo en esta pantalla.** Se pregunta al descansar.
- **⏸** Pausar o terminar · **▾** ir a otro ejercicio y ordenar · **?** duda · **···** rest-pause, corregir, orden y saltar.
- **Validación:** kilos de 0 a 500; repeticiones de 1 a 100, admite «7+2»; segundos de 1 a 600.
- **Rango de repeticiones:** «Objetivo: 3 series de 10 a 12, con 90 kg». En Rutinas, «obj. 10-12».
- **Carga fija:** «Carga fija. No sube ninguna semana.», bajo el objetivo, aquí y en Rutinas.
- **Lastre de 50 kg o más:** hoja «¿Es lastre o tu peso?», con «Es mi peso: guardar sin lastre» (principal) y «Es lastre: guardar 89 kg». Solo en dominadas y fondos; también en Rutinas y al corregir una serie.
- **Por segundos:** crono hacia arriba. Pita al llegar al objetivo y sigue hasta «Parar».

### Descanso

```
[⏸]        Descanso        [?] [···]
              2:14
━━━━━●──────────────────
[−15 s] [+15 s] [⏭ Empezar ya]
Hecha: 100 × 12            Corregir
¿Cuántas te quedaban?
[RIR 0][RIR 1][RIR 2][RIR 3][RIR 4]
┌ Ahora viene: serie 2 de 4 ─────┐
│ Remo unilateral con apoyo      │
│ 100 kg × 12                    │
│ Objetivo del plan              │
│ Última vez hiciste 12          │
└────────────────────────────────┘
```

Los últimos 5 segundos, en rojo. El crono va por hora real: sigue aunque se cierre la app.

### Última serie

- **Aviso:** «Última serie de la sesión», en ámbar, encima de la serie y en el descanso previo.
- **Pregunta:** RIR 0-4. Al tocar uno pasa al resumen. «Seguir sin responder» también.
- **Si quedan series:** hoja «Te quedan 2 series de curl martillo», con «Volver» (principal) y «Finalizar así».

### Resumen · ¿cómo ha ido?

```
Tracción · Viernes, 8 de enero
✓ Sesión completa
┌ Series ───────┐ ┌ Duración ─────┐
│ 18 de 18      │ │ 64 min        │
└───────────────┘ └───────────────┘
┌ Kilos movidos ┐ ┌ RIR medio ────┐
│ 7.471         │ │ 1,5           │
│ Sin tu peso   │ │ Plan: 1,3     │
└───────────────┘ └───────────────┘
┌ Lo mejor del día ───────────────┐
│ Dominadas neutras: 34, tu récord│
└─────────────────────────────────┘
┌ Por ejercicio ──────────────────┐
│ Remo unilateral con apoyo     ▾ │
│ = Igual                         │
│ Hoy            Última vez: 1 ene│
│ 100 kg         100 kg           │
│ 12-12-11-10    12-12-11-10      │
│ RIR 2,8        RIR 2 (3 de 4)   │
└─────────────────────────────────┘
¿Alguna molestia?  Ninguna · zonas
[  Guardar y cerrar  ][Copiar resumen]
```

Es el estado «Completa con mejora» del prototipo, con las cifras calculadas a mano.

- **Titular:** «Sesión completa» o «Sesión parcial: 5 de 6 ejercicios». Un ejercicio cuenta si tiene todas sus series. Debajo, qué quedó sin hacer.
- **Día de consolidación o descarga:** «Repetir cargas es cumplir», bajo el titular. En vuelta, «Hacer lo previsto es cumplir». Sale del `tipoCarga` del día.
- **Kilos movidos:** los ejercicios anotados por lado cuentan doble. Un ejercicio con kilos y sin `kgPor` cuenta una vez, y debajo sale «Falta confirmar cómo se anota: {ejercicio}». En el prototipo solo se ve en el estado «Falta confirmar cómo se anota».
- **Duración:** desde «Empezar sesión», sin pausas. Si marcó la primera serie desde la lista, «Sin dato»: no consta el inicio.
- **RIR medio:** solo series con RIR real, y dice cuántas. El del plan se promedia sobre esas mismas series.
- **Tabla:** a la vista, hoy y la última vez. Al tocar, hace 6 meses, hace 1 año, el motivo del estado y las series para corregirlas.
- **Estados:** icono y palabra. Verde para «Mejora» y «Según el plan»; gris para el resto. Ninguno en rojo.
- **«Por encima del plan»:** gris, con una flecha sobre una línea. Debajo, siempre a la vista:

```
│ Remo unilateral con apoyo     ▾ │
│ ↥ Por encima del plan           │
│ Hecho: 95 kg × 12-12-12         │
│ Plan: 90 kg × 12-12-12          │
│ RIR 2 · plan 3 (por debajo en   │
│ 1 de 3 series)                  │
```

- **No llegó al plan** (consolidación, descarga y vuelta): lo que faltó, siempre a la vista bajo el estado y en gris. «Igual» con «El plan pedía 34; hiciste 32». En descarga y vuelta, «Por debajo» con «Por debajo de lo previsto: 27 de 30 repeticiones». Con menos kilos que el plan, también «Hecho» y «Plan».
- **Lastre antiguo de 50 kg o más:** «La última vez hay 89 kg en el lastre: es tu peso, no cuenta.»
- **Molestias:** Ninguna, o una o varias zonas con dolor de 0 a 10. Otro toque lo quita. Sin tocar, vacío.
- **Botones:** fijos, de 56 px, pegados al borde inferior: no se ve texto por debajo. Las series se guardan antes: cerrar la app aquí no pierde nada.
- **Sin ninguna serie:** «Sesión sin registros» y «Volver a Hoy».

## 4. Running

**Plan** (Hoy o Rutinas): 10'/1' × 4, fases, botón de empezar, «Cambiar el plan de este día», voz y metrónomo. En Rutinas, también la carga aguda y crónica.

| Estado | Aviso | Botón |
|---|---|---|
| Verde | Ninguno | «Empezar carrera», principal |
| Amarillo, también con «faltan datos» | El motivo y «paseo de 30 minutos en llano» | «Correr igualmente», secundario |
| Rojo | El motivo y «movilidad y descanso» | «Correr igualmente», secundario |
| Gris o sin check-in | «Faltan datos» o «Solo sensación, sin semáforo», y «Solo se corre en verde» | «Correr igualmente», secundario, y un enlace para completar los datos |

Todos se ven desde Ajustes › Estados del prototipo.

**Corriendo** (C de noche): ronda, fase, velocidad (44 px), crono (96 px), cinta, fase siguiente, −15/+15, Pausar, Saltar y Terminar. Voz y metrónomo en el icono de sonido. El metrónomo solo suena al trotar.

**Datos:** rondas, minutos por ronda, caminata, km, minutos, RPE de toda la carrera y de la última ronda, FC media, banda, FC máxima, cadencia, terreno (Cinta · Calle · Otro, sin nada elegido), paradas, calzado, molestias (con «Ninguna»), tipo y notas. Desde el día siguiente, también las molestias de ese día. Todo opcional. El mismo formulario sirve para editar o apuntar un día pasado.

**Carrera en la calle u otro terreno:** aviso gris en la carrera guardada, «Mantenimiento: no cuenta para cerrar la fase». Suma minutos y carga.

**Carga:** últimos 7 días entre últimos 28, con los límites de la app (0,8 · 1,3 · 1,5). Con menos de tres carreras con RPE, «Sin dato».

## 5. Nutrición · ¿qué me falta hoy?

Pantalla principal, de uso diario. En este orden:

1. **Ayer / Hoy** y kcal anotadas, con aviso si a algún alimento le faltan.
2. **Control del viernes:** peso en ayunas y % de grasa. Solo los viernes. Grasa sin peso da error, como ahora.
3. **Comidas:** Comido · Cambio · No comí. «Comí todo lo del plan» rellena solo lo que no esté marcado.
4. **Fuera del plan:** qué, kcal opcionales y motivo opcional. «Bajón pre-entreno» es el primero.
5. **¿Proteína antes de 90 minutos?** Sí, No o nada. Minutos opcionales.
6. **Resumen para Itamae:** el texto a la vista y «Copiar».
7. **Próximos días:** el menú. Si falta uno, lo dice.
8. **Adherencia:** porcentaje y desglose. Lo no anotado se cuenta aparte.
9. **Kcal por semana:** media por día anotado, con la meta. Una semana con menos de 4 días no sale.

## 6. Progreso · ¿voy a mejor?

- **Resumen, Fuerza, Running y Cuerpo.**
- **Running abre con la fase:** «Fase 1: minutos de trote · 4 de 8 rondas · Te faltan 4 rondas (40 minutos)». Debajo, los siete criterios de la carrera limpia, uno a uno, y un botón para completar datos. Al final, la fase 2.
- **Con 8 rondas:** «Carrera no limpia» o «Faltan datos», y sigue en la fase 1. Solo si es limpia pasa a la fase 2.
- **La tarjeta usa solo carreras en cinta.** Si la última fue en la calle, lo dice en gris: «Mantenimiento: no cuenta para cerrar la fase». Si a una con más rondas le falta el terreno, lo pide.
- **Marcada como no válida** (`valida: false`): nunca es limpia, y sale como primer criterio.
- **Cuerpo:** peso e historial de check-ins, con días sin luz y días sin anotar.
- **Se conserva de la app actual aunque el prototipo no lo muestre:** selector de periodo, series por semana, reparto del RIR, calendario del semáforo, gráficos de VFC y sueño, y tarjetas de todas las fases.

## 7. Ajustes · ¿está todo conectado?

- **Conexiones:** plan, intervals.icu (estado y última lectura) y enlace de dudas.
- **Durante la sesión:** sonido, vibración, pantalla encendida, alarma con otra app, voz y metrónomo.
- **Tus datos:** historial de check-ins, guardar copia y recuperar copia.
- **Aparcado:** «Borrar todo» queda fuera por decisión de Fernando.
- **Falta y hay que conservar:** «Subir todo mi historial» y la foto de los avatares.
- **Copias:** «Recuperar una copia» sustituye lo que hay. Antes descarga un archivo con lo de ahora, y no deja hacerlo con una sesión o una carrera en marcha. Hoy la app no lo hace; ver `07`, punto 6.1.
- **«Estados del prototipo»** es solo para esta revisión. Cinco grupos: general, final de sesión y resumen, semáforo, running y fase 1.
