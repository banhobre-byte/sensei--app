# Resumen del rediseño de Sensei

**Para verlo:** abre `prototipo.html` en el móvil. Entra directo en Hoy, con datos inventados. En Ajustes › «Estados del prototipo» hay atajos: última serie, solo sensación, día de running, fase 2, sin registros, sin plan y error.

Los cambios de esta revisión, punto por punto, están en `07-cambios-revision.md`.

## Decidido

- **Color C, Cinturón negro.** A y B, descartadas. Running usa una versión oscura.
- **Rutinas se queda.** Ordenar: Subir, Bajar y «Hacer ahora», de un toque.
- **Nutrición es pantalla principal**, de uso diario.
- **Si falta un dato, se deja vacío.**

## Los tres cambios de mayor impacto

1. **La app deja de rellenar datos.** «Bien» sin medir no da verde. El plan enseña el objetivo, no el resultado. Ningún alimento, motivo ni esfuerzo viene elegido.
2. **Entrenar con manos sudadas.** Botones de 48 px o más, esfuerzo en el descanso y protección contra el doble toque.
3. **Saber qué falta para los 10 km.** Fase 1, minutos de trote hasta 10'/1' × 8. Fase 2, distancia continua.

## Qué se mantiene

- «Hecha: 100 kg × 12», la barra fija, Ajustes a la vista y «Empezar sesión» antes de la lista.
- «Ninguna» en molestias.
- Los avatares, Space Grotesk, el crono por hora real y los pasos de 0,5 y 2,5 kg.
- Las clases y formatos que lee el motor: `.exercise`, `.set-row`, `.ex-name`, «RIR 2» y «7+2».

## Lo que debes saber

- **Nadie ha ejecutado el prototipo todavía.** No tenía permiso para ejecutar código. Lo he revisado leyéndolo, y eso no detecta todos los fallos. Hay que abrirlo antes de darlo por bueno.
- **Simulado:** la alarma sobre otra app, GitHub, intervals.icu y abrir el proyecto desde el botón de dudas.
- **Las kcal de los cambios dependen de Itamae.** Hoy `nutrition.json` no trae kcal en los equivalentes. Sin ellas saldrá «sin dato».
- **Nutrición no se sube sola.** La app sube fuerza, running y check-in, pero no comidas (`index.html:3011-3030`). Si la usas a diario, vive solo en el móvil y en tus copias.
- **Los datos antiguos no se pueden limpiar del todo.** No hay forma de saber qué RIR, «Otro» o «No» pusiste tú y cuáles puso la app.
- **No he tocado ningún archivo de la app.**

## Errores de la app actual, aparte del diseño

1. El resumen copiado se titula siempre «Sesión»: busca un `<b>` que no existe (`index.html:1942`).
2. En Nutrición, tocar un día pasado abre el de la semana que viene (`index.html:1051`).
3. Una serie con repeticiones escritas cuenta como hecha aunque no la marques (`index.html:1496` y `2073`).
4. Un check-in guardado sin sensación se lee como «buena» en Progreso (`index.html:3803`).

## Tres preguntas para ti

1. **¿Qué es «completar» 10'/1' × 8?** He puesto una carrera con las ocho rondas. La app ya distingue carreras «limpias» (pulso y RPE bajo un techo, sin molestias). ¿Exigimos que sea limpia?
2. **¿Te vale que «Mal» sin datos ya no dé rojo?** Es lo que se deduce de tu regla. Queda en gris, con «Valora descansar».
3. **¿Le pides a Itamae las kcal de cada equivalente?** Sin eso, el recálculo casi nunca tendrá número.
