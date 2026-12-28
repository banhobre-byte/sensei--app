# 02 · Flujo de usuario

## 1. Flujo actual

```
Portada «Hoy»
├─ Check-in ............ modal con 6 campos (más 2 los viernes)
├─ Empezar sesión ...... Rutinas + modo sesión
│    └─ Serie hecha → descanso a pantalla completa → siguiente serie
│         └─ Pausar o finalizar → resumen en texto → copiar
├─ Rutinas ............. semana, lista editable, running
│    └─ ⚙️ 📤 💬 ....... únicos accesos a ajustes, copia y dudas
├─ Nutrición ........... lista + «Guardar»
└─ Progreso ............ Resumen · Fuerza · Running · Cuerpo
```

### Dónde se rompe

| # | Problema | Prueba en `index.html` |
|---|---|---|
| 1 | **No hay bienvenida.** Sin clave se ve una rutina de ejemplo y un aviso, pero solo dentro de Rutinas | 1425 |
| 2 | **Ajustes solo existe en Rutinas**, tras un icono de 30 px | 603 |
| 3 | **Para cambiar de sección hay que volver al menú** | 601, 637, 653 |
| 4 | **Hay dos formas de registrar** (lista y modo sesión) con controles distintos | 1458-1512, 2516 |
| 5 | **En sesión hay hasta 7 botones** bajo la serie, además de 10 botones y 2 campos para rellenarla | 2557-2591 |
| 6 | **El permiso de avisos sale sin explicación** al empezar el primer descanso | 1743 |
| 7 | **El final es un texto para copiar**, no una recompensa | 2052-2060 |
| 8 | **Nutrición no deja anotar ayer**: tocar un día pasado abre el de la semana próxima | 1051-1057 |

### Datos que la app rellena por su cuenta

Choca con tu regla «Si falta un dato, déjalo vacío». Es lo más serio que he encontrado:

| Qué pasa | Línea |
|---|---|
| Un **check-in vacío sale verde**: «Buena» viene marcada y dice «Todos los parámetros en rango» | 820-821, 2172 |
| Guardar Nutrición sin tocar nada anota **todo como comido «tal cual»** | 3353 |
| Proteína **sin responder se guarda como «No»**, y el resumen lo da por incumplido | 3495, 3561 |
| El **RIR del plan se guarda como RIR real** si no lo cambias | 1504-1509, 2555 |

## 2. Flujo propuesto

```
Bienvenida (solo la 1.ª vez) → Hoy
Barra fija:  Hoy · Nutrición · Progreso · Ajustes
Hoy → Sesión ⇄ Descanso → Resumen → Hoy
Hoy → Running → Datos de la carrera → Hoy
```

Rutinas desaparece como sección. La semana pasa a una tira de siete días en Hoy, y la sesión tiene una sola forma de registrarse.

### Paso 1 · Bienvenida

- **Ve:** los tres avatares, una frase y tres salidas: ejemplo, conectar plan, recuperar copia.
- **Hace:** un toque.
- **Siente:** «Esto es sencillo y no me pide cuenta».
- **Se iría si:** lo primero fuera pegar una clave de GitHub. Por eso el ejemplo va delante.

### Paso 2 · Primera acción: ¿cómo estás hoy?

- **Ve:** Bien · Regular · Mal, sin nada marcado. Debajo, «Añadir sueño, pulso y VFC».
- **Hace:** un toque. Los datos del anillo son opcionales.
- **Siente:** que la app se adapta: aparece el semáforo y, si toca, «Misma carga y deja dos en reserva».
- **Se iría si:** tuviera que rellenar seis campos antes de entrenar.

Con un solo toque, el semáforo avisa: «Según tu sensación, sin datos medidos».

### Paso 3 · Empezar la sesión

- **Ve:** el botón arriba de la tarjeta y la lista de ejercicios debajo.
- **Hace:** «Empezar sesión». Entra en el primer ejercicio pendiente.
- **Siente:** que no tiene que decidir nada.
- **Se iría si:** hubiera que elegir entre lista y modo sesión.

### Paso 4 · Momento de valor: la primera serie

- **Ve:** kilos y repeticiones ya propuestos y un botón que dice lo que va a guardar: «Hecha: 100 kg × 12».
- **Hace:** corrige si hace falta, marca el esfuerzo si quiere y pulsa.
- **Siente:** respuesta inmediata: vibra, arranca el descanso y lee «+1 repetición sobre la última vez». **Este es el momento de valor.**
- **Se iría si:** guardara algo que no hizo, o no pudiera deshacerlo. «Deshacer la última serie» está en el propio descanso.

El esfuerzo sale sin marcar. Si se le pasa, se pregunta durante el descanso, con las manos libres. Si tampoco responde, queda vacío.

### Paso 5 · Descanso

- **Ve:** el crono a 96 px y la siguiente serie: ejercicio, kilos y repeticiones.
- **Hace:** nada, o −15 / +15 / «Empezar ya».
- **Siente:** que puede dejar el móvil en el banco.
- **Se iría si:** el aviso no sonara con otra app abierta. El permiso se explica la primera vez, antes de pedirlo.

### Paso 6 · Cierre

- **Ve:** «Sesión guardada», series que mejoran, series hechas y kilos movidos.
- **Hace:** vuelve a Hoy. Copiar el resumen es opcional.
- **Siente:** que ha servido para algo.
- **Se iría si:** acabara en un cuadro de texto.

### Paso 7 · Uso diario

- **Ve:** al abrir, el día, el estado y un botón. «Seguir donde ibas» si dejó algo en pausa.
- **Hace:** estado (1 toque), sesión y comidas. «Comí todo lo del plan» anota una comida en 1 toque.
- **Siente:** que cuesta segundos.
- **Se iría si:** anotar comida fuera un formulario. Ahora se guarda con cada toque y también se puede anotar ayer.

### Paso 8 · Regreso tras unos días

- **Ve:** la tira de la semana con lo hecho. Los huecos dicen «Sin registro este día. No pasa nada. Tu semana sigue».
- **Hace:** el entreno de hoy.
- **Siente:** que retoma, no que ha fallado.
- **Se iría si:** hubiera rachas rotas o mensajes de culpa. No hay rachas; hay «3 de 6 entrenos» esta semana.

## 3. Esfuerzo antes y después

| Tarea | Ahora | Propuesta |
|---|---|---|
| Check-in mínimo | 2 toques, con resultado verde por defecto | 1 toque, con respuesta real |
| Anotar una comida según plan | 1 toque en «Guardar», que anota todo el día | 1 toque por comida |
| Ir de Nutrición a Progreso | 2 toques | 1 toque |
| Abrir ajustes desde la portada | 2 toques | 1 toque |
| Registrar una serie igual a la anterior | 1 toque | 1 toque, 2 con esfuerzo |

En sesión no se gana velocidad. Se gana claridad, y a cambio el RIR exige un toque más. Es intencionado.
