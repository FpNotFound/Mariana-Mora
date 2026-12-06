# Order Management System

Aplicación de escritorio desarrollada en Java que permite gestionar pedidos mediante una interfaz gráfica Swing. El sistema utiliza el patrón arquitectónico **Model-View-Controller (MVC)** y almacena los pedidos en formato JSON.

## Tabla de contenidos

- [Introducción](#introducción)
- [Funcionalidades](#funcionalidades)
- [Tecnologías utilizadas](#tecnologías-utilizadas)
- [Requisitos](#requisitos)
- [Estructura del proyecto](#estructura-del-proyecto)
- [Instalación y ejecución](#instalación-y-ejecución)
- [Manual de usuario](#manual-de-usuario)
- [Conversión de divisas](#conversión-de-divisas)
- [Almacenamiento de datos](#almacenamiento-de-datos)

## Introducción

Order Management es una aplicación Java que permite consultar, crear y eliminar pedidos desde una interfaz gráfica.

Los pedidos contienen uno o varios artículos y sus datos se almacenan en formato JSON para conservar los cambios entre ejecuciones.

## Funcionalidades

- **Mostrar pedidos:** visualizar los identificadores de los pedidos disponibles.
- **Buscar pedidos:** consultar los detalles de un pedido mediante su ID.
- **Crear pedidos:** registrar nuevos pedidos mediante formularios.
- **Añadir artículos:** incorporar uno o varios artículos a cada pedido.
- **Validar identificadores:** impedir la creación de pedidos con IDs duplicados.
- **Eliminar pedidos:** borrar pedidos existentes mediante confirmación.
- **Persistencia de datos:** conservar los pedidos después de cerrar la aplicación.
- **Icono personalizado:** mostrar el icono de la aplicación en la ventana.
- **Conversión EUR/USD:** consultar el tipo de cambio y mostrar los importes en euros y dólares.
- **Detalles de los artículos:** mostrar nombre, cantidad, precio unitario y descuento.
- **Cálculo de totales:** mostrar los importes brutos y descontados en ambas monedas.

## Tecnologías utilizadas

- Java 17
- Apache Maven
- Java Swing
- Jackson Databind
- SLF4J
- Logback
- JSON
- Frankfurter API
- Maven Shade Plugin

## Requisitos

Para ejecutar la aplicación se necesita:

- Java 17 o superior.
- Conexión a Internet para consultar el tipo de cambio EUR/USD.

Para desarrollar y compilar el proyecto también se necesita Apache Maven.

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
│   │   │       ├── ExchangeRateService.java
│   │   │       ├── Searcher.java
│   │   │       └── Calculator.java
│   │   └── resources/
│   │       ├── orders.json
│   │       └── app.png
│   └── test/
├── pom.xml
└── README.md
```

## Instalación y ejecución

### Ejecutar desde el código fuente

1. Clonar el repositorio:

```bash
git clone https://github.com/FpNotFound/Mariana-Mora.git
```

2. Entrar en la carpeta:

```bash
cd Mariana-Mora
```

3. Cambiar a la rama de desarrollo:

```bash
git checkout develop
```

4. Ejecutar los tests:

```bash
mvn clean test
```

5. Compilar y generar el JAR:

```bash
mvn clean package
```

6. Ejecutar la aplicación:

```bash
java -jar target/marianamora-1.0-SNAPSHOT.jar
```

### Ejecutar desde el JAR

También se puede ejecutar la aplicación sin abrir un entorno de desarrollo.

1. Descargar el archivo JAR desde la sección **Releases** del repositorio de GitHub.
2. Tener Java 17 o superior instalado.
3. Abrir el archivo JAR haciendo doble clic.

También se puede ejecutar desde una terminal:

```bash
java -jar marianamora-1.0-SNAPSHOT.jar
```

## Manual de usuario

### 1. Pantalla principal

Al iniciar la aplicación aparece la ventana Order Management con la lista de identificadores de los pedidos disponibles.

### 2. Buscar un pedido

1. Introducir el ID del pedido en el campo Order ID.
2. Pulsar Search.
3. Si el pedido existe, se muestran sus artículos y los totales.
4. Si no existe, aparece el mensaje `Order not found.`.

### 3. Crear un pedido

1. Pulsar Create Order.
2. Introducir un ID único.
3. Introducir el nombre del artículo.
4. Introducir la cantidad.
5. Introducir el precio unitario.
6. Introducir el descuento, entre 0 y 100.
7. Indicar si se desea añadir otro artículo.
8. El pedido se guarda automáticamente.

Un pedido debe contener al menos un artículo y no puede tener un identificador duplicado.

### 4. Eliminar un pedido

1. Introducir el ID del pedido.
2. Pulsar Delete Order.
3. Confirmar la eliminación.
4. El pedido desaparece de la lista y se actualizan los datos almacenados.

### 5. Consultar los importes

Al buscar un pedido se muestran:

- Nombre de cada artículo.
- Cantidad.
- Precio unitario en EUR.
- Porcentaje de descuento.
- Tipo de cambio EUR/USD.
- Total bruto en EUR y USD.
- Total con descuentos en EUR y USD.

## Conversión de divisas

La aplicación utiliza **Frankfurter API** para consultar el tipo de cambio EUR/USD.

Endpoint utilizado:

```text
https://api.frankfurter.dev/v2/rate/eur/usd
```

La consulta se realiza cuando se visualiza un pedido. El tipo de cambio no está almacenado como una constante en el código.

La conversión se calcula multiplicando el importe en euros por el tipo de cambio obtenido.

La API proporciona tipos de referencia que pueden no actualizarse segundo a segundo. Es necesaria una conexión a Internet para consultar el servicio.

## Almacenamiento de datos

Los pedidos iniciales se incluyen en el recurso:

```text
src/main/resources/orders.json
```

En la primera ejecución, la aplicación copia estos datos a un archivo externo ubicado en:

```text
%USERPROFILE%\.ordermanagement\orders.json
```

A partir de ese momento, los pedidos creados o eliminados se guardan en ese archivo externo.

Esta solución permite mantener la persistencia de los datos incluso cuando la aplicación se ejecuta desde un archivo JAR independiente.

Cada pedido contiene:

- `id`: identificador único.
- `articles`: lista de artículos asociados.

Cada artículo contiene:

- `name`: nombre del artículo.
- `quantity`: cantidad.
- `unitPrice`: precio unitario.
- `discount`: porcentaje de descuento.

Jackson se utiliza para leer y escribir los datos JSON.
