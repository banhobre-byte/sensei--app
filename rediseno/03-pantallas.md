# 03 · Las cinco pantallas principales

Diseñadas para 360-440 px de ancho. Margen lateral de 16 px. Un solo botón dorado de ancho completo por bloque. Todas se pueden tocar en `prototipo.html`.

Reglas comunes:
- Cabecera: línea de contexto de 14 px, título de 28 px y avatar de 52 px de quien lleva esa parte.
- Barra inferior fija de 68 px: Hoy · Nutrición · Progreso · Ajustes. Se oculta en sesión y running.
- Lo secundario va en una hoja inferior, no en otra pantalla.

---

## 1. Hoy

**Título:** «Hoy toca Tracción». En descanso, «Descanso».
**Pregunta que responde:** ¿qué hago ahora?

```
Viernes, 8 de enero              (avatar)
Hoy toca Tracción
[L4✓][M5–][X6✓][J7✓][V8·][S9·][D10·]
┌ ¿Cómo estás hoy? ────────────────┐
│ [ Bien ] [ Regular ] [ Mal ]     │
│ Añadir sueño, pulso y VFC        │
└──────────────────────────────────┘
┌ Tracción     5 ejercicios · 18 series ┐
│ [        Empezar sesión        ]      │
│ Dominadas neutras              PC     │
│ Última vez: 10 · 9 · 9 · 8            │
│ …                                     │
└───────────────────────────────────────┘
Tu semana               3 de 6 entrenos
━━━━━━━━━━●────────────
```

- **Elementos:** tira de semana, estado, tarjeta de sesión, cinta semanal.
- **Botón principal:** «Empezar sesión». Cambia a «Seguir donde ibas» o «Ver el resumen». En rojo pasa a secundario: «Entrenar igualmente».
- **Por qué el botón va antes que la lista:** ahora va después de todos los ejercicios, y con ocho hay que desplazarse.
- **Vacío:** «Aún no tienes plan» + «Conectar mi plan» / «Probar con un ejemplo».
- **Primer uso:** cada ejercicio dice «4 series · primera vez».
- **Otros días:** hecho → resumen; futuro → lista; running → plan y «Empezar carrera».

---

## 2. Sesión

**Título:** el nombre del ejercicio.
**Pregunta que responde:** ¿qué serie toca y cuánto peso?

```
[⏸]     Ejercicio 2 de 5 ▾      [···]
━━━━━●──────────────────
Remo unilateral con apoyo
Última vez: 12 · 12 · 11 · 10
⚠ Nunca al fallo: protege la lumbar.
[100 × 12] [Serie 2] [Serie 3] [Serie 4]
┌ Serie 2 de 4 ────────────────────┐
│   Kilos          Repeticiones    │
│    100                12         │
│  [−] [+]            [−] [+]      │
│ ¿Cuántas te quedaban? Objetivo: 1│
│ [0] [1] [2] [3] [4]              │
└──────────────────────────────────┘
[       Hecha: 100 kg × 12       ]
```

- **Botón principal:** «Hecha: 100 kg × 12», 68 px. El texto cambia mientras editas.
- **Qué se retira de la vista:** anterior/siguiente pasa a «Ejercicio 2 de 5 ▾». Rest-pause, saltar, deshacer y dudas pasan a «···».
- **RIR y RPE:** cada opción muestra los dos: «1 / RPE 9». Se guarda RIR, que es lo que usa tu plan (RPE = 10 − RIR).
- **Pasos de kilos:** 0,5 por debajo de 20 kg y 2,5 por encima, como ahora.
- **Validación:** kilos de 0 a 500; repeticiones enteras de 1 a 100. El error sale bajo las cifras.
- **Vacío:** no existe. Sin plan no se entra aquí.
- **Primer uso:** «Primera vez: fija tu punto de partida». Repeticiones en blanco.

**Descanso (misma pantalla):** comparación con la última vez, crono de 96 px, −15 / +15, siguiente serie en 44 px, «Empezar ya», «Añadir reps tras una pausa» (rest-pause) y «Deshacer la última serie». Los últimos 5 segundos, en rojo claro. Si cierras la app, el crono sigue por hora real.

**Resumen:** series, kilos movidos, mejoras y lista por ejercicio. Si faltan esfuerzos: «3 series sin esfuerzo: queda vacío».

**Running:** misma estructura. Ronda, fase, velocidad en 44 px, crono y cinta azul. Al acabar, pide RPE de 1 a 5, pulso y molestias; todo opcional.

---

## 3. Nutrición

**Título:** «¿Qué has comido?»
**Pregunta que responde:** ¿qué me falta hoy?

```
[ Ayer ] [ Hoy ]
┌ 965 de 2.850 kcal aprox. ────────┐
│ ━━━━━●───────────────            │
│ 4 de 9 alimentos anotados        │
└──────────────────────────────────┘
┌ Comida 2 · 21:00 ────────────────┐
│ [    Comí todo lo del plan    ]  │
│ 1 táper de pollo (⅓ kg) 365 kcal │
│ [Comido] [Cambio] [No comí]      │
└──────────────────────────────────┘
```

- **Botón principal:** «Comí todo lo del plan», por comida. Solo rellena lo que no hayas marcado.
- **Cambio:** hoja con los equivalentes de Itamae y «Otra cosa».
- **Guardado:** con cada toque. Desaparece «Guardar».
- **Sin marcar = sin dato.** No suma kcal ni cuenta como comido.
- **Fuera del plan:** texto obligatorio, kcal opcionales. El motivo (antojo, social…) se retira del prototipo. **Decisión pendiente:** si Itamae lo usa, vuelve como opcional.
- **Vacío:** «Aún no hay menú. Llegará al conectar tu plan.»
- **Primer uso:** «Solo cuenta lo que marques.»

---

## 4. Progreso

**Título:** «Tu progreso».
**Pregunta que responde:** ¿voy a mejor?

- **Estructura:** las cuatro pestañas actuales: Resumen · Fuerza · Running · Cuerpo.
- **Resumen:** una frase («Tu fuerza sube»), el gráfico que la demuestra, dos cifras y «Vigila esto» con lo que empeora.
- **Botón principal:** ninguno. Aquí se mira.
- **Gráficos:** tocar un punto escribe su valor encima. «Ver los datos» abre la tabla.
- **Vacío:** «Aún no hay nada que comparar» + «Ir a la sesión».
- **Con una sesión:** «Con dos sesiones verás tu tendencia».
- **Se conserva de la app actual** aunque el prototipo no lo muestre: selector de periodo, series por semana, reparto del RIR, calendario, semáforo, VFC, sueño y fases.

---

## 5. Ajustes

**Título:** «Ajustes».
**Pregunta que responde:** ¿está todo conectado y a salvo?

- **Tu plan:** estado y conexión.
- **Durante la sesión:** sonido, vibración, avisos.
- **Tus datos:** guardar copia, recuperar copia.
- **Borrar todo**, separado al final y con confirmación. Es nuevo.
- **Faltan en el prototipo y hay que conservar:** intervals.icu, enlace de dudas, subir historial, metrónomo y foto de los avatares. Encajan como filas de estas tarjetas.
- **Validación de la clave:** vacía, formato, sin conexión y comprobando.
- **Primer uso:** «Necesitas tu clave de GitHub.»
- **«Estados del prototipo»** es solo para esta revisión. No irá en la app.
