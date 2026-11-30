# Requisitos funcionales y reglas de negocio

## 1. Requisitos funcionales

### 1.1. Acceso y clientes

| Código | Función | Requisito |
|---|---|---|
| RF-01 | Iniciar sesión | El sistema debe validar las credenciales del encargado antes de permitir el acceso al menú principal. |
| RF-02 | Registrar cliente | El sistema debe permitir registrar el DNI, el nombre, el teléfono y el nametag del cliente. |
| RF-03 | Consultar clientes | El sistema debe permitir listar los clientes registrados y buscar un cliente por DNI. |
| RF-04 | Modificar cliente | El sistema debe permitir actualizar los datos del cliente conservando su código y su historial. |
| RF-05 | Consultar historial | El sistema debe mostrar los alquileres de un cliente con la fecha, la máquina, la duración, el importe pagado y el estado de cada sesión. |

### 1.2. Membresías

| Código | Función | Requisito |
|---|---|---|
| RF-06 | Registrar membresía | El sistema debe permitir asignar a un cliente una membresía VIP con fecha de inicio, fecha de vencimiento y porcentaje de descuento. |
| RF-07 | Renovar membresía | El sistema debe permitir registrar un nuevo período de membresía y conservar los períodos anteriores. |
| RF-08 | Consultar beneficio | Al seleccionar un cliente para un alquiler, el sistema debe indicar si tiene una membresía vigente y mostrar el descuento aplicable. |

### 1.3. Máquinas y tarifas

| Código | Función | Requisito |
|---|---|---|
| RF-09 | Gestionar máquinas | El sistema debe permitir registrar, listar y modificar las máquinas, indicando su nombre, tipo y estado operativo. |
| RF-10 | Administrar tarifas | El sistema debe permitir consultar y actualizar la tarifa por hora de cada tipo de máquina. |
| RF-11 | Consultar disponibilidad | El sistema debe mostrar las máquinas disponibles para iniciar un alquiler. |

### 1.4. Alquileres

| Código | Función | Requisito |
|---|---|---|
| RF-12 | Cotizar alquiler | Al seleccionar el cliente, la máquina y la duración, el sistema debe mostrar el subtotal, el descuento aplicable, el importe final y la hora prevista de finalización. |
| RF-13 | Registrar alquiler | Al confirmar la operación, el sistema debe verificar la disponibilidad y guardar el cliente, la máquina, el inicio, la duración, el importe pagado y el estado de la sesión. |
| RF-14 | Consultar alquileres | El sistema debe permitir consultar las sesiones activas y el historial de alquileres. |
| RF-15 | Finalizar alquiler | El sistema debe permitir al encargado concluir una sesión activa y actualizar las sesiones que hayan alcanzado su hora prevista de finalización. |

### 1.5. Reportes

| Código | Función | Requisito |
|---|---|---|
| RF-16 | Consultar ingresos diarios | Para el período seleccionado, el sistema debe mostrar por día la cantidad de alquileres, los minutos contratados y el total de ingresos. |
| RF-17 | Consultar uso de máquinas | Para el período seleccionado, el sistema debe mostrar un gráfico con las horas contratadas por máquina. |

## 2. Reglas de negocio

### 2.1. Usuarios y clientes

| Código | Regla |
|---|---|
| RN-01 | Cada cuenta de acceso debe tener un nombre de usuario único. |
| RN-02 | Cada cliente debe tener un código propio y un DNI único de ocho dígitos. |
| RN-03 | El nombre del cliente es obligatorio. Cuando se registre un teléfono, debe tener nueve dígitos y comenzar con 9. El nametag es opcional. |

### 2.2. Membresías y descuentos

| Código | Regla |
|---|---|
| RN-04 | La fecha de vencimiento de una membresía debe ser igual o posterior a la fecha de inicio. El beneficio se aplica durante ambas fechas. |
| RN-05 | Un cliente puede tener varios períodos de membresía registrados. Los períodos de un mismo cliente deben mantenerse sin superposición. |
| RN-06 | La condición VIP se determina en la fecha de registro del alquiler. Si el cliente tiene una membresía vigente, se aplica su descuento. En cualquier otro caso, se cobra el importe regular. |
| RN-07 | El porcentaje de descuento de una membresía debe ser mayor que 0 y menor que 100. |

### 2.3. Máquinas y alquileres

| Código | Regla |
|---|---|
| RN-08 | Cada máquina pertenece a un tipo que determina su tarifa por hora. La tarifa debe ser mayor que cero. |
| RN-09 | Una máquina está disponible para alquilar cuando su estado es `Habilitada` y carece de un alquiler activo. Los estados `Mantenimiento` y `Retirada` impiden iniciar una sesión. |
| RN-10 | Una máquina puede tener como máximo un alquiler activo. Un cliente también puede mantener como máximo un alquiler activo a la vez. |
| RN-11 | Las duraciones permitidas son 30 minutos o una cantidad entera de horas entre 1 y 8. |
| RN-12 | La hora prevista de finalización se obtiene al sumar la duración contratada a la fecha y hora de inicio. |
| RN-13 | El subtotal se calcula mediante `tarifa por hora × minutos contratados / 60`. El cliente regular paga el subtotal. Para un cliente VIP, el importe final es `subtotal × (1 − porcentaje de descuento / 100)`. El importe se expresa con dos decimales. |
| RN-14 | El importe pagado queda registrado al confirmar el alquiler. Los cambios posteriores de tarifa o membresía conservan el valor histórico del cobro. |
| RN-15 | Un alquiler comienza con el estado `Activo` y pasa a `Concluido` por vencimiento o cierre manual. Una vez concluido, la máquina vuelve a estar disponible si continúa habilitada. |

### 2.4. Reportes

| Código | Regla                                                                                                                                        |
| ------ | -------------------------------------------------------------------------------------------------------------------------------------------- |
| RN-16  | La fecha inicial del período de consulta debe ser igual o anterior a la fecha final. Ambos días se incluyen en la consulta.                  |
| RN-17  | Los ingresos diarios corresponden a la suma de los importes pagados de los alquileres iniciados en cada fecha.                               |
| RN-18  | El uso por máquina se calcula sumando los minutos contratados de sus alquileres iniciados en el período y convirtiendo el resultado a horas. |