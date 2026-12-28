# Resumen del rediseño de Sensei

**Para verlo:** abre `prototipo.html` en el móvil. Entra directo en Hoy, con datos inventados. En Ajustes › «Estados del prototipo» hay atajos en cuatro grupos: general, semáforo, «Hoy toca running» y fase 1 de 10 km.

Los ocho arreglos y las cuatro decisiones, punto por punto, están en `07-cambios-revision.md`, apartado 1.

## Decidido

- **Color C, Cinturón negro.** A y B, descartadas. Running usa una versión oscura.
- **Rutinas se queda.** Ordenar: Subir, Bajar y «Hacer ahora», de un toque.
- **Nutrición es pantalla principal**, de uso diario.
- **Si falta un dato, se deja vacío.**
- **Semáforo solo con sensación.** Mal: «Rojo por sensación · 0 de 5 datos». Regular: amarillo. Bien: gris, «Solo sensación, sin semáforo».
- **Fase 1 de 10 km:** se completa con una carrera limpia de 10'/1' × 8. Sin pulso o sin RPE, «Faltan datos».
- **Kcal de los equivalentes:** en un campo aparte de `nutrition.json`. Lo que no se pueda estimar, «sin dato».
- **Nutrición se subirá a sensei-data**, agrupada y solo desde el cambio. El texto para Itamae queda como respaldo.

## Los tres cambios de mayor impacto

1. **La app deja de rellenar datos.** El verde pide VFC, pulso en reposo y temperatura; si no, «Faltan datos». El plan enseña el objetivo, no el resultado. Ningún alimento, motivo ni esfuerzo viene elegido.
2. **Entrenar con manos sudadas.** Botones de 48 px o más, esfuerzo en el descanso y protección contra el doble toque.
3. **Correr con criterio.** Solo en verde; si no, aviso y botón secundario. La fase 1 enseña qué criterios cumples y cuáles no.

## Qué se mantiene

- «Hecha: 100 kg × 12», la barra fija, Ajustes a la vista y «Empezar sesión» antes de la lista.
- «Ninguna» en molestias.
- Los avatares, Space Grotesk, el crono por hora real y los pasos de 0,5 y 2,5 kg.
- Las clases y formatos que lee el motor: `.exercise`, `.set-row`, `.ex-name`, «RIR 2» y «7+2».

## Lo que debes saber

- **Nadie ha ejecutado el prototipo todavía.** No tenía permiso, ni para comprobar la sintaxis. Lo he revisado leyéndolo, y eso no detecta todos los fallos. Hay que abrirlo antes de darlo por bueno.
- **Sin VFC y temperatura no hay verde, y hoy se escriben a mano.** No llegan por intervals.icu (`index.html:2231`).
- **Tu historial cambiará de aspecto.** Los verdes antiguos sin el mínimo pasarán a «Faltan datos». También las carreras «limpias» en las que no consta si hubo molestias.
- **Una copia hoy no permite volver atrás.** Al importarla se mezcla con lo que hay. Antes de tocar datos hacen falta una restauración que sustituya y una versión de pruebas aislada: `07`, punto 6.1.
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

## Preguntas para ti

Las tres anteriores ya están respondidas. Quedan dos:

1. **¿Te vale el mínimo de tres datos para el verde?** Si un día no escribes VFC o temperatura, la app te desaconsejará correr aunque te encuentres bien.
2. **¿La carrera limpia tiene que ser siempre en cinta?** Es lo que dice la decisión. Una de 8 rondas en la calle no cerrará la fase 1.
