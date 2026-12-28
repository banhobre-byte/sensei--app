# 03 · Pantallas

Para 360-440 px de ancho. Se pueden tocar en `prototipo.html`. Todos los datos son inventados, también los umbrales del semáforo.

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
- **Día de running:** la tarjeta pasa a ser el plan de carrera.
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

### Última serie y resumen

- **Pregunta:** RIR 0-4 y «Seguir sin responder», que pasa a «Ver el resumen» al responder.
- **Resumen:** mejoras, series, kilos y «2 series sin esfuerzo: queda vacío». Las fijas no cuentan como hueco. Cada serie se corrige tocándola.

## 4. Running

**Plan** (Hoy o Rutinas): 10'/1' × 4, fases, «Empezar carrera», «Cambiar el plan de este día», voz y metrónomo. En Rutinas, también la carga aguda y crónica.

**Corriendo** (C de noche): ronda, fase, velocidad (44 px), crono (96 px), cinta, fase siguiente, −15/+15, Pausar, Saltar y Terminar. Voz y metrónomo en el icono de sonido. El metrónomo solo suena al trotar.

**Datos:** rondas, minutos por ronda, km, minutos, RPE de 0 a 5, FC media, FC máxima, cadencia, terreno, calzado, molestias (con «Ninguna»), tipo y notas. Todo opcional. El mismo formulario sirve para editar o apuntar un día pasado.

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
- **Running abre con la fase:** «Fase 1: minutos de trote · 4 de 8 rondas · Te faltan 4 rondas (40 minutos)». Debajo, la fase 2.
- **Cuerpo:** peso e historial de check-ins, con días sin luz y días sin anotar.
- **Se conserva de la app actual aunque el prototipo no lo muestre:** selector de periodo, series por semana, reparto del RIR, calendario del semáforo, gráficos de VFC y sueño, y tarjetas de todas las fases.

## 7. Ajustes · ¿está todo conectado?

- **Conexiones:** plan, intervals.icu (estado y última lectura) y enlace de dudas.
- **Durante la sesión:** sonido, vibración, pantalla encendida, alarma con otra app, voz y metrónomo.
- **Tus datos:** historial de check-ins, guardar copia y recuperar copia.
- **Aparcado:** «Borrar todo» queda fuera por decisión de Fernando.
- **Falta y hay que conservar:** «Subir todo mi historial» y la foto de los avatares.
- **«Estados del prototipo»** es solo para esta revisión.
