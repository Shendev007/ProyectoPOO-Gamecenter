# Planificación del proyecto GameCenter

## 1. Descripción del proyecto

GameCenter es una aplicación de escritorio para gestionar el alquiler de computadoras y consolas. El encargado puede consultar las máquinas disponibles, registrar el tiempo contratado por cada cliente y calcular el importe según la tarifa de la máquina y la vigencia de su membresía VIP.

## 2. Planteamiento del problema

El encargado registra los alquileres en un cuaderno y utiliza un cronómetro para controlar la duración de las sesiones. Para atender a un cliente, debe identificar qué máquina está libre, calcular el precio por el tiempo solicitado y determinar la hora de finalización.

El registro manual también dificulta consultar el historial de un cliente y conocer los ingresos del día. Cuando se ofrecen membresías VIP, el encargado debe verificar además si el beneficio está vigente y qué descuento corresponde aplicar.

## 3. Objetivos

### 3.1. Objetivo general

Desarrollar una aplicación de escritorio en Java con una base de datos MySQL que permita gestionar los alquileres del GameCenter, aplicar los beneficios de las membresías VIP y consultar los ingresos y el uso de las máquinas.

### 3.2. Objetivos específicos

1. Permitir el acceso del encargado mediante una cuenta de usuario.
2. Centralizar los datos de los clientes, sus membresías y su historial de alquileres.
3. Controlar la disponibilidad de las máquinas y administrar las tarifas por hora.
4. Calcular el importe de cada alquiler y su hora prevista de finalización.
5. Consultar los ingresos diarios y las horas contratadas por máquina durante un período determinado.

## 4. Alcance

El encargado es el usuario de la aplicación. Sus actividades se distribuyen en los siguientes módulos:

| Módulo | Funciones principales |
|---|---|
| Acceso | Iniciar sesión con una cuenta de usuario. |
| Clientes | Registrar clientes, buscarlos por DNI, modificar sus datos y consultar su historial. |
| Membresías | Registrar y renovar períodos VIP, consultar su vigencia y determinar el descuento aplicable. |
| Máquinas y tarifas | Gestionar las estaciones, actualizar su estado y establecer la tarifa por hora de cada tipo de máquina. |
| Alquileres | Consultar disponibilidad, cotizar una sesión, registrar el importe pagado y controlar la finalización. |
| Reportes | Consultar ingresos diarios y visualizar las horas contratadas por máquina. |

## 5. Diseño de la solución

### 5.1. Modelo de datos

| Tabla | Responsabilidad |
|---|---|
| `Usuario` | Almacena las credenciales de acceso del encargado. |
| `Cliente` | Conserva la identidad y los datos de contacto del cliente. |
| `Membresia` | Registra el período de vigencia y el porcentaje de descuento de cada membresía. |
| `TipoMaquina` | Define las categorías de máquinas y sus tarifas por hora. |
| `Maquina` | Identifica cada estación, su tipo y su estado operativo. |
| `Alquiler` | Relaciona un cliente con una máquina y registra el inicio, la duración, el importe pagado y el estado de la sesión. |
| `ContadorId` | Mantiene los contadores que utilizan los triggers para generar los códigos de los registros. |

### 5.2. Herencia y polimorfismo

La clase `Cliente` define el método `calcularTotalFinal(subtotal)`. Las clases `ClienteRegular` y `ClienteVIP` heredan de `Cliente` y sobrescriben este método. El cliente regular paga el subtotal y el cliente VIP recibe el descuento de su membresía vigente.

La clase `Alquiler` calcula el subtotal a partir de la duración contratada y la tarifa por hora. Luego invoca `calcularTotalFinal(subtotal)` sobre el cliente. Java selecciona la implementación correspondiente al tipo de objeto. En la base de datos, ambas categorías comparten una misma ficha de cliente, lo que permite conservar su historial al adquirir o renovar una membresía.

### 5.3. Tecnologías

| Tecnología | Uso |
|---|---|
| Java y Swing | Lógica de la aplicación e interfaz de escritorio. |
| MySQL | Almacenamiento de los datos. |
| JDBC y MySQL Connector/J | Conexión entre la aplicación y la base de datos. |
| Maven | Gestión de dependencias y compilación. |
| JFreeChart | Gráfico de horas contratadas por máquina. |
| FlatLaf | Apariencia de la interfaz. |

## 6. Etapas de desarrollo

| Etapa | Actividades | Entregable |
|---|---|---|
| 1. Análisis | Definir el problema, el alcance, los requisitos funcionales y las reglas de negocio. | Especificación de requisitos y reglas. |
| 2. Diseño | Modelar las tablas y sus relaciones, definir las clases y diseñar las pantallas. | Modelo de datos, diagrama de clases y bocetos de interfaz. |
| 3. Implementación | Desarrollar los módulos e integrar el acceso a datos, el cálculo de alquileres y los reportes. | Aplicación de escritorio integrada con MySQL. |
| 4. Pruebas | Verificar el acceso, la disponibilidad, la vigencia de las membresías, los importes y el cierre de sesiones. | Casos de prueba con resultados esperados y obtenidos. |
| 5. Documentación | Documentar el funcionamiento, las evidencias de prueba y los resultados del proyecto. | Informe final con conclusiones y recomendaciones. |