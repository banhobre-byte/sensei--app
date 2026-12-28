#!/usr/bin/env python3
"""Convierte este proyecto en «Sensei Pruebas», una app Android aparte que no puede tocar los datos reales.

Se ejecuta solo en la construcción automática (.github/workflows/pruebas.yml) y cambia los archivos
de esa copia de trabajo: no se guarda nada en el repositorio. Uso: python3 pruebas/preparar.py [raíz]

Aislamiento:
- Otro identificador de app: Android guarda sus datos aparte de los de la real.
- La página va dentro de la app: no abre la web publicada ni comparte dirección con ella.
- No envía nada: se quitan las funciones de subida y, además, se bloquea cualquier petición que no sea de lectura.
"""
import json
import re
import shutil
import sys
from pathlib import Path

RAIZ = Path(sys.argv[1] if len(sys.argv) > 1 else Path(__file__).resolve().parent.parent)
ANDROID = RAIZ / 'android-app'
RES = ANDROID / 'android/app/src/main/res'
FONDO = '#f1f3f5'

BLOQUEO = """<script>
  // Sensei Pruebas: solo se permite leer. Cualquier envío falla aquí, venga de donde venga.
  (function(){
    const original = window.fetch;
    window.fetch = function(url, opciones){
      const metodo = String((opciones && opciones.method) || (url && url.method) || 'GET').toUpperCase();
      if(metodo !== 'GET' && metodo !== 'HEAD') return Promise.reject(new Error('Sensei Pruebas no envía nada'));
      return original.apply(this, arguments);
    };
  })();
</script>
"""
ROTULO_CSS = """
  /* ---- Rótulo fijo de Sensei Pruebas ---- */
  .rotulo-pruebas{position:fixed; top:0; left:0; right:0; height:22px; z-index:100; pointer-events:none; background:#b84a00; color:#fff; font:700 12px/22px var(--cuerpo); text-align:center;}
  body{padding-top:22px;}
  .sm-overlay, .rest-overlay, .modal-overlay{top:22px;}
</style>"""


def cambia(texto, viejo, nuevo):
    """Sustituye un fragmento que debe aparecer una sola vez; si no, para la construcción."""
    veces = texto.count(viejo)
    if veces != 1:
        sys.exit(f'Se esperaba 1 vez y hay {veces}: {viejo[:80]!r}')
    return texto.replace(viejo, nuevo)


def cambia_funcion(texto, cabecera, cuerpo):
    """Sustituye una función entera del script (sangría de dos espacios) por otra."""
    patron = re.compile(r'^  ' + re.escape(cabecera) + r'\{\n.*?^  \}\n', re.S | re.M)
    if len(patron.findall(texto)) != 1:
        sys.exit(f'No se encuentra la función {cabecera}')
    return patron.sub(lambda _: f'  {cabecera}{{{cuerpo}}}\n', texto)


def pagina():
    s = (RAIZ / 'index.html').read_text(encoding='utf-8')
    s = cambia(s, '<title>', BLOQUEO + '<title>')
    s = cambia(s, '</style>', ROTULO_CSS)
    s = cambia(s, '<body class="view-home">', '<body class="view-home">\n<div class="rotulo-pruebas">PRUEBAS · aquí no cuenta nada</div>')
    # Nada se sube ni queda pendiente de subir
    s = cambia_funcion(s, 'function queueDaySync(iso)', ' /* Pruebas: no se sube nada */ ')
    s = cambia_funcion(s, 'async function flushSync(showToast)', ' updateSyncStatus(); ')
    s = cambia_funcion(s, 'function syncAllHistory()', " updateSyncStatus('Sensei Pruebas no sube nada.'); ")
    s = cambia_funcion(s, 'async function pushDayLog(iso)', " throw new Error('Sensei Pruebas no sube nada'); ")
    s = cambia_funcion(s, 'function updateSyncStatus(msg)', """
    const el = document.getElementById('syncStatus');
    if(el) el.textContent = msg || (syncToken() ? 'Plan conectado, solo lectura. Esta app no sube nada.' : 'Sin conectar: verás una rutina de ejemplo.');
  """)
    # La clave de solo lectura vale
    s, veces = re.subn(r"^      if\(!\(info\.permissions && info\.permissions\.push\)\)\{.*\n", '', s, flags=re.M)
    if veces != 1:
        sys.exit('No se encuentra la comprobación de permisos de la clave')
    s = cambia(s, 'Token de GitHub para sensei-data (se guarda solo en este móvil)', 'Clave de GitHub de solo lectura para sensei-data (se guarda solo en esta app)')
    # Sin service worker: la página ya va dentro de la app
    s = cambia(s, "if ('serviceWorker' in navigator) {\n    window.addEventListener('load'", "if (false) {\n    window.addEventListener('load'")
    s = re.sub(r"(const APP_VERSION = 'sensei-v\d+)'", r"\1-pruebas'", s)
    www = ANDROID / 'www'
    www.mkdir(exist_ok=True)
    (www / 'index.html').write_text(s, encoding='utf-8')
    for f in ['manifest.json', 'week.json', 'nutrition.json', *(p.name for p in RAIZ.glob('avatar-*.svg')), *(p.name for p in RAIZ.glob('icon-*.png'))]:
        shutil.copy(RAIZ / f, www / f)


def android():
    f = ANDROID / 'capacitor.config.json'
    c = json.loads(f.read_text())
    del c['server']  # sin esto abriría la web publicada
    c.update(appId='es.banhobre.sensei.pruebas', appName='Sensei Pruebas')
    c['android']['backgroundColor'] = FONDO
    c['plugins'] = {'SystemBars': {'style': 'LIGHT'}}  # hora y batería en oscuro sobre fondo claro
    f.write_text(json.dumps(c, indent=2) + '\n')

    f = ANDROID / 'android/app/build.gradle'
    f.write_text(cambia(f.read_text(), 'applicationId "es.banhobre.sensei"', 'applicationId "es.banhobre.sensei.pruebas"'))
    f = RES / 'values/strings.xml'
    s = f.read_text().replace('>Sensei<', '>Sensei Pruebas<').replace('>es.banhobre.sensei<', '>es.banhobre.sensei.pruebas<')
    f.write_text(s)
    f = RES / 'values/ic_launcher_background.xml'
    f.write_text(cambia(f.read_text(), '#0D0D0D</color>', f'#B84A00</color>\n    <color name="fondo_app">{FONDO}</color>'))
    f = RES / 'values/styles.xml'
    f.write_text(cambia(f.read_text(), '<item name="android:background">@drawable/splash</item>',
                        '<item name="android:background">@color/fondo_app</item>\n        <item name="windowSplashScreenBackground">@color/fondo_app</item>'))
    for p in RES.glob('mipmap-*/ic_launcher_foreground.png'):
        p.unlink()
    shutil.copy(RAIZ / 'pruebas/icono.png', RES / 'mipmap-xxxhdpi/ic_launcher_foreground.png')


pagina()
android()
print('Sensei Pruebas preparada')
