# 06 · Recorrido con cinco usuarios

> **Son simulaciones, no entrevistas.** Las personas y sus frases están inventadas para buscar problemas. Fernando está basado en el brief y en los datos de la app; sus reacciones también son supuestas. Sirven para decidir qué probar, no como prueba de nada.

Recorren las pantallas propuestas: Hoy, Sesión, Nutrición, Progreso y Ajustes.

## 1. Fernando, unos 50 años · fuerza y running

Quiere correr 10 km en verano. Entrena con un plan que le preparan sensei, sempai e itamae. Cuida la lumbar.

- **Se confunde:** en Hoy busca «Rutinas». Tarda en ver que la semana es la tira de arriba.
- **Le encanta:** leer la siguiente serie desde lejos. Que el botón diga «100 kg × 12» antes de guardar.
- **Le frustra:** marcar el esfuerzo en cada serie; antes venía puesto. Y que Progreso no diga cuánto le falta para los 10 km.
- **Borraría la app si:** guardara algo que no ha hecho, o perdiera su historial.
- **Frase:** «Si no lo he puesto yo, que no lo ponga ella».

## 2. Marta, 34 años · vuelve al gimnasio tras ser madre

Entrena en ratos de 35 minutos. La interrumpen a menudo.

- **Se confunde:** «VFC», «TSB» y «RIR». Entiende «¿Cuántas te quedaban?», pero no «RPE 9» debajo.
- **Le encanta:** «Pausar y seguir luego» y no ver una racha rota.
- **Le frustra:** 18 series no caben en su rato y la app no propone una versión corta.
- **Borraría la app si:** le hiciera sentir que va tarde.
- **Frase:** «Hoy he hecho tres ejercicios. ¿Eso cuenta?».

## 3. Iván, 27 años · fuerza, viene de Hevy

Registra todo. Compara kilos cada semana.

- **Se confunde:** no encuentra cómo reordenar ejercicios. Hoy la app lo permite; el prototipo, no.
- **Le encanta:** «+1 repetición sobre la última vez» y los pasos de 2,5 kg.
- **Le frustra:** no poder añadir una serie extra ni un ejercicio suyo, ni corregir una serie que no sea la última.
- **Borraría la app si:** la máquina estuviera ocupada y no pudiera cambiar el ejercicio.
- **Frase:** «Me falta editar. Lo demás va rápido».

## 4. Rosa, 61 años · fuerza por salud, usa gafas de cerca

La doctora le recomendó pesas. Usa el móvil con letra grande.

- **Se confunde:** los tres puntos de «···». No sabe que ahí se salta un ejercicio.
- **Le encanta:** los botones grandes y que cada color lleve palabra e icono.
- **Le frustra:** no sabe hacer un pullover y la app no lo enseña. Las letras de 12 px no las lee.
- **Borraría la app si:** se hiciera daño por no entender un ejercicio.
- **Frase:** «¿Y esto cómo se hace?».

## 5. Dani, 42 años · corredor, prepara su primer 10 km

Hace fuerza por obligación. Lleva reloj y sale sin mirar el móvil.

- **Se confunde:** «Tu progreso» abre con dominadas. Él corre.
- **Le encanta:** ver la velocidad en grande y poder saltar una fase.
- **Le frustra:** anotar a mano el pulso que ya tiene su reloj.
- **Borraría la app si:** la voz o el pitido fallaran a mitad de carrera.
- **Frase:** «Dime cuándo cambio y cuánto me queda para los 10».

## Qué se repite

| Problema | Quién | Pantalla | Gravedad |
|---|---|---|---|
| No se puede cambiar, mover ni añadir ejercicio | Iván, Marta | Sesión | Alta |
| El objetivo personal no se ve | Fernando, Dani | Hoy, Progreso | Alta |
| Confianza en lo que se guarda | Fernando, Iván | Todas | Alta |
| Siglas sin explicar | Marta, Rosa | Estado, Sesión | Media |
| No se explica el ejercicio | Rosa | Sesión | Media, alta para principiantes |
| Pulso a mano | Dani, Fernando | Running, Estado | Media |

## Los tres cambios que más mejorarían la retención

La estimación es de criterio. No hay datos de uso que la respalden.

### 1. Registrar solo lo que has hecho
Nada marcado de antemano, un botón que dice qué guarda y «deshacer» a mano. Si el historial no es fiable, el resto de la app no sirve.
**Estado:** está en el prototipo.

### 2. Un comienzo de un toque, cada día
Abrir, decir cómo estás, empezar. Barra fija, botón arriba, «Seguir donde ibas» y comidas en un toque.
**Estado:** está en el prototipo.

### 3. Que cada sesión acerque a tu meta
Una cinta con «Camino a los 10 km» en Hoy y en el resumen: de dónde sales, dónde estás, qué falta.
**Estado:** solo hay una mención en Progreso › Running. Falta que definas la meta: distancia continua o minutos de trote, y fecha.

**Para la versión siguiente:** «Cambiar ejercicio» y «Mover» en la hoja «···». Mover ya existe en la app (`moveExercise`, línea 1324) y no debe perderse.

## Cómo comprobarlo de verdad

Una sesión real de Fernando con el prototipo en el gimnasio. Tres cosas que mirar: si acierta los botones sin fijarse, cuántas series quedan sin esfuerzo y si busca algo que no encuentra.
