# Facturacion

Aplicacion de escritorio para la gestion de facturas y clientes, desarrollada en Java con interfaz grafica Swing y base de datos SQLite. El proyecto sigue el patron de arquitectura MVC (Modelo-Vista-Controlador).

---

## Descripcion

Facturacion es una aplicacion Java de escritorio orientada a la gestion basica de un negocio: permite visualizar clientes registrados, consultar el historico de facturas y crear nuevas facturas asociadas a clientes existentes. Toda la informacion persiste en una base de datos SQLite local embebida en el propio proyecto.

---

## Tecnologias utilizadas

| Componente        | Tecnologia / Version               |
|-------------------|------------------------------------|
| Lenguaje          | Java 24 (JDK 24)                   |
| Interfaz grafica  | Java Swing                         |
| Layout avanzado   | JGoodies Forms 1.8.0               |
| Base de datos     | SQLite (sqlite-jdbc 3.7.2)         |
| Entorno de IDE    | Eclipse IDE for Java Developers    |
| Compilacion       | javac (incluido en el JDK)         |

---

## Estructura del proyecto

```
Facturacion/
├── src/
│   ├── controlador/
│   │   ├── Principal.java              # Punto de entrada. Lanza la ventana principal.
│   │   ├── AccionBotonClientes.java    # Carga y muestra la tabla de clientes.
│   │   ├── AccionBotonFacturas.java    # Carga y muestra la tabla de facturas.
│   │   ├── AccionBotonNuevaFactura.java# Carga el formulario de nueva factura.
│   │   ├── CrearCliente.java           # Logica para insertar un nuevo cliente en la BBDD.
│   │   └── ElejirTabla.java            # Utilidad generica: ejecuta un SELECT y devuelve un JTable.
│   ├── modelo/
│   │   ├── Conexion.java               # Gestiona la conexion JDBC con SQLite.
│   │   ├── LlenaClientes.java          # Rellena el combo de clientes desde la BBDD.
│   │   └── ClienteSelecionado.java     # Listener: rellena el formulario al seleccionar un cliente.
│   ├── vista/
│   │   ├── MarcoPrincipal.java         # JFrame principal, contenedor raiz de la aplicacion.
│   │   ├── LaminaPrincipal.java        # Panel principal con el menu de navegacion (botones).
│   │   └── LaminaNuevaFactura.java     # Formulario para crear una nueva factura.
│   └── BBDD_FACTURACION.db            # Base de datos SQLite embebida.
├── bin/                               # Clases compiladas (.class).
├── jgoodies-forms-1.8.0.jar
├── jgoodies-forms-1.8.0-sources.jar
├── .classpath
└── .project
```

---

## Arquitectura MVC

El proyecto esta organizado en tres capas bien diferenciadas:

**Modelo** (`modelo/`)
Contiene la logica de acceso a datos. Gestiona la conexion con SQLite mediante JDBC y ejecuta las consultas SQL necesarias para obtener y actualizar la informacion de clientes y facturas.

**Vista** (`vista/`)
Contiene los componentes graficos Swing: el marco (JFrame), el panel de navegacion y el formulario de nueva factura. Los campos de texto y combos son estaticos para facilitar el acceso desde el controlador.

**Controlador** (`controlador/`)
Contiene los `ActionListener` que responden a los eventos del usuario (clicks en botones), coordinan la carga de datos desde el modelo y actualizan la vista dinamicamente sin recargar la ventana principal.

---

## Base de datos

La base de datos SQLite `BBDD_FACTURACION.db` se encuentra dentro de la carpeta `src/` y contiene las siguientes tablas:

**CLIENTES**

| Columna | Descripcion                |
|---------|----------------------------|
| 1       | ID (clave primaria)        |
| 2       | DNI                        |
| 3       | Nombre                     |
| 4       | Direccion                  |
| 5       | Poblacion                  |
| 6       | Provincia                  |
| 7       | Codigo Postal              |
| 8       | Telefono                   |
| 9       | Descuento (%)              |
| 10      | IVA (%)                    |

**FACTURAS**

| Columna | Descripcion                |
|---------|----------------------------|
| 1       | ID (clave primaria)        |
| 2       | Numero de factura          |
| 3       | ID Cliente (referencia)    |
| 4       | Importe base               |
| 5       | IVA aplicado               |
| 6       | Total                      |

---

## Requisitos previos

- Java Development Kit (JDK) 17 o superior (probado con JDK 24).
- Las librerias `jgoodies-forms-1.8.0.jar` y `sqlite-jdbc-3.7.2.jar` deben estar disponibles en la ruta indicada en el `.classpath`.

---

## Compilacion y ejecucion

### Desde Eclipse IDE

1. Importar el proyecto: `File > Import > Existing Projects into Workspace`.
2. Seleccionar la carpeta raiz `Facturacion/`.
3. Ejecutar la clase `controlador.Principal` con `Run As > Java Application`.

### Desde la linea de comandos (PowerShell / CMD)

Situarse en la carpeta raiz del proyecto y ejecutar los siguientes comandos:

**Compilar:**
```powershell
& 'C:\Program Files\Java\jdk-24\bin\javac.exe' `
  -d bin `
  -cp "jgoodies-forms-1.8.0.jar;..\sqlite-jdbc-3.7.2.jar" `
  (Get-ChildItem -Path src -Filter *.java -Recurse | ForEach-Object { $_.FullName })
```

**Ejecutar:**
```powershell
& 'C:\Program Files\Java\jdk-24\bin\java.exe' `
  -cp "bin;jgoodies-forms-1.8.0.jar;..\sqlite-jdbc-3.7.2.jar" `
  controlador.Principal
```

> En JDK 17 o superior, es posible que aparezcan advertencias sobre acceso nativo de SQLite. Se pueden suprimir anadiendo la opcion `--enable-native-access=ALL-UNNAMED` al comando de ejecucion. No afectan al funcionamiento de la aplicacion.

---

## Funcionalidades implementadas

- Visualizar la lista completa de clientes en una tabla con scroll horizontal y vertical.
- Visualizar el historico de facturas en una tabla.
- Crear una nueva factura: el formulario se carga dinamicamente con el proximo numero de factura disponible.
- Seleccionar un cliente del combo desplegable en el formulario de nueva factura, rellenando automaticamente todos sus datos (DNI, direccion, poblacion, provincia, codigo postal, telefono, descuento e IVA).
- Insercion de nuevos clientes con validacion basica de campos obligatorios (en desarrollo).

---

## Estado del proyecto

Este proyecto es un ejercicio practico de aprendizaje. Algunas funcionalidades se encuentran parcialmente implementadas:

- La logica de insercion de nuevos clientes (`CrearCliente.java`) esta estructurada pero pendiente de conectar con la interfaz.
- La insercion de nuevas facturas en la base de datos esta preparada mediante `PreparedStatement` pero comentada a la espera de completar el formulario.
- La accion del boton "Nuevo Cliente" en el menu principal no tiene listener asignado todavia.

---

## Autor

Proyecto de practica desarrollado en Eclipse IDE como parte de los ejercicios de formacion en programacion Java con bases de datos relacionales.
