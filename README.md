# 🚲 Sistema de Gestión de la Movilidad Sostenible

Aplicación de consola desarrollada en **Java** como práctica para la asignatura de **Programación Orientada a Objetos (POO)** de la **UNED (Curso 2024-2025)**.  
El desarrollo, la implementación y las pruebas se realizaron utilizando el entorno **BlueJ**, diseñado para la enseñanza de Java orientado a objetos.

---

## 🎯 Propósito del Proyecto

El objetivo principal es **simular la gestión de una flota de vehículos eléctricos compartidos** dentro de una ciudad.  
La aplicación administra vehículos (bicicletas, patinetes y motos), estaciones de aparcamiento (Bases) y diferentes perfiles de usuario, aplicando una **lógica de negocio basada en roles**.

---

## ✨ Características Principales

El sistema se estructura en torno a **vistas diferenciadas según el rol**, permitiendo una separación clara de responsabilidades:

### 👤 VistaUsuario (Estándar y Premium)
- Consultar vehículos disponibles (filtrando por tipo, batería, etc.).
- Iniciar viajes (el sistema calcula coste, duración estimada y consumo de batería).
- Reportar incidencias (averías, batería baja, etc.).
- Consultar historial personal de viajes y gestionar el saldo.
- **Usuarios Premium:** pueden reservar vehículos con antelación.

---

### 👨‍💼 VistaAdministrador
- Alta, baja y modificación de **usuarios y trabajadores**.
- Gestión de la **flota** (añadir, eliminar o modificar vehículos) y de las **bases**.
- Visualización de todas las **incidencias** reportadas por los usuarios.
- Asignación de **vehículos o bases averiadas** al personal de Mantenimiento o Mecánico.
- Consulta de **estadísticas de uso**, demanda y rendimiento del sistema.
- Promoción de usuarios a **categoría Premium**.

---

### 🔧 VistaMecanico
- Consulta de **vehículos y bases asignadas** para reparación.
- Registro de **intervenciones** (recogida, reparación, devolución).
- Introducción de **costes** asociados a las reparaciones.
- Definición de **periodos de inactividad** para los elementos reparados.
- Generación de **facturas** de las reparaciones completadas.

---

### 🛠️ VistaMantenimiento
- Consulta de los vehículos asignados (batería baja o averías leves).
- **Recogida y traslado** de vehículos al taller (coordenadas 6,6).
- **Devolución** de vehículos reparados o recargados a una base disponible o, si es una moto, a coordenadas libres.

---

## 🏛️ Arquitectura y Diseño (POO)

El proyecto está fundamentado en los **principios clave de la Programación Orientada a Objetos**:

### 🧬 Herencia
Jerarquía de clases clara y extensible:

```sql
  Persona[Persona (abstracta)]
  Usuario[Usuario]
  UsuarioPremium[UsuarioPremium]
  Trabajador[Trabajador (abstracta)]
  Administrador[Administrador]
  Mecanico[Mecánico]
  Mantenimiento[Mantenimiento]

  Persona --> Usuario
  Persona --> Trabajador
  Usuario --> UsuarioPremium
  Trabajador --> Administrador
  Trabajador --> Mecanico
  Trabajador --> Mantenimiento

  Vehiculo[Vehículo (abstracta)]
  Bicicleta[Bicicleta]
  Patinete[Patinete]
  Moto[ Moto (abstracta) ]
  MotoGrande[MotoGrande]
  MotoPequena[MotoPequeña]

  Vehiculo --> Bicicleta
  Vehiculo --> Patinete
  Vehiculo --> Moto
  Moto --> MotoGrande
  Moto --> MotoPequena
```

### 🧩 Polimorfismo
Las vistas y controladores trabajan sobre **superclases e interfaces comunes**  
(por ejemplo, una lista de `Persona` puede contener objetos `Usuario` y `Trabajador`).

### 🔒 Encapsulamiento
Los atributos de las clases son **privados** y se accede mediante **getters/setters**, con validaciones (como en `Persona` para DNI, email, etc.).

### ⚙️ Interfaces
El proyecto define comportamientos comunes mediante interfaces:
- **Localizable:** implementada por `Vehiculo` y `Base`, define que tienen coordenadas.
- **Mantenible:** implementada por `Vehiculo` y `Base`, define si pueden estar averiados.
- **Reservable:** implementada por `Vehiculo`, habilita la reserva para usuarios Premium.

---

## 🧠 Estructura (MVC adaptado)

El diseño sigue un patrón **Modelo–Vista–Controlador (MVC)** adaptado:

- **Modelo:**  
  Clases de dominio (`Usuario`, `Vehiculo`, `Viaje`, `Incidencia`, etc.) y la clase `Movilidad`, núcleo que gestiona todas las listas de datos del sistema.

- **Vistas:**  
  Clases de interfaz de texto (`VistaUsuario`, `VistaAdministrador`, `VistaMecanico`, `VistaMantenimiento`).

- **Controladores:**  
  `ControladorPrincipal` (punto de entrada) y controladores de lógica (`ControladorPersonas`, `ControladorTaller`, `ControladorTarificador`).

---

## 🚀 Cómo Ejecutar (Entorno BlueJ)

1. Abre el proyecto con **BlueJ**.  
2. En el **diagrama de clases**, localiza `ControladorPrincipal`.  
3. Haz clic derecho y selecciona `void main(String[] args)`.  
4. Pulsa **Aceptar** para ejecutar.  
5. Se abrirá la **Ventana de Terminal de BlueJ**, mostrando el menú principal del sistema.

---

## 🧪 Datos de Prueba

Al arrancar, el sistema ejecuta automáticamente `cargarDatosIniciales()`, precargando **bases, vehículos, usuarios y trabajadores** para facilitar las pruebas. Le dejo aquí algunos ejemplos de usuarios preparados para cargar en el sistema.

| Rol            | DNI        | Nombre completo              |
|----------------|-------------|------------------------------|
| Usuario        | 11111111A  | Juan Rodríguez               |
| UsuarioPremium | 33333333C  | Laura Martínez               |
| Administrador  | 44444444B  | Jose Carlos Rodríguez   |
| Mecánico       | 55555555E  | Marta Lugo                   |
| Mantenimiento  | 77777777G  | Carlos Torres                |

---

## 👨‍💻 Autor

**Práctica realizada por:**  
🧑‍💻 *Jose Carlos Rodríguez Cañas*  
📚 *UNED – Curso 2024/2025*  
📘 *Asignatura: Programación Orientada a Objetos*

---