# 02 · Flujo de usuario

La app la usa solo Fernando. No hay bienvenida: abre directamente en Hoy.

## 1. Qué se rompe en el flujo actual

| # | Problema | Dónde (`index.html`) |
|---|---|---|
| 1 | Para cambiar de sección hay que volver al menú | 601, 637, 653 |
| 2 | Ajustes solo existe en Rutinas, tras un icono de 30 px | 603 |
| 3 | En sesión hay hasta 7 botones bajo la serie | 2557-2591 |
| 4 | El final es un texto para copiar | 2052-2060 |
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

| Lo que ha dado | Qué ve | Color |
|---|---|---|
| Nada | «¿Cómo estás hoy?» | Ninguno |
| Solo sensación | «Solo sensación, sin semáforo», cómo se nota y un consejo si no está bien | Gris, icono de persona |
| Algún dato medido, todo en rango | «Verde: entrena normal · 2 de 5 datos» | Verde |
| 1-2 fuera de rango, o medido + «Regular» | «Amarillo: no subas cargas» y el motivo | Amarillo |
| 3 o más fuera, o medido + «Mal» | «Rojo: mejor descansa» y el motivo | Rojo |
| Medido sin sensación | La luz que toque y «Sensación: sin anotar» | El que toque |

- Medidos son cinco: sueño, pulso, VFC, temperatura y TSB.
- Siempre se dice cuántos hay. Un verde con un dato no vale lo mismo que con cinco.
- **Consecuencia que debes conocer:** hoy «Mala» sola da rojo. Con tu regla, sola ya no da luz: da el consejo «Valora descansar».

### Paso 3 · Ordenar los ejercicios

Tres botones con palabra en cada ejercicio de Rutinas: **Subir · Bajar · Hacer ahora**.

**Por qué toque y no arrastrar.** Con sudor, la pantalla pierde el dedo o detecta toques de más. Si pasa a mitad de un arrastre, el ejercicio cae donde no era. Además, el arrastre compite con el desplazamiento de la lista. Un toque corto falla menos y se repite sin mirar.

| Caso | Ahora | Propuesta |
|---|---|---|
| Mover un puesto | 1 toque | 1 toque |
| Mover tres puestos | 3 toques, buscando el botón cada vez | 3 toques en el mismo sitio |
| Traer el último al siguiente turno | Hasta 5 toques | 1: «Hacer ahora» |
| Ordenar dentro de la sesión | No se puede | Lista de ejercicios, con flechas |

Dos toques seguidos en la misma flecha, en menos de 1,2 segundos, mueven **el mismo** ejercicio aunque ya no esté bajo el dedo. El movido se rodea en azul. «Hacer ahora» lo pone delante del primer pendiente; no toca lo ya hecho.

### Paso 4 · La serie

- **Ve:** nota del ejercicio (objetivo, tempo, «si molesta, para»), los kilos y repeticiones **del plan**, y «Hecha: 100 kg × 12».
- **Hace:** corrige si hizo otra cosa y pulsa. Hasta entonces no hay nada hecho.
- **Por segundos:** «Empezar cronómetro» → «Parar» → «Hecha: 27 s», con lo medido. También puede escribirlo.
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

1. Pulsa «Hecha». La sesión queda guardada en ese momento.
2. «¿Cuántas te quedaban?» Puede responder o «Seguir sin responder».
3. Resumen: mejoras, series, kilos y lo que quedó sin esfuerzo.

Si la última es de repeticiones fijas o por segundos, va directo al resumen. Si termina antes de tiempo, también se le pregunta por la última serie que hizo.

### Paso 7 · Comer

- Nada viene elegido. Cada alimento: Comido · Cambio · No comí.
- Al cambiar, las kcal se recalculan en la línea y en el total: «270 → 230 kcal».
- Si la alternativa no trae kcal, pone «sin dato» y arriba «Faltan las kcal de 1 alimento». No copia las del original.
- Fuera del plan: motivo opcional. Sin tocar, «Motivo sin anotar».
- «Resumen para Itamae» enseña el texto antes de copiarlo.

### Paso 8 · Correr

- Pantalla oscura, encendida, con voz y metrónomo a un toque.
- Al acabar se guarda lo medido: rondas, km y minutos. Lo demás nace vacío.
- El calzado no se rellena solo: hay un botón «Usar las últimas».
- Una carrera guardada se puede editar. Un día pasado se puede apuntar.

### Paso 9 · Volver tras unos días

La semana enseña lo hecho y los huecos. Tocar un hueco abre Rutinas en ese día, lista para apuntar. No arranca el descanso. Sin rachas ni culpa.

## 3. Camino a los 10 km

| Fase | Se mide en | Se pasa cuando |
|---|---|---|
| 1. Minutos de trote | Rondas de 10 minutos en una carrera | Completa 10'/1' × 8 (80 minutos) |
| 2. Distancia continua | Kilómetros sin parar | Llega a 10 km |

Progreso › Running enseña la fase, dónde está y qué falta. He tomado «completar» como **una** carrera con las ocho rondas; ver la pregunta en `RESUMEN.md`.

## 4. Coste en toques

| Tarea | Ahora | Propuesta |
|---|---|---|
| Registrar una serie según el plan | 1 | 1 |
| Registrarla con esfuerzo real | 2 | 2, el segundo descansando |
| Anotar una comida según plan | 1 para todo el día, sin comprobar | 1 por comida |
| Ir de Nutrición a Progreso | 2 | 1 |
| Corregir una serie antigua en sesión | Salir a la lista | 1 toque para abrirla |
