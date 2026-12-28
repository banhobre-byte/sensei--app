# Opciones de color para Sensei

> ## Decidido: C · Cinturón negro
>
> Lo ha decidido Fernando. Su gimnasio está bien iluminado, que es justo donde la C rinde mejor.
>
> | Opción | Estado | Motivo |
> |---|---|---|
> | **C · Cinturón negro** | **Elegida** | El botón más visible (16,3) y el texto pequeño más legible con luz. Verde, amarillo y rojo solo significan estado |
> | A · Kaki | Descartada | El naranja del botón se parece al rojo del error (1,3 entre ellos) |
> | B · Hielo | Descartada | Está pensada para penumbra. Con sol, su texto atenuado baja a 2,3 frente a 3,3 |
>
> Se añade **C de noche**, solo para Running. Está al final. El análisis original sigue debajo sin cambios de fondo.

**Para verlas:** abre `comparador.html` en el móvil. Arriba cambias de paleta; debajo, entre Hoy, Sesión, Running y Colores. Al cambiar de paleta la página no se mueve, así comparas el mismo punto.

| | A · Kaki | B · Hielo | C · Cinturón negro | Actual |
|---|---|---|---|---|
| Fondo | Claro cálido | Azul noche | Claro neutro | Casi negro |
| Botón | Naranja quemado | Celeste | Negro | Dorado |
| Texto / fondo | 15,7 | 16,9 | 16,3 | 16,7 |
| Botón / fondo | 5,2 | 11,4 | **16,3** | 9,1 |
| Botón / fondo, con sol* | 2,8 | 3,0 | **4,0** | 2,5 |
| Texto atenuado / tarjeta, con sol* | **3,3** | 2,3 | **3,3** | 2,0 |
| Coste de cambio | Alto | Medio | Alto | Bajo |

**Recomiendo C · Cinturón negro.** El porqué está al final.

### Cómo están hechos los números

- **WCAG:** fórmula WCAG 2, calculada a mano; margen de ±0,1. AA pide 4,5 en texto y 3 en botones y bordes. La pestaña «Colores» los recalcula en tu móvil; si algo no coincide, vale lo que diga ella.
- ***Con sol** es una estimación mía, no una norma ni una medición. Supone 10.000 lux junto a una ventana, pantalla de 500 nits y un reflejo del 4,5 %. Sirve para comparar paletas entre sí.
- **«Actual»** es el oscuro/dorado con los ajustes de `01-sistema-diseno.md`, no la app tal cual está hoy.

**Fondo claro no equivale a leer mejor al sol.** El texto principal queda igual en las cuatro: entre 3,9 y 4,1 con sol. La diferencia está en el texto pequeño atenuado y en los botones.

---

## A · Kaki

**Concepto:** el naranja del pelo de Sensei, quemado hasta que se lee, sobre un fondo claro. Cálida y enérgica; es la heredera natural del dorado.

| Papel | Hex | | Papel | Hex |
|---|---|---|---|---|
| Fondo | #f4f1ee | | Texto principal | #1f1712 |
| Superficie 1 (tarjeta) | #ffffff | | Texto atenuado | #65594f |
| Superficie 2 (campo) | #f0ebe6 | | Éxito / fondo | #1d6a3a / #e4f3e8 |
| Línea | #ddd5cd | | Aviso / fondo | #755200 / #fdf1cd |
| Borde de lo que se toca | #85786d | | Error / fondo | #a3123f / #fde8ee |
| Acción / su letra | #b03f08 / #ffffff | | Sensei | #b03f08 |
| Secundario | #1f4e79 | | Sempai / Itamae | #17609a / #4f6b00 |

| Pareja | Ratio | AA |
|---|---|---|
| Texto / fondo | 15,7 | Cumple |
| Texto atenuado / tarjeta | 6,8 | Cumple |
| Botón / fondo | 5,2 | Cumple |
| Letra del botón / botón | 5,9 | Cumple |
| Borde / tarjeta | 4,3 | Cumple |
| Éxito · Aviso · Error, cada uno en su fondo | 5,8 · 6,3 · 6,6 | Cumple |

**Qué cambia:** de oscuro a claro y de dorado a naranja oscuro. Mantiene la calidez.

**Qué se pierde:**
- El botón y el error se parecen: los dos son rojizos y de luminosidad casi igual (1,3 entre ellos). Con daltonismo rojo-verde, la confusión es mayor. Los salvan el icono y la palabra, no el color.
- Es la que tiene el botón menos contrastado en interior.
- Naranja quemado sobre claro es una combinación muy vista.

---

## B · Hielo

**Concepto:** azul noche con el celeste del pelo de Sempai. Fría y concentrada; el naranja de Sensei destaca más que ahora, por contraste.

| Papel | Hex | | Papel | Hex |
|---|---|---|---|---|
| Fondo | #0a1220 | | Texto principal | #eef4fc |
| Superficie 1 (tarjeta) | #121d30 | | Texto atenuado | #9dacc2 |
| Superficie 2 (campo) | #1a2740 | | Éxito / fondo | #86dba0 / #11301f |
| Línea | #2a3a57 | | Aviso / fondo | #ffd166 / #33290f |
| Borde de lo que se toca | #6f84a8 | | Error / fondo | #ff9f94 / #3a1a1c |
| Acción / su letra | #7cd4ff / #06121f | | Sensei | #ffab5e |
| Secundario | #b9c4ff | | Sempai / Itamae | #7cd4ff / #b5dd6b |

| Pareja | Ratio | AA |
|---|---|---|
| Texto / fondo | 16,9 | Cumple |
| Texto atenuado / tarjeta | 7,3 | Cumple |
| Botón / fondo | 11,4 | Cumple |
| Letra del botón / botón | 11,4 | Cumple |
| Borde / tarjeta | 4,4 | Cumple |
| Éxito · Aviso · Error, cada uno en su fondo | 8,6 · 9,9 · 7,9 | Cumple |

**Qué cambia:** el tono de todo, pero sigue siendo oscura. El amarillo queda solo para avisos, algo que hoy se confunde con el dorado.

**Qué se pierde:**
- Personalidad: azul oscuro con celeste recuerda a muchas apps de tecnología y deporte.
- El celeste ya es de Sempai. Si todos los botones son suyos, Sensei pierde protagonismo.
- El azul de running (#3987e5) choca con el del botón; habría que darle otro color en los gráficos.
- En Nutrición es la menos apetecible.
- Resuelve poco el sol: el texto atenuado sube de 2,0 a 2,3.

---

## C · Cinturón negro (ELEGIDA)

**Concepto:** kimono blanco, cinturón negro. La interfaz va en blanco y negro, y el único color de marca es el de quien te habla: Sensei naranja, Sempai azul, Itamae verde oliva.

| Papel | Hex | | Papel | Hex |
|---|---|---|---|---|
| Fondo | #f1f3f5 | | Texto principal | #14161a |
| Superficie 1 (tarjeta) | #ffffff | | Texto atenuado | #565d66 |
| Superficie 2 (campo) | #e7eaee | | Éxito / fondo | #17663a / #e0f3e6 |
| Línea | #d3d8de | | Aviso / fondo | #704e00 / #fff0c2 |
| Borde de lo que se toca | #6b737d | | Error / fondo | #b3201f / #fde7e5 |
| Acción / su letra | #14161a / #ffffff | | Sensei | #b84a00 |
| Secundario | #2f3fa0 | | Sempai / Itamae | #1c5fb0 / #4d6900 |

| Pareja | Ratio | AA |
|---|---|---|
| Texto / fondo | 16,3 | Cumple |
| Texto atenuado / tarjeta | 6,7 | Cumple |
| Botón / fondo | 16,3 | Cumple |
| Letra del botón / botón | 18,1 | Cumple |
| Borde / tarjeta | 4,8 | Cumple |
| Éxito · Aviso · Error, cada uno en su fondo | 6,0 · 6,7 · 5,6 | Cumple |
| Sensei · Sempai · Itamae / fondo | 4,7 · 5,7 · 5,7 | Cumple |

**Qué cambia:** la cinta de progreso pasa a ser una cinta negra de verdad, con el círculo del color de cada avatar. El botón no comparte color con ningún estado, así que verde, amarillo y rojo solo significan eso.

**Qué se pierde:**
- El dorado y el ambiente nocturno, que hoy hacen reconocible la app. En los avatares el dorado se conserva.
- Calidez: es la más sobria. Si los avatares se ven poco, puede quedar fría.
- Botón, opción marcada y titulares son todos negros. **Resuelto en la revisión:** el botón es el único bloque negro relleno; la opción marcada es blanca con borde de 3 px y ✓; el título nunca lleva caja. Detalle en `01-sistema-diseno.md`, punto 4.
- El oliva de Itamae y el verde de éxito son parientes. El oliva no debe usarse en mensajes.

**Contra de A y C, por ser claras:** deslumbran más en un gimnasio en penumbra o de noche, y en pantallas OLED gastan más batería que un fondo oscuro.

---

## Coste de cambio

Lo que he contado en la app:

- `index.html` tiene 10 variables de color generales y 6 más en Progreso, pero también **128 colores de seis cifras** en total. Unos 110 están escritos fuera de esas variables, así que cambiar solo las variables no basta.
- #0d0d0d aparece 28 veces, como fondo y como letra sobre dorado. Son dos papeles distintos: en C la letra del botón es blanca, así que hay que separarlos uno a uno.
- El fondo oscuro está además en `manifest.json`, `capacitor.config.json` y el fondo del icono de Android. Para que cambie en el móvil hay que generar otra vez la app de Android.

| Opción | Qué obliga a hacer |
|---|---|
| **B** (medio) | Cambiar valores. Los degradados y velos oscuros se retocan, pero la lógica sirve |
| **A y C** (alto) | Lo anterior, más invertir velos, degradados y sombras, y revisar gráficos, calendario y descanso pantalla a pantalla |

Si aplicas el rediseño, hay que pasar por casi todos esos sitios igualmente. Hacer el color a la vez sale mucho más barato que hacerlo después.

---

## Mi recomendación: C · Cinturón negro

1. **Botón que se encuentra sin buscarlo.** 16,3 sobre el fondo, frente a 9,1 del dorado. Con sol, 4,0 frente a 2,5: la mejor de las cuatro.
2. **Lo pequeño se lee.** «Última vez: 12 · 12 · 11 · 10» es lo que consultas en cada serie. Con sol pasa de 2,0 a 3,3.
3. **Los colores dejan de competir.** Hoy el dorado es botón y casi aviso. En A, el botón se acerca al error. En C no pasa.
4. **Sale de Sensei.** Cinta negra y tres personajes a color ya estaban en los avatares. Quitar el dorado no obliga a inventar otra marca.

**Cuándo no la elegiría:** si entrenas casi siempre de noche o con poca luz. Entonces, B. Y si el sol no te molesta hoy, el dorado con los ajustes del rediseño cumple AA y es lo más barato: nada en los datos obliga a cambiarlo.

**A queda tercera** por el parecido entre su botón y el error.

### La decisión que te dejé (ya respondida: con luz, C)

**¿Dónde entrenas de verdad: con luz fuerte o en penumbra?** Con luz, C. En penumbra, B. Para salir de dudas, abre el comparador en tu gimnasio, en Sesión, con el brillo habitual y el móvil en el banco. Quédate con la que leas antes.

No propongo de entrada tener las dos, clara y oscura: duplica la revisión de cada pantalla. Puede venir después. **Actualización:** la oscura se limita a una sola pantalla, Running.

---

## C de noche · solo Running

**Concepto:** la misma cinta, con las luces apagadas. Se activa al empezar a correr y se va al terminar.

**Por qué:** la pantalla está encendida más de una hora y se mira de reojo. En oscuro deslumbra menos y, en pantallas OLED, gasta menos batería.

| Papel | Hex | | Papel | Hex |
|---|---|---|---|---|
| Fondo | #0e1013 | | Texto principal | #f1f3f5 |
| Superficie 1 (tarjeta) | #181b20 | | Texto secundario / atenuado | #c5cbd3 / #9aa3ae |
| Superficie 2 (campo) | #22262d | | Éxito / fondo | #7fd6a0 / #12301f |
| Línea y pista de la cinta | #333942 | | Aviso / fondo | #ffd166 / #33290f |
| Borde de lo que se toca | #7b8591 | | Error / fondo | #ff9f94 / #3a1a1c |
| Acción / su letra | #f1f3f5 / #14161a | | Sempai (trote y cinta) | #6db1ff |
| Secundario | #b9c4ff | | Sensei / Itamae | #ff9a4d / #b5dd6b |

| Pareja | Ratio | AA |
|---|---|---|
| Texto / fondo | 17,1 | Cumple |
| Texto secundario / fondo | 11,7 | Cumple |
| Texto atenuado / tarjeta | 6,8 | Cumple |
| Botón / fondo | 17,1 | Cumple |
| Letra del botón / botón | 16,3 | Cumple |
| Borde / tarjeta · campo | 4,6 · 4,1 | Cumple |
| Azul de Sempai / fondo · pista de la cinta | 8,5 · 5,2 | Cumple |
| Éxito · Aviso · Error, cada uno en su fondo | 8,2 · 9,9 · 7,9 | Cumple |

**Con sol*:** texto y botón sobre el fondo, 4,1. Texto atenuado sobre tarjeta, 2,2.

**Contras:**
- Al sol, el texto pequeño se lee peor que en la C clara (2,2 frente a 3,3). Por eso la fase, la velocidad y el crono van grandes y en blanco, y lo pequeño usa el texto secundario.
- El cambio de claro a oscuro se nota al entrar y al salir.
- Son unos 20 colores más que mantener, aunque solo en una pantalla.

## Dónde ver la C aplicada

| Pantalla | Dónde | Qué mirar |
|---|---|---|
| Descanso | `prototipo.html` › Empezar sesión › Hecha | Opción marcada frente a botón |
| Running | `prototipo.html` › Ajustes › Estados del prototipo › «Hoy toca running» › «En verde» › Empezar carrera | C de noche |
| Semáforo | `prototipo.html` › Ajustes › Estados del prototipo › «Semáforo en Hoy» | Verde, amarillo (también «Amarillo · faltan datos · 2 de 5»), rojo y los dos grises: «Solo sensación, sin semáforo» y «Faltan datos» |
| Carrera limpia | `prototipo.html` › Ajustes › Estados del prototipo › «Fase 1 de 10 km» | Cumple, no cumple y falta el dato, con icono y palabra. En la calle, «Mantenimiento», en gris y nunca en rojo |
| Progreso | `prototipo.html` › Progreso | Barra elegida rellena, el resto con borde |
| Nutrición | `prototipo.html` › Nutrición | Oliva solo en cinta y gráfico |

## Lo que no está comprobado

- **No he visto ni el comparador ni el prototipo funcionando.** No tenía permiso para ejecutar código; están revisados leyéndolos.
- Los contrastes están calculados a mano. La pestaña «Colores» los recalcula en tu móvil.
- No he probado ninguna paleta en un gimnasio, corriendo ni con personas daltónicas.
- En el comparador, «¿Cómo estás hoy?» supone los 5 datos medidos y en rango, solo para ver los tres colores. Las reglas completas del semáforo son las del prototipo.
- En el comparador, la Sesión conserva el diseño de la primera entrega, con el esfuerzo en la misma pantalla. Sirve para comparar colores. El flujo bueno es el del prototipo.
