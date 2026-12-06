# Order Management System

Aplicación de escritorio desarrollada en Java que permite gestionar pedidos mediante una interfaz gráfica Swing. El sistema utiliza el patrón arquitectónico **Model-View-Controller (MVC)** y almacena los pedidos en un archivo JSON.

## Tabla de contenidos

- [Introducción](#introducción)
- [Funcionalidades](#funcionalidades)
- [Tecnologías utilizadas](#tecnologías-utilizadas)
- [Requisitos](#requisitos)
- [Estructura del proyecto](#estructura-del-proyecto)
- [Instalación y ejecución](#instalación-y-ejecución)
- [Manual de usuario](#manual-de-usuario)
- [Almacenamiento de datos](#almacenamiento-de-datos)

## Introducción

Order Management es una aplicación Java que permite consultar, crear y eliminar pedidos.

Los datos se almacenan en un archivo JSON (`orders.json`), que funciona como base de datos del sistema. Los cambios realizados se guardan en el archivo para conservarlos después de cerrar y volver a ejecutar la aplicación.

## Funcionalidades

- **Mostrar pedidos:** visualizar los identificadores de todos los pedidos disponibles.
- **Buscar pedidos:** introducir un ID para consultar los detalles de un pedido.
- **Crear pedidos:** registrar nuevos pedidos mediante formularios.
- **Añadir artículos:** incorporar uno o varios artículos a cada pedido.
- **Validar identificadores:** impedir la creación de pedidos con IDs duplicados.
- **Eliminar pedidos:** borrar pedidos existentes mediante un botón de eliminación y una confirmación.
- **Persistencia de datos:** guardar los cambios en `orders.json` para conservarlos al reiniciar la aplicación.

## Tecnologías utilizadas

- Java 17
- Apache Maven
- Java Swing
- Jackson Databind
- SLF4J
- Logback
- JSON

## Requisitos

Antes de ejecutar el proyecto, es necesario tener instalado:

- JDK 17 o superior.
- Apache Maven.
- Visual Studio Code, IntelliJ IDEA o Eclipse.

Para comprobar las instalaciones:

```bash
java -version
mvn -version
```

## Estructura del proyecto

```text
marianamora/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/insw/
│   │   │       ├── controller/
│   │   │       │   └── OrderController.java
│   │   │       ├── model/
│   │   │       │   ├── Article.java
│   │   │       │   └── Order.java
│   │   │       ├── view/
│   │   │       │   └── OrderView.java
│   │   │       ├── Main.java
│   │   │       ├── OrderRepository.java
│   │   │       ├── Searcher.java
│   │   │       └── Calculator.java
│   │   └── resources/
│   │       └── orders.json
│   └── test/
├── pom.xml
└── README.md
```

## Instalación y ejecución

1. Clonar el repositorio:

```bash
git clone https://github.com/FpNotFound/Mariana-Mora.git
```

2. Entrar en la carpeta del proyecto:

```bash
cd Mariana-Mora
```

3. Cambiar a la rama de desarrollo:

```bash
git checkout develop
```

4. Compilar el proyecto:

```bash
mvn clean compile
```

5. Ejecutar la aplicación:

```bash
mvn exec:java "-Dexec.mainClass=com.example.insw.Main"
```

## Manual de usuario

### 1. Pantalla principal

Al iniciar la aplicación, se muestra la ventana Order Management con la lista de IDs de los pedidos disponibles.

### 2. Buscar un pedido

1. Introducir el ID del pedido en el campo Order ID.
2. Pulsar el botón Search.
3. Si el pedido existe, se muestran sus detalles.
4. Si no existe, aparece el mensaje `Order not found.`.

### 3. Crear un pedido

1. Pulsar el botón Create Order.
2. Introducir un ID único para el nuevo pedido.
3. Introducir el nombre del artículo.
4. Introducir la cantidad.
5. Introducir el precio unitario.
6. Introducir el descuento, entre 0 y 100.
7. Indicar si se desea añadir otro artículo.
8. Al finalizar, el pedido se guarda automáticamente.

Un pedido debe contener al menos un artículo y su identificador no puede estar duplicado.

### 4. Eliminar un pedido

1. Introducir el ID del pedido que se desea eliminar.
2. Pulsar Delete Order.
3. Confirmar la eliminación.
4. El pedido desaparece de la lista y se actualiza el archivo JSON.

## Almacenamiento de datos

Los pedidos se almacenan en:

```text
src/main/resources/orders.json
```

Cada pedido contiene:

- `id`: identificador único del pedido.
- `articles`: lista de artículos asociados.

Cada artículo contiene:

- `name`: nombre del artículo.
- `quantity`: cantidad.
- `unitPrice`: precio unitario.
- `discount`: porcentaje de descuento.

El sistema utiliza Jackson para leer y escribir los datos JSON.

Los cambios realizados mediante la aplicación se guardan en el archivo para que permanezcan disponibles después de reiniciar el programa.