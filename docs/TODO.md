# TODO

## Terminado
- [x] Diagnóstico de la causa raíz del corte de audio a los 59 segundos (`epbp=1` en `googlevideo.com`).
- [x] Integración del cliente `VISIONOS` en `kotlinYtmusicScraper` para streams directos en iOS sin límite de 1MB.
- [x] Actualización de la sonda de rango en `test403Error` con verificación profunda (`1200000-1200001`).
- [x] Validación empírica de reproducción continua > 2 minutos en simulador iOS.
- [x] Validación de ciclo de Pausa / Reanudación con audio activo.
- [x] Generación del binario empaquetado `SimpMusic-unsigned.ipa` para firma con `rustsign`.
- [x] Inicialización de StaffOS (`AGENTS.md`, `skills/staffos/SKILL.md`, `commands/`, `docs/`).

## Pendiente
- [ ] Probar instalación del IPA firmado en dispositivo físico con `rustsign`.
- [ ] Validar estabilidad de red en conexiones móviles lentas con reintentos en `ChunkedAudioResourceLoader`.
- [ ] Optimizar transiciones de pista en cola continua (gapless playback).

## En progreso
- [ ] Monitorización de cambios en endpoints de YouTube InnerTube para `VISIONOS`.

## No recomendado
- [ ] No volver a aceptar streams sin validar un rango superior a 1 MB.
- [ ] No incorporar dependencias pesadas de descifrado JS en iOS mientras los clientes nativos directos funcionen.
