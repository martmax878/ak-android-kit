# ak-android-kit

Notas, guías, perfiles y plantillas de prueba para portar y probar **AK-xolotl** (edición normal, Unity) en Android.

- **Base y controles:** este kit incluye la estructura base, controles y scripts de adaptación; **no incluye archivos comerciales del juego** (debes aportar tu propia copia de PC).
- **Estado:** borrador inicial en GitHub.
- **Pruebas:** indica modelo de teléfono, versión de Android y el error exacto o captura si algo falla.

## Cómo usarlo (Tutorial rápido)
1. Descarga o clona este repositorio (`ak-android-kit`).
2. Ten a mano tu carpeta de **AK-xolotl** de PC (manteniéndola fuera del repo).
3. Revisa `docs/`, `scripts/` y `profiles/` para colocar o vincular tus archivos según las indicaciones del kit.
4. Haz una primera prueba en Android para confirmar que abre al menú principal sin cierre inmediato.

## Reportar fallos
Si algo no funciona, anota en `docs/reporte-fallo.md` (o en un issue):
- Modelo de teléfono y versión de Android.
- Versión del juego de PC.
- Paso exacto donde falla (instalación, pantalla negra o cierre).