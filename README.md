\# RestaurantApp



Aplicación móvil Android desarrollada en \*\*Kotlin\*\* con \*\*Android Studio\*\* para calcular cuentas de restaurante en pesos chilenos (CLP) con opción de propina (10 %), aplicando una identidad visual greco-dorada inspirada en \*Tu Divina Comida\*.



\## Autor y contexto académico

\* \*\*Autor:\*\* Luis Antonio Soto Orellana

\* \*\*Carrera:\*\* Técnico en Informática

\* \*\*Institución:\*\* Instituto Profesional IPLACEX

\* \*\*Repositorio:\*\* https://github.com/OmegaGODkiller22/RestaurantApp



\## Características principales

\* Cálculo en tiempo real de subtotales para \*\*Pastel de Choclo\*\* ($12.000) y \*\*Cazuela\*\* ($10.000).

\* Activación y desactivación dinámica de propina mediante `Switch` (`switchPropina`).

\* Formateo de montos en moneda local (CLP).

\* Diseño en `ConstraintLayout` con paleta greco-dorada (`olimpo\_negro`, `oro\_griego`, `oro\_suave`, `marmol\_texto`, `bronce\_borde`) y borde `marco\_griego.xml`.



\## Estructura relevante

\* `app/src/main/java/cl/iplacex/restaurantapp/MainActivity.kt`: vinculación de vistas, escucha de cambios y actualización de totales.

\* `app/src/main/java/cl/iplacex/restaurantapp/model/`: `CuentaMesa.kt`, `ItemMenu.kt` y `ItemMesa.kt`.

\* `app/src/main/res/layout/activity\_main.xml`: interfaz principal.

\* `app/src/main/res/drawable/`: `marco\_griego.xml`, `logo\_restaurant.jpg`, `pastel\_choclo.jpg` y `cazuela.jpg`.

\* `app/src/main/res/values/`: `colors.xml`, `themes.xml` y `strings.xml`.



\## Cómo ejecutar el proyecto

1\. Clona el repositorio:

&#x20;  ```bash

&#x20;  git clone \[https://github.com/OmegaGODkiller22/RestaurantApp.git](https://github.com/OmegaGODkiller22/RestaurantApp.git)



