# Taquenta

App Android para meseros de taquerías: toma el pedido de cada mesa y calcula la cuenta.

## Qué hace

- Muestra 6 mesas e indica cuáles están libres y cuánto debe cada una.
- Suma lo que falta por cobrar entre todas las mesas.
- Agrega y quita productos del pedido de una mesa, con el total siempre actualizado.
- Al tomar la orden muestra un resumen del pedido para confirmarlo; después, al volver a la mesa, ya se puede cobrar.
- Al cobrar pide confirmación, libera la mesa y regresa a la pantalla de mesas.

## Capturas

<!-- Pon aquí las imágenes, por ejemplo: ![Mesas](docs/mesas.png) -->

_Pendiente._

## Cómo correrlo

Necesitas una versión de Android Studio compatible con el plugin de Android 9.5.3, el SDK de Android 37
y un emulador o celular con Android 7.0 (API 24) o superior.

1. Clona el repositorio:

   ```
   git clone https://github.com/AlejandroM09/Taquenta.git
   ```

2. Abre la carpeta en Android Studio y espera a que termine de sincronizar Gradle.
3. Elige un dispositivo y presiona **Run**.

Desde la terminal de Windows:

```
.\gradlew assembleDebug   # compila la app
.\gradlew test            # corre las pruebas unitarias
```

## Arquitectura

Está hecha en Kotlin con Jetpack Compose y usa MVVM:

- **Modelo**: los datos (`Producto`, `Renglon`, `Mesa`) y las reglas del pedido (`agregar`, `quitar`, `calcularTotal`).
- **ViewModel**: `TaquentaViewModel` guarda las mesas y la mesa elegida en `StateFlow`.
- **Vista**: las pantallas de Compose muestran los datos y avisan lo que toca el usuario.

```
Toque en la pantalla → ViewModel → funciones de dominio → StateFlow → la pantalla se redibuja
```

La navegación no usa librería: si hay una mesa elegida se muestra su pedido; si no, la lista de mesas.

## Carpetas

Dentro de `app/src/main/java/com/example/taquenta/`:

| Carpeta o archivo | Contenido |
|---|---|
| `modelo/` | Clases de datos y el menú |
| `dominio/` | Reglas del pedido y de la cuenta, sin código de Android |
| `ui/TaquentaViewModel.kt` | Estado de la app |
| `ui/mesas/` | Pantalla de mesas |
| `ui/pedido/` | Pantalla del pedido de una mesa |
| `ui/componentes/` | Piezas reutilizables: tarjeta, fila, panel y diálogo |
| `ui/theme/` | Colores, tipografía y tema |
| `MainActivity.kt` | Punto de entrada; decide qué pantalla mostrar |

Las pruebas unitarias están en `app/src/test/java/com/example/taquenta/`.

## Limitaciones y pendientes

- **Los datos se pierden al cerrar la app**, porque los pedidos solo viven en memoria.
- [ ] Guardar los pedidos en el dispositivo.

## Qué aprendí

<!-- Espacio para que lo escriba el autor. -->

_Pendiente._
