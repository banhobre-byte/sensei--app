# 01 · Sistema de diseño

Base auditada: `index.html`, versión `sensei-v73`. Los contrastes están calculados a mano con la fórmula WCAG 2 y son aproximados (±0,1).

## 1. Auditoría de lo que hay

**Funciona y se queda**
- Fondo casi negro con dorado. El texto principal da 15,6:1 sobre tarjeta y el dorado, 8,6:1.
- Space Grotesk en titulares y cifras.
- Los tres avatares. Son lo más reconocible de la app.
- El modo sesión (`.sm-*`) y la portada (`.hoy-*`): botones de 48 a 68 px y jerarquía clara.
- El objetivo de la siguiente serie, en grande durante el descanso.

**Falla**

| Problema | Dónde | Efecto |
|---|---|---|
| 33 tamaños de letra distintos (8 a 104 px, con medios píxeles) | Todo el CSS | No hay jerarquía estable |
| 14 radios distintos (3 a 24 px) | Todo el CSS | Cada módulo parece de otra app |
| Botones ✓ y RP de 28 × 28 px | `.check-btn`, `.rp-btn`, líneas 217-221 | Difíciles de acertar con la mano cansada |
| Ajustes de 30 × 30 px | `.settings-icon-btn`, línea 34 | Igual, y además escondidos en Rutinas |
| `--gold-dim` #8a6c2f como texto: 3,7:1 | `.rest-tag`, `.ex-compare`, `.nu-kcal-tag` | No llega a 4,5:1 en letra de 11-12 px |
| `--red` #c1503f como texto: 3,9:1 | Aviso del control corporal | No llega a 4,5:1 |
| Borde #2b2823 en campos: 1,2:1 | Todos los `input` | El campo casi no se distingue |
| El amarillo del semáforo es el dorado de los botones | `.ci-dot.amarillo` | «Precaución» y «pulsa aquí» son iguales |
| Emojis como iconos (⚙️ 📤 💬 ⚡ 📊) | Cabeceras y modales | Cambian según el móvil |
| Pulsar = bajar la opacidad a 0,85 | `.save-btn`, `.sm-done` | Poca respuesta física |

Conviven dos lenguajes: el nuevo (portada, modo sesión, progreso) y el antiguo (Rutinas, Nutrición, modales). La propuesta extiende el nuevo y retira el antiguo.

## 2. Idea de marca: la cinta

Los avatares de sensei e itamae llevan una cinta negra con un círculo dorado. Esa forma pasa a ser **el** indicador de progreso: una banda de 8 px con un círculo dorado de 18 px en el punto donde estás.

Sustituye a los segmentos del modo sesión, a las barras de objetivos, a la barra de kcal y a la de running. Es un solo componente, sale de lo que ya existe y ningún indicador genérico se le parece.

## 3. Color

| Token | Hex | Uso | Contraste sobre `sup-1` |
|---|---|---|---|
| `fondo` | #0d0d0d | Fondo de pantalla | — |
| `sup-1` | #161513 | Tarjetas, hojas, barra inferior | — |
| `sup-2` | #1c1a17 | Campos y botones secundarios | — |
| `sup-3` | #2b2823 | Pulsado, deshabilitado, pista de la cinta | — |
| `linea` | #2b2823 | Separadores decorativos | 1,2:1 |
| `borde` **nuevo** | #6f675b | Borde de todo lo que se toca | 3,3:1 |
| `oro` | #e0a83e | Acción principal, selección, cinta | 8,6:1 |
| `oro-pulsado` **nuevo** | #c48f2e | Botón principal hundido | — |
| `oro-canto` | #8a6c2f | Canto del botón y borde. **Nunca texto** | 3,7:1 |
| `oro-velo` **nuevo** | #241c0e | Fondo de la tarjeta principal | — |
| `tinta` | #0d0d0d | Texto sobre dorado (9,1:1) | — |
| `texto` | #f2ede2 | Texto principal | 15,6:1 |
| `texto-2` | #c9c3b6 | Texto secundario | 10,4:1 |
| `texto-3` | #9a9488 | Notas y pestaña inactiva | 6,1:1 |

**Estados.** Siempre color + icono + palabra, nunca solo color.

| Estado | Texto | Fondo | Icono |
|---|---|---|---|
| Bien | #8fc98f | #16221a | ✓ |
| Aviso **cambia** | #f2cf63 | #241d10 | Triángulo |
| Mal | #f0a090 | #261512 | Círculo con raya |

#5c8a5c y #c1503f quedan para rellenos y bordes. El azul #3987e5 es solo de running, en gráficos y en su cinta; nunca en botones.

## 4. Tipografía

**Titulares y cifras:** Space Grotesk 700. **Cuerpo:** Roboto del sistema, 400 y 600. Todas las cifras con `tabular-nums`; desaparece la monoespaciada.

| Papel | Tamaño / línea | Uso |
|---|---|---|
| `crono` | 96 / 96 (72 si alto ≤ 700 px) | Descanso y running |
| `cifra` | 44 / 46 | Kilos, repeticiones, objetivo |
| `t1` | 28 / 31 | Título de pantalla |
| `t2` | 20 / 24 | Título de tarjeta |
| `t3` | 16 / 21, peso 600 | Nombre de ejercicio, fila |
| `cuerpo` | 16 / 23 | Texto |
| `sm` | 14 / 20 | Apoyo |
| `xs` | 12 / 16 | Pestañas, notas. Es el mínimo |

Los controles usan además 15, 17, 18 y 21 px. El 40 aparece solo en la bienvenida.

## 5. Espacio, radio y sombra

- **Espaciado:** 4 · 8 · 12 · 16 · 24 · 32 px. Margen lateral, 16. Entre tarjetas, 16.
- **Radios:** 8 (etiquetas) · 12 (campos y opciones) · 16 (tarjetas y botones) · 24 (hojas).
- **Sombras, solo tres:** canto de botón `0 3px 0`; hoja `0 -12px 32px rgba(0,0,0,.6)`; aviso `0 8px 24px rgba(0,0,0,.6)`. Las tarjetas no llevan.
- **Zona táctil:** 48 px mínimo. En sesión, 56 px en +/− y 68 px en el principal.

## 6. Componentes

| Componente | Medidas |
|---|---|
| **Botón principal** `.btn.p` | 56 px de alto, radio 16, Space Grotesk 18. Uno por bloque |
| **Botón XL** `.btn.xl` | 68 px, letra 21. Solo en bienvenida, sesión y running |
| **Botón secundario** `.btn.s` | 52 px, `sup-2`, borde `borde` |
| **Botón de texto** `.btn.t` | 48 px, sin fondo |
| **Botón de peligro** `.btn.g` | 52 px, fondo #261512. Solo para borrar o descartar |
| **Opciones** `.seg` / `.op` | 48 px, separación 6. Marcada: fondo dorado y tinta |
| **Campo** `.campo` | Etiqueta 14, caja de 52 px, pista o error debajo |
| **Contador** `.num` | Cifra 44 en caja de 76 px, con − y + de 56 px |
| **Cinta** `.cinta` | Banda de 8 px, círculo de 18 px |
| **Hoja inferior** `#hoja` | Alto máximo 88 %, radio 24, entra en 0,2 s |
| **Aviso** `#toast` | Fondo #f2ede2, letra 15, dura 2,6 s. Arriba durante la sesión |
| **Barra inferior** `#tabs` | 68 px, 4 pestañas, icono 24 y letra 12 |
| **Interruptor** `.sw` | 52 × 32 px; toda la fila es pulsable |

Iconos: un solo trazo de 2 px, caja de 24, puntas redondas. Son los SVG que ya usa la portada. Fuera emojis de botones y títulos.

## 7. Estados

| Estado | Cómo se ve |
|---|---|
| Reposo | Botón con canto inferior de 3 px |
| Encima (ratón) | Principal #eab755; secundario #2b2823 |
| Pulsado | Baja 3 px, pierde el canto y se oscurece. 70 ms. En contadores y opciones, vibración de 12 ms |
| Foco | Contorno #f2ede2 de 3 px; en campos, borde dorado |
| Seleccionado | Fondo dorado, texto tinta, `aria-pressed="true"` |
| Deshabilitado | Fondo #2b2823, texto #9a9488, sin canto |
| Error | Borde #f0a090 y frase debajo que dice cómo arreglarlo |
| Cargando pantalla | Bloques con la forma del contenido y brillo de 1,4 s |
| Cargando botón | Giro de 18 px + «Comprobando…», deshabilitado |
| Vacío | Avatar de 128 px, título, una frase y un botón |
| Sin conexión | Franja gris arriba. No bloquea nada |
| Movimiento reducido | Sin animaciones ni transiciones |

**Gráficos.** Una sola serie por gráfico, línea de 2 px o barras de 24 px, valor seleccionado escrito encima y tabla en «Ver los datos». Se toca cualquier punto.

## 8. Equivalencia con el CSS actual

| Ahora | Pasa a |
|---|---|
| `--bg`, `--bg-card`, `--bg-card-2` | `--fondo`, `--sup-1`, `--sup-2` |
| `--line` en campos | `--borde` |
| `--gold-dim` como texto | `--texto-2` |
| `.save-btn`, `.rc-start-btn`, `.hoy-start`, `.sm-done`, `.sm-enter`, `.int-main-btn` | `.btn.p` |
| `.modal-btn.close`, `.sm-sec`, `.rest-reset-btn` | `.btn.s` o `.btn.t` |
| `.modal-card` | `#hoja` |
| `.nu-btn`, `.pg-tabs button`, `.sm-rir button` | `.op` |
| `.sm-segs`, `.hoy-goal-bar`, `.macro-bar-track`, `.int-bar` | `.cinta` |
