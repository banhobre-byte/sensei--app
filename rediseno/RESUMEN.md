# Resumen del rediseño de Sensei

**Para verlo:** abre `prototipo.html` en el móvil y pulsa «Probar con un ejemplo». En Ajustes › «Estados del prototipo» están el primer uso, los vacíos, la carga, el error y sin conexión.

## Los tres cambios de mayor impacto

1. **La app deja de rellenar datos por ti.** Hoy un check-in vacío sale verde, Nutrición da todo por comido y el RIR del plan se guarda como real. En la propuesta, lo que no marcas queda vacío.
2. **Una sola forma de entrenar.** Barra fija con cuatro secciones, «Empezar sesión» arriba y un botón que dice lo que guarda: «Hecha: 100 kg × 12». Rutinas pasa a ser la tira de semana de Hoy.
3. **Un sistema visual único.** De 33 tamaños de letra y 14 radios a una escala corta y 4 radios. Botones de 48 px o más y la «cinta» de los avatares como indicador de progreso en toda la app.

## Qué se mantiene

- Fondo oscuro, dorado #e0a83e, Space Grotesk y los tres avatares.
- El descanso a pantalla completa con la siguiente serie en grande.
- Los umbrales del semáforo, los pasos de 0,5 y 2,5 kg y las cuatro pestañas de Progreso.
- El registro en RIR. Se añade su equivalente en RPE.
- El crono que sobrevive al cierre de la app.

## Qué cambia

| Antes | Después |
|---|---|
| Sin bienvenida | Una pantalla, tres salidas |
| Check-in de 6 campos | Un toque; los datos, opcionales |
| Ajustes escondidos en Rutinas | Pestaña propia |
| Resumen para copiar | Mejoras, series y kilos |
| Nutrición con «Guardar» y sin ayer | Se guarda al tocar; Ayer y Hoy |
| Permiso de avisos sin explicar | Pregunta antes, con motivo |

## Lo que debes saber

- **No he podido abrir ni ejecutar el prototipo.** Aquí no hay navegador y la comprobación de sintaxis necesitaba una aprobación que no tenía. Está revisado leyendo el código. Ábrelo antes de darlo por bueno.
- **Es una maqueta.** Las cargas salen de tu plantilla; las marcas anteriores, los gráficos y el pulso son inventados. La conexión y los avisos están simulados. El botón «atrás» de Android no cierra las hojas.
- **No incluye todo.** Faltan la voz, el metrónomo, intervals.icu, editar la carrera, reordenar ejercicios, cambiar de semana y el control de los viernes. Hay que conservarlos al llevarlo a la app.
- **No he tocado ningún archivo de la app.**

## Tres errores de la app actual, aparte del diseño

1. El resumen copiado se titula siempre «Sesión», nunca «Tracción»: busca un `<b>` que no existe (`index.html:1942`).
2. En Nutrición, tocar un día pasado abre el de la semana que viene (`index.html:1051`).
3. La proteína sin responder se guarda como «No» (`index.html:3495`).

## Tres decisiones tuyas

1. ¿Aceptas un toque más por serie para que el esfuerzo sea real?
2. ¿Cómo medimos la meta de los 10 km: distancia seguida o minutos de trote?
3. ¿Usa Itamae el motivo de lo que comes fuera del plan? Lo he quitado.
