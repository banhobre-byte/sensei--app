# 01 · Sistema de diseño

Base auditada: `index.html`, versión `sensei-v73`. Paleta decidida por Fernando: **C · Cinturón negro**. Las opciones A y B quedan descartadas; el motivo está en `colores/OPCIONES.md`.

Los contrastes están calculados a mano con la fórmula WCAG 2 (±0,1). La pestaña «Colores» de `colores/comparador.html` los recalcula en el móvil. Si algo no coincide, vale lo que diga ella.

## 1. Auditoría de lo que hay

**Funciona y se queda**
- Space Grotesk en titulares y cifras.
- Los tres avatares. Son lo más reconocible de la app.
- El modo sesión (`.sm-*`) y la portada (`.hoy-*`): botones de 48 a 68 px y jerarquía clara.
- El descanso a pantalla completa, con el objetivo de la siguiente serie en grande.

**Falla**

| Problema | Dónde | Efecto |
|---|---|---|
| 33 tamaños de letra distintos (8 a 104 px) | Todo el CSS | No hay jerarquía estable |
| 14 radios distintos (3 a 24 px) | Todo el CSS | Cada módulo parece de otra app |
| Botones ✓ y RP de 28 × 28 px | `.check-btn`, `.rp-btn` | Difíciles de acertar con la mano cansada |
| Ajustes de 30 × 30 px | `.settings-icon-btn` | Igual, y además escondidos en Rutinas |
| Dorado apagado como texto: 3,7:1 | `.rest-tag`, `.ex-compare`, `.nu-kcal-tag` | No llega a 4,5:1 |
| Borde de los campos: 1,2:1 | Todos los `input` | El campo casi no se distingue |
| El amarillo del semáforo es el dorado de los botones | `.ci-dot.amarillo` | «Precaución» y «pulsa aquí» son iguales |
| Emojis como iconos | Cabeceras y modales | Cambian según el móvil |

## 2. Idea de marca: la cinta

Kimono blanco, cinturón negro. La cinta negra es **el** indicador de progreso: banda de 8 px con un círculo de 18 px en el punto donde estás. El círculo lleva el color de quien habla: Sensei naranja, Sempai azul, Itamae oliva.

Es un solo componente para la sesión, los objetivos, las kcal, la carrera y los 10 km.

## 3. Color

### 3.1 Paleta C (toda la app)

| Token | Hex | Uso | Contraste |
|---|---|---|---|
| `fondo` | #f1f3f5 | Fondo de pantalla | — |
| `sup-1` | #ffffff | Tarjetas, campos, opción marcada | — |
| `sup-2` | #e7eaee | Botón secundario, opción sin marcar | — |
| `sup-3` | #d3d8de | Pulsado, deshabilitado, pista de la cinta | — |
| `linea` | #d3d8de | Separadores decorativos | — |
| `borde` | #6b737d | Borde de todo lo que se toca | 4,8 en tarjeta · 4,0 en campo |
| `accion` | #14161a | Botón principal | 16,3 sobre fondo |
| `accion-pulsado` / `accion-canto` | #3a3f47 / #5c646e | Botón hundido / su canto | — |
| `tinta` | #ffffff | Letra del botón principal | 18,1 |
| `secundario` | #2f3fa0 | Enlaces, foco, ejercicio recién movido | 8,1 sobre fondo |
| `texto` | #14161a | Texto principal | 16,3 sobre fondo |
| `texto-2` | #3d434b | Texto secundario | 10,0 en tarjeta |
| `texto-3` | #565d66 | Notas, pestaña inactiva | 6,7 en tarjeta · 5,5 en campo |
| `sensei` | #b84a00 | Círculo, borde del avatar, gráficos de fuerza | 5,2 en tarjeta |
| `sempai` | #1c5fb0 | Lo mismo, en running | 6,3 en tarjeta |
| `itamae` | #4d6900 | Lo mismo, en nutrición | 6,3 en tarjeta |

Los tres colores de avatar dan 3,6 · 4,4 · 4,4 sobre la pista de la cinta. AA pide 3 en elementos gráficos.

### 3.2 C de noche (solo mientras corres)

La pantalla está encendida más de una hora. Un fondo oscuro deslumbra menos y, si la pantalla es OLED, gasta menos batería. Vuelve a la C clara al terminar.

| Token | Hex | Contraste |
|---|---|---|
| `fondo` / `sup-1` / `sup-2` / `sup-3` | #0e1013 / #181b20 / #22262d / #333942 | — |
| `texto` | #f1f3f5 | 17,1 en fondo · 15,5 en tarjeta |
| `texto-2` | #c5cbd3 | 11,7 en fondo · 10,6 en tarjeta |
| `texto-3` | #9aa3ae | 7,5 en fondo · 6,8 en tarjeta · 5,9 en campo |
| `borde` | #7b8591 | 5,1 en fondo · 4,6 en tarjeta · 4,1 en campo |
| `accion` y su letra | #f1f3f5 / #14161a | 17,1 en fondo · letra 16,3 |
| `secundario` | #b9c4ff | 10,2 en tarjeta |
| `sempai` | #6db1ff | 8,5 en fondo · 5,2 en la pista |
| Éxito / fondo | #7fd6a0 / #12301f | 8,2 |
| Aviso / fondo | #ffd166 / #33290f | 9,9 |
| Error / fondo | #ff9f94 / #3a1a1c | 7,9 |

El botón principal se invierte: blanco con letra negra. El azul de Sempai se aclara porque #1c5fb0 no se leería sobre negro.

**Su punto débil es el sol.** Con la estimación de `OPCIONES.md`, el texto atenuado baja a 2,2, frente a 3,3 en la C clara. Por eso en Running nada importante usa `texto-3`.

### 3.3 Estados

Siempre color + icono + palabra. Nunca solo color.

| Estado | Texto | Fondo | Icono | Contraste |
|---|---|---|---|---|
| Bien | #17663a | #e0f3e6 | ✓ | 6,0 |
| Aviso | #704e00 | #fff0c2 | Triángulo | 6,7 |
| Mal | #b3201f | #fde7e5 | Círculo con raya | 5,6 |
| Sin semáforo | #3d434b | Tarjeta | Persona | 10,0 |
| Faltan datos | #3d434b | Tarjeta, o #e7eaee en un aviso | Triángulo | 10,0 en tarjeta |
| Mantenimiento | #3d434b | #e7eaee | Gráfica | Los del aviso gris |

- **Dos grises, dos iconos.** Persona: solo hay sensación. Triángulo: lo medido está en rango, pero falta el mínimo.
- **El triángulo gris no es un aviso amarillo.** Cambian el color y la palabra.
- **Con 1 o 2 datos fuera es amarillo aunque falten datos:** «Amarillo · faltan datos · 2 de 5», con los colores del aviso.
- **Mantenimiento:** carrera en la calle o en otro terreno. Nunca en rojo: no es un fallo.
- **Por sensación:** mismo rojo o amarillo, con la palabra dentro: «Rojo por sensación · 0 de 5 datos».
- **Criterios de la carrera limpia:** ✓ verde «Cumple», círculo rojo «No cumple», triángulo gris «Falta el dato».

## 4. Botón, opción marcada y título: los tres negros

En la C, los tres comparten color. Se separan por **forma**, así que también se distinguen en gris o con daltonismo.

| | Fondo | Borde | Letra | Señal propia |
|---|---|---|---|---|
| **Botón principal** | Negro relleno | Canto inferior de 3 px | Space Grotesk 18-21, blanca | Es el **único** bloque negro. En sesión y running lleva icono |
| **Opción marcada** | Blanco | Negro, 3 px | Roboto 700, negra | ✓ delante |
| **Opción sin marcar** | Gris #e7eaee | Gris, 1 px | Roboto 600, gris oscura | Sin ✓ |
| **Título** | Ninguno | Ninguno | Space Grotesk 20-28, negra | Nunca lleva caja |
| **Enlace** | Ninguno | Ninguno | Azul #2f3fa0, subrayado | Subrayado |

- **Regla corta:** relleno negro = pulsa. Borde grueso con ✓ = elegido. Sin caja = se lee.
- **Por qué la opción no va rellena:** «RIR 2» marcado y «Hecha» salen cerca. Con los dos en negro parecerían dos botones.
- **Contraste:** letra del botón 18,1; texto de la opción marcada 18,1; su borde sobre blanco 18,1.
- **Cuándo no hay botón principal:** entrenar en rojo y correr fuera del verde. El botón pasa a secundario, dice «igualmente» y lleva el motivo encima.
- **Excepción:** en las pestañas de Progreso no cabe el ✓. Quedan el borde grueso y la negrita. El interruptor encendido sí va en negro, pero su forma no se confunde con un botón.

## 5. Tipografía

**Titulares y cifras:** Space Grotesk 700. **Cuerpo:** Roboto del sistema, 400 y 600. Cifras con `tabular-nums`.

| Papel | Tamaño | Uso |
|---|---|---|
| `crono` | 96 (72 si el alto es ≤ 700 px) | Descanso, segundos y running |
| `cifra` | 44 | Kilos, repeticiones, objetivo |
| `t1` / `t2` / `t3` | 28 / 20 / 16 | Pantalla / tarjeta / fila |
| `cuerpo` / `sm` / `xs` | 16 / 14 / 12 | Texto / apoyo / notas |

Los controles usan además 15, 17, 18, 19 y 21 px. 12 px es el mínimo y nunca lleva un dato imprescindible.

## 6. Espacio, radio y sombra

- **Espaciado:** 4 · 8 · 12 · 16 · 24 · 32 px. Margen lateral y separación entre tarjetas, 16.
- **Radios:** 12 (campos y opciones) · 16 (tarjetas y botones) · 24 (hojas).
- **Sombras:** canto de botón, hoja y aviso. Las tarjetas no llevan.
- **Zona táctil:** 48 px mínimo; 56 en +/− y esfuerzo; 68 en el principal de sesión y running.

## 7. Componentes

| Componente | Medidas |
|---|---|
| Botón principal `.btn.p` | 56 px, radio 16. Uno por bloque |
| Botón XL `.btn.xl` | 68 px. Sesión y running |
| Botón secundario `.btn.s` | 52 px, `sup-2`, borde |
| Botón de texto `.btn.t` / `.enlace` | 48 px, azul subrayado |
| Botón de peligro `.btn.g` | 52 px. Solo quitar o descartar |
| Opciones `.seg` / `.op` | 48 px (56 en RIR), separación 6. También el terreno: Cinta · Calle · Otro |
| Contador `.num` | Cifra 44 en caja de 76, con − y + de 56 |
| Serie marcada `.chip` | 48 px. Tocarla abre «Corregir serie» |
| Fila de serie `.set-row` | Casillas y botón de 48 px de alto |
| Orden `.ex-toolbar` | Subir · Bajar · Hacer ahora, 48 px |
| Mandos de descanso `.mandos` | −15 s · +15 s · Empezar ya, 52 px |
| Hoja `#hoja` | Alto máximo 88 %, radio 24 |
| Barra inferior `#tabs` | 68 px, 5 pestañas. Activa: raya negra de 4 px y negrita |

**Clases que el motor necesita.** `.exercise`, `.ex-name`, `.ex-meta`, `.set-row` y `.check-btn` siguen en Rutinas. Cada `.set-row` conserva dos `input` (kilos, repeticiones) y un `select` con «RIR 2». Las repeticiones con pausa se escriben «7+2».

## 8. Estados de los controles

| Estado | Cómo se ve |
|---|---|
| Pulsado | Baja 3 px, pierde el canto y cambia de tono. 70 ms |
| Foco | Contorno azul de 3 px |
| Deshabilitado | #d3d8de con letra #565d66 (4,6), sin canto |
| Error | Borde rojo y frase que dice cómo arreglarlo |
| Objetivo sin hacer | Texto gris «obj. 12» dentro de la casilla |
| Serie hecha | Verde, ✓ y la palabra «Hecha» |
| Sin dato | «Sin anotar», «Sin dato» o «Faltan datos». Nunca un cero ni un valor supuesto |
| Orden repetido | Otro toque a 24 px o menos, antes de 1,2 s, mueve el mismo ejercicio. No se ve |
| Bloqueo antidoble toque | 700 ms sin aceptar toques al cambiar de pantalla. No se ve |
| Cargando / vacío / sin conexión | Bloques con brillo / avatar + frase + botón / franja gris |

## 9. Gráficos

- Fuerza en naranja, running en azul, nutrición en oliva, cuerpo en gris oscuro.
- Barra elegida: rellena. Las demás: blancas con borde de 2 px del mismo color. Así todas mantienen el contraste, algo que se perdía al aclararlas.
- Líneas de 3 px; el punto elegido mide 14 px.
- Meta: línea negra discontinua, con su valor escrito arriba.
- Un toque escribe el valor. «Ver los datos» abre la tabla.

## 10. Equivalencia con el CSS actual

| Ahora | Pasa a |
|---|---|
| `--bg`, `--bg-card`, `--bg-card-2` | `--fondo`, `--sup-1`, `--sup-2` |
| `--line` en campos | `--borde` |
| `--gold` como fondo de botón | `--accion` |
| `--gold` como texto o progreso | `--texto`, o el color del avatar |
| #0d0d0d como letra sobre dorado | `--tinta`, ahora blanca. Hay que separarlo del fondo uno a uno |
| `.save-btn`, `.rc-start-btn`, `.hoy-start`, `.sm-done`, `.int-main-btn` | `.btn.p` |
| `.modal-btn.close`, `.sm-sec`, `.rest-reset-btn` | `.btn.s` o `.btn.t` |
| `.modal-card` | `#hoja` |
| `.nu-btn`, `.pg-tabs button`, `.sm-rir button` | `.op` |
| `.sm-segs`, `.hoy-goal-bar`, `.macro-bar-track`, `.int-bar` | `.cinta` |
