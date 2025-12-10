# 📦 Sistema de Gestión de Paquetes (Módulo de Paquetes)

Aplicación de consola en Java (MVC) para gestionar paquetes con persistencia en H2 y salida enriquecida con colores ANSI.

## 🎯 Alcance
- Este `README` documenta únicamente el módulo de paquetes.
- En futuras versiones se añadirá el módulo de rutas.

## ✨ Funcionalidades del Módulo de Paquetes
- Registrar paquetes con descripción, dimensiones, peso y costo de envío.
- Buscar paquete por ID.
- Listar paquetes con estado resaltado por color.
- Actualizar campos individuales.
- Eliminar paquetes.
- Interfaz de consola mejorada con colores ANSI.

## 🏗️ Estructura del Proyecto

## 📋 Modelo de Datos: Paquete
| Campo          | Tipo    | Descripción                                     |
|----------------|---------|-------------------------------------------------|
| `id`           | Integer | Identificador único (auto\‑incremental)         |
| `descripcion`  | String  | Descripción del contenido                       |
| `pesoGramos`   | Double  | Peso en gramos                                  |
| `altoCm`       | Double  | Altura en centímetros                           |
| `anchoCm`      | Double  | Ancho en centímetros                            |
| `largoCm`      | Double  | Largo en centímetros                            |
| `estado`       | Boolean | `true`\=Entregado, `false`\=Pendiente           |
| `costoEnvio`   | Double  | Costo del envío                                 |

## 🚀 Ejecución
- Desde IntelliJ IDEA: ejecutar `org.example.Main`.

