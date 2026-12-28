# 06 · Recorrido con usuarios

> **Son simulaciones, no entrevistas.** Las reacciones y las frases están inventadas para buscar problemas. Sirven para decidir qué probar, no como prueba de nada.

La app la usa solo Fernando. Él pesa más que nadie aquí. Las otras cuatro personas quedan como prueba de claridad: si alguien de fuera se pierde, el texto o el botón son mejorables.

## 1. Fernando · el usuario real

Fuerza y running, camino de los 10 km. Usará Nutrición a diario.

| Momento | Qué puede pasar | Cómo queda |
|---|---|---|
| Máquina ocupada | Quiere adelantar otro ejercicio, con las manos sudadas | «Hacer ahora», un toque |
| Mueve tres puestos seguidos | El segundo toque movía otro ejercicio | En el mismo sitio, mueve siempre el mismo |
| Sube uno y enseguida otro | Podía moverse otra vez el primero | Se mueve el que toca |
| Toca dos veces «Hecha» | Se saltaba el descanso | «Empezar ya» está en otro sitio; 700 ms sin toques |
| Olvida el esfuerzo | La app ponía el del plan | Queda vacío |
| Marca «Bien» y nada más | Salía verde | «Solo sensación, sin semáforo» |
| Marca «Bien» y anota el TSB, en rango | Salía verde | «Faltan datos», y cuáles |
| Durmió poco y no midió la VFC | Salía amarillo, sin decir que faltaban datos | «Amarillo · faltan datos · 2 de 5», el motivo y qué falta |
| Marca «Mal» y nada más | Salía rojo, sin decir por qué | «Rojo por sensación · 0 de 5 datos» |
| Le toca correr y está en rojo | «Empezar carrera», sin aviso | Aviso y «Correr igualmente», secundario |
| Hace 8 rondas con el pulso alto | Pasaba a la fase 2 | «Carrera no limpia», y qué criterio falla |
| Corre un día en la calle | En el diseño anterior salía «Carrera no limpia», en rojo | «Mantenimiento: no cuenta para cerrar la fase», en gris. Suma minutos y carga |
| Apuntó «Gimnasio, cinta» | En el diseño anterior no contaba como cinta | Se lee como Cinta. Ahora se elige con un botón |
| Cambia pavo por merluza | Contaba las kcal del pavo | 270 → 230 kcal |
| Cambia por algo sin kcal | — | «Sin dato», y el total avisa |

**Lo que aún puede frustrarle**
- Marcar series en Rutinas pide escribir las repeticiones. Es más lento que en Sesión, a propósito.
- La VFC y la temperatura se escriben a mano. Si no las pone, no hay verde, y sin verde se le desaconseja correr.
- Una carrera limpia pide siete criterios. Uno se responde al día siguiente, y puede olvidarse.
- La mayoría de equivalentes saldrán «sin dato» hasta que Itamae añada sus kcal en el campo nuevo.
- Ajustes sigue siendo una pantalla larga.

**Dejaría la app si:** guardara algo que no ha hecho, o perdiera su historial.

## 2. Marta, 34 años · entrena en ratos de 35 minutos

- **Se confunde:** con «TSB» y «VFC». «RIR» se entiende por la pregunta: «¿Cuántas te quedaban?».
- **Le encanta:** «Pausar y seguir luego».
- **Le frustra:** que no haya una versión corta de la sesión.

## 3. Iván, 27 años · compara kilos cada semana

- **Se confunde:** poco. Corrige cualquier serie tocándola.
- **Le encanta:** ordenar y el objetivo del plan en grande.
- **Le frustra:** no poder añadir una serie extra ni un ejercicio suyo.

## 4. Rosa, 61 años · usa gafas de cerca

- **Se confunde:** con los tres puntos y con el icono de dudas, que no llevan palabra.
- **Le encanta:** los botones grandes, y que cada color lleve icono y palabra.
- **Le frustra:** los textos de 12 px y no ver cómo se hace un ejercicio.

## 5. Dani, 42 años · prepara su primer 10 km

- **Se confunde:** «Tu progreso» abre con fuerza; la fase de los 10 km está en la pestaña Running.
- **Le encanta:** la pantalla oscura, «Te faltan 4 rondas» y ver qué criterios cumple.
- **Le frustra:** anotar a mano el pulso que ya tiene su reloj, y no poder cerrar la fase corriendo en la calle. Está decidido así; al menos la app lo dice y le cuenta los minutos.

## Qué sigue abierto

| Problema | Quién | Gravedad |
|---|---|---|
| Kcal de los equivalentes sin dato | Fernando | Alta: usará Nutrición a diario. Decidido el campo; faltan las cifras |
| Verde solo si escribe VFC y temperatura | Fernando | Media: el mínimo está confirmado; depende de que lo haga cada mañana |
| Añadir series o ejercicios propios | Iván | Media. No está pedido |
| No se explica cómo se hace un ejercicio | Rosa | Baja para Fernando |
| Dudas y «más» sin palabra visible | Rosa | Baja |

## Los tres cambios que más ayudan a seguir usándola

Es criterio, no hay datos de uso que lo respalden.

1. **Registrar solo lo hecho.** Nada marcado de antemano, corregir en un toque y vacíos a la vista. *En el prototipo.*
2. **Menos fricción con manos sudadas.** Orden en un toque, protección contra el doble toque y esfuerzo durante el descanso. *En el prototipo.*
3. **Saber qué falta para los 10 km.** Fase actual, distancia hasta la siguiente y criterios de carrera limpia. *En el prototipo.*

## Cómo comprobarlo de verdad

Una sesión de Fernando en el gimnasio con el prototipo. Mirar cinco cosas:
- Si reordena sin fijarse, y si se mueve siempre el ejercicio que quería.
- Si algún doble toque se cuela.
- Cuántas series quedan sin esfuerzo.
- Si distingue de un vistazo el botón de la opción marcada.
- Si la pantalla oscura se lee donde corre.
