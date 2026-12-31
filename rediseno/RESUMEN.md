# Resumen del rediseño de Sensei

**Para verlo:** abre `prototipo.html` en el móvil. Entra directo en Hoy, con datos inventados. En Ajustes › «Estados del prototipo» hay atajos en cinco grupos: general, final de sesión y resumen, semáforo, «Hoy toca running» y fase 1 de 10 km.

**Lo último:** los seis retoques que cierran el resumen de sesión. Punto por punto, en `07-cambios-revision.md`, apartado 9. No quedan dudas abiertas. La pantalla resumen, en el 7 y el 8.

Los cinco retoques, punto por punto, están en `07-cambios-revision.md`, apartado 0. Los ocho arreglos y las cuatro decisiones, en el 1.

## Decidido

- **Color C, Cinturón negro.** A y B, descartadas. Running usa una versión oscura.
- **Rutinas se queda.** Ordenar: Subir, Bajar y «Hacer ahora», de un toque.
- **Nutrición es pantalla principal**, de uso diario.
- **Si falta un dato, se deja vacío.**
- **Semáforo solo con sensación.** Mal: «Rojo por sensación · 0 de 5 datos». Regular: amarillo. Bien: gris, «Solo sensación, sin semáforo».
- **Semáforo con datos fuera:** 1 o 2 fuera es amarillo aunque falte el mínimo: «Amarillo · faltan datos · 2 de 5». Gris solo si lo medido está en rango.
- **Fase 1 de 10 km:** se completa con una carrera limpia de 10'/1' × 8, solo en cinta. Sin pulso o sin RPE, «Faltan datos». Con `valida: false`, nunca es limpia.
- **Calle:** «Mantenimiento: no cuenta para cerrar la fase». Suma minutos y carga. El terreno se elige con botones: Cinta, Calle u Otro.
- **Publicar:** la versión de pruebas aislada va antes que nada. Lo que entra en `main` llega solo a tu móvil.
- **Kcal de los equivalentes:** en un campo aparte de `nutrition.json`. Lo que no se pueda estimar, «sin dato».
- **«Por encima del plan»:** estado nuevo y neutro. En consolidación, descarga y vuelta se mira primero el plan y después la última vez. Por repeticiones, solo si hizo todas las series y todos los kilos.
- **Descarga y vuelta nunca dan «Mejora».** Si no llega al plan, «Por debajo», en gris y con lo que faltó.
- **Campos nuevos que rellena Sensei:** `tipoCarga` en cada día, `repsMin` y `repsMax` en cada serie, `cargaFija` en cada ejercicio y `kgPor` en `exercises.json`, en todos los ejercicios con carga. Si falta `kgPor`, cuenta una vez y avisa.
- **Lastre de 50 kg o más en dominadas y fondos:** es el peso corporal. No cuenta y el historial no se reescribe.
- **Nutrición se subirá a sensei-data**, agrupada y solo desde el cambio. El texto para Itamae queda como respaldo.

## Los tres cambios de mayor impacto

1. **La app deja de rellenar datos.** El verde pide VFC, pulso en reposo y temperatura. Si falta alguno, lo dice. El plan enseña el objetivo, no el resultado. Ningún alimento, motivo ni esfuerzo viene elegido.
2. **Entrenar con manos sudadas.** Botones de 48 px o más, esfuerzo en el descanso y protección contra el doble toque.
3. **Correr con criterio.** Solo en verde; si no, aviso y botón secundario. La fase 1 enseña qué criterios cumples y cuáles no.

## Qué se mantiene

- «Hecha: 100 kg × 12», la barra fija, Ajustes a la vista y «Empezar sesión» antes de la lista.
- «Ninguna» en molestias.
- Los avatares, Space Grotesk, el crono por hora real y los pasos de 0,5 y 2,5 kg.
- Las clases y formatos que lee el motor: `.exercise`, `.set-row`, `.ex-name`, «RIR 2» y «7+2».

## Lo que debes saber

- **Sensei probó el prototipo en un móvil simulado, y funciona.** Los últimos seis retoques son posteriores y nadie los ha ejecutado: no tenía permiso, ni para comprobar la sintaxis. Hay que abrirlo otra vez, a 360 px, antes de darlo por cerrado.
- **Sin VFC y temperatura no hay verde, y hoy se escriben a mano.** No llegan por intervals.icu (`index.html:2231`).
- **Tu historial cambiará de aspecto.** Los verdes antiguos sin el mínimo pasarán a «Faltan datos». También las carreras «limpias» en las que no consta si hubo molestias.
- **Una copia hoy no permite volver atrás.** Al importarla se mezcla con lo que hay. Antes de tocar datos hace falta una restauración que sustituya, que guarde antes un archivo fuera de la app y que no funcione con una sesión en marcha: `07`, punto 6.1.
- **Simulado:** la alarma sobre otra app, GitHub, intervals.icu y abrir el proyecto desde el botón de dudas.
- **Las kcal de los cambios dependen de Itamae.** Hasta que rellene el campo nuevo, saldrá «sin dato».
- **Los datos antiguos no se pueden limpiar del todo.** No hay forma de saber qué RIR, «Otro» o «No» pusiste tú y cuáles puso la app.
- **No he tocado ningún archivo de la app.**

## Errores de la app actual, aparte del diseño

1. El resumen copiado se titula siempre «Sesión»: busca un `<b>` que no existe (`index.html:1942`).
2. En Nutrición, tocar un día pasado abre el de la semana que viene (`index.html:1051`).
3. Una serie con repeticiones escritas cuenta como hecha aunque no la marques (`index.html:1496` y `2073`).
4. Un check-in guardado sin sensación se lee como «buena» en Progreso (`index.html:3803`).
5. Media ronda de trote cuenta como ronda entera (`index.html:5031`).
6. En «Últimos 7 días», el punto del semáforo no tiene color (`index.html:368` y `4350`).

## Confirmado

Ya no quedan preguntas abiertas, tampoco del final de sesión.

- **Cómo se anotan los kilos:** «total» en remo unilateral, remo convergente y press inclinado en máquina. «Lado» en elevaciones laterales, 10 kg por mancuerna.
- **Mínimo de tres datos para el verde.** Si un día no escribes VFC o temperatura, la app te desaconsejará correr aunque te encuentres bien.
- **Fase 1 solo en cinta.** Una carrera de 8 rondas en la calle no la cierra.
- **Pulso sin banda = falta el dato.**
- **El RPE de la última ronda va aparte** del de toda la carrera.
- **La caminata de 1 minuto se comprueba** y solo cuentan rondas enteras.
- **Techos de la carrera limpia:** 138 de pulso y RPE 3, en `metas.running`.
- **Los umbrales de la maqueta son de ejemplo.** En la app se quedan los actuales; no se toca `SEMAFORO`.
