# INFORME DE LABORATORIO N.º 2

---

**Institución:** Tecnológico de Antioquia – Institución Universitaria  
**Laboratorio:** Laboratorio 2 – Java EE: JSF, EJB, JPA y Ajax  
**Asignatura:** Ingeniería de Software II  
**Profesor:** Diego José Luis Botia  
**Estudiante:** [Nombre del estudiante]  
**Fecha:** Marzo de 2026  

---

## 1. Introducción

El presente informe documenta el desarrollo del Laboratorio 2 de la asignatura Ingeniería de Software II, cuyo propósito es construir una aplicación web Java EE con arquitectura multicapa utilizando tecnologías empresariales como JSF (JavaServer Faces), EJB (Enterprise JavaBeans), JPA (Java Persistence API) y Ajax. El laboratorio está compuesto por dos ejercicios complementarios que demuestran cómo desarrollar interfaces de usuario dinámicas que se comunican con el servidor sin necesidad de recargar la página completa.

El primer ejercicio consiste en una consulta bancaria que permite verificar el saldo de un cliente ingresando su ID y contraseña, utilizando Ajax con la directiva `execute="@form"` para enviar todos los campos del formulario y `render` para actualizar únicamente la sección de resultados. El segundo ejercicio implementa una búsqueda dinámica de fabricantes donde una tabla HTML se actualiza automáticamente mientras el usuario escribe en un campo de texto, empleando el evento `keyup` de Ajax y `CriteriaBuilder` de JPA para construir consultas dinámicas en tiempo real.

Ambos ejercicios se integran en un proyecto Java EE desplegado sobre GlassFish, con una base de datos MySQL como capa de almacenamiento, siguiendo el patrón de arquitectura multicapa: presentación (JSF/XHTML), controlador (ManagedBeans con CDI), lógica de negocio (EJB Session Beans) y persistencia (JPA con Entity Beans).

---

## 2. Objetivos

### 2.1 Objetivo general

Desarrollar una aplicación web Java EE con arquitectura multicapa que integre JSF, EJB, JPA y Ajax para implementar operaciones de consulta dinámica sobre una base de datos relacional, demostrando el uso de comunicación asíncrona entre el cliente y el servidor.

### 2.2 Objetivos específicos

- Configurar un proyecto Java EE en NetBeans IDE con soporte para JSF 2.2, EJB 3.1 y JPA 2.1 desplegado sobre GlassFish.
- Implementar Entity Beans con anotaciones JPA para mapear las tablas `CUSTOMER` y `MANUFACTURER` de la base de datos MySQL.
- Desarrollar Session Beans (EJB) como capa de lógica de negocio, incluyendo el patrón AbstractFacade para operaciones CRUD genéricas.
- Implementar consultas dinámicas utilizando `CriteriaBuilder` de JPA como alternativa flexible a las NamedQueries.
- Crear vistas JSF con componentes Ajax que actualicen parcialmente la página sin recarga completa, utilizando `execute`, `render` y el evento `keyup`.
- Comprender la diferencia entre los atributos `execute` y `render` en el contexto de Ajax en JSF.

---

## 3. Marco Teórico

### 3.1 Enterprise JavaBeans (EJB)

EJB es un modelo de componentes o framework que permite crear aplicaciones empresariales sin tener que reinventar servicios como transacciones, seguridad y persistencia automática. Un EJB es un código que se ejecuta en un entorno especial llamado contenedor EJB, que provee servicios al componente. Existen tres tipos de beans: beans de sesión, beans de entidad y beans de mensaje. Los beans de sesión y de mensaje se usan para implementar la lógica de negocio, mientras que los de entidad modelan la persistencia. EJB 3 permite usar anotaciones en lugar de XML, convirtiendo un POJO simple en un componente empresarial. Los beans de sesión sin estado (`@Stateless`) no guardan estado entre invocaciones y modelan servicios que se completan en una única llamada del cliente. Las búsquedas JNDI se reemplazan por inyección de dependencias (`@EJB`), simplificando enormemente el acceso a los componentes.

### 3.2 Java Persistence API (JPA) y ORM

JPA es la especificación estándar de Java EE para el mapeo objeto-relacional (ORM). La persistencia es la habilidad de que los datos contenidos en objetos se guarden en una base de datos mediante una técnica llamada ORM, que mapea los datos de un objeto con las tablas de la base de datos mediante configuración, evitando escribir código JDBC manualmente. JPA define un estándar para la creación de metadatos de mapeo, la API `EntityManager` que realiza operaciones CRUD (crear, leer, actualizar, borrar), y JPQL, el lenguaje de consulta para buscar datos persistidos. Las entidades son los objetos que se guardan en base de datos y sobreviven al apagado del contenedor. La interfaz `EntityManager` gestiona las entidades proveyendo servicios de persistencia, leyendo los metadatos ORM y ejecutando las operaciones correspondientes.

### 3.3 JavaServer Faces (JSF)

JSF es el framework estándar de Java EE para la construcción de interfaces de usuario en aplicaciones web. Sigue el patrón MVC (Modelo-Vista-Controlador) y proporciona un conjunto de componentes UI reutilizables, un sistema de navegación declarativo y soporte nativo para Ajax. Las vistas se definen en archivos XHTML con componentes como `h:inputText`, `h:commandButton` y `h:dataTable`, vinculados a propiedades y métodos de los ManagedBeans mediante el lenguaje de expresiones EL. Los ManagedBeans pueden registrarse mediante anotaciones CDI (`@Named`) o mediante el archivo `faces-config.xml`.

### 3.4 Ajax en JSF

Ajax (Asynchronous JavaScript and XML) permite actualizar partes específicas de una página web sin recargarla completamente. En JSF, se implementa mediante la etiqueta `<f:ajax>`, que acepta los siguientes atributos clave:

- **`execute`**: define qué componentes del formulario se envían al servidor para su procesamiento. El valor `@form` envía todos los campos del formulario.
- **`render`**: define qué componentes de la página se actualizan con la respuesta del servidor. Solo los componentes indicados se re-renderizan en el navegador.
- **`event`**: especifica el evento JavaScript que dispara la petición Ajax (por ejemplo, `keyup`, `click`, `change`).
- **`listener`**: método del ManagedBean que se ejecuta cuando ocurre el evento Ajax.

No hay recarga completa de la página, lo que mejora la experiencia de usuario y reduce el consumo de ancho de banda.

### 3.5 CriteriaBuilder

`CriteriaBuilder` es una API de JPA que permite construir consultas de forma programática, sin cadenas de texto JPQL. La verdadera ventaja de CriteriaBuilder se observa cuando las consultas no son estáticas, es decir, cuando dependiendo de algún parámetro enviado al método se agrega una restricción o una subquery a la búsqueda, de modo que la consulta se crea en tiempo de ejecución. Se obtiene una instancia a través del `EntityManager`, se indica qué tipo de dato retornará la consulta, se define sobre qué entidad se efectúa, y se agregan predicados como `like`, `equal`, `gt` o `lt` de forma condicional. Esto facilita enormemente el trabajo de construir consultas dinámicas de forma segura en cuanto a tipos.

---

## 4. Desarrollo del Laboratorio

### 4.1 Creación de la base de datos

Se creó la base de datos `bancoajax` en MySQL con dos tablas:

**Tabla CUSTOMER** (Ejercicio 1):

| Columna     | Tipo         | Descripción                   |
|-------------|-------------|-------------------------------|
| `ID`        | VARCHAR(20)  | Clave primaria del cliente    |
| `FIRSTNAME` | VARCHAR(50)  | Nombre del cliente            |
| `LASTNAME`  | VARCHAR(50)  | Apellido del cliente          |
| `BALANCE`   | DOUBLE       | Saldo de la cuenta            |

**Tabla MANUFACTURER** (Ejercicio 2):

| Columna            | Tipo          | Descripción                   |
|--------------------|--------------|-------------------------------|
| `MANUFACTURER_ID`  | INTEGER (PK)  | Identificador auto-incremental|
| `NAME`             | VARCHAR(100)  | Nombre del fabricante         |
| `EMAIL`            | VARCHAR(100)  | Correo electrónico            |
| `CITY`             | VARCHAR(50)   | Ciudad                        |
| `STATE`            | VARCHAR(50)   | Estado/Departamento           |

Se insertaron datos de prueba para ambas tablas mediante el script `sql/create_tables.sql`.

### 4.2 Configuración del proyecto Java EE

Se creó un proyecto Java Web en NetBeans IDE seleccionando Java EE 7 y el servidor de aplicaciones GlassFish. Se habilitó el framework JavaServer Faces con la configuración por defecto.

**Configuración del DataSource (`glassfish-resources.xml`):** Se creó un recurso JDBC y un Connection Pool mediante el asistente de NetBeans (*New File → GlassFish → JDBC Resource*). Este archivo configura la conexión a la base de datos `bancoajax` con el JNDI name `jdbc/bancoajax`, el driver MySQL y las credenciales de acceso.

**Persistence Unit (`persistence.xml`):** Se definió la unidad de persistencia `BancoAjaxPU` con tipo de transacción JTA, referenciando el data source `jdbc/bancoajax` y registrando las entidades `Customer` y `Manufacturer`.

**Archivo `faces-config.xml`:** Se registró el ManagedBean `bankingBeanAjax` con scope `session`, asociándolo a la clase `com.udea.view.BankingBeanAjax`. Esto permite que JSF lo reconozca sin necesidad de anotaciones `@Named`.

**CDI (`beans.xml`):** Se habilitó CDI con `bean-discovery-mode="all"` para el descubrimiento automático de beans, necesario para el `ManufacturerManagedBean` que sí utiliza `@Named`.

### 4.3 Ejercicio 1: Consulta Bancaria con Ajax

#### 4.3.1 Entity Bean: `Customer.java`

Entidad JPA anotada con `@Entity` y `@Table(name = "CUSTOMER")`. Define `NamedQueries` para búsquedas por ID, nombre y apellido. El atributo `id` es la clave primaria de tipo `String`, y `balance` es de tipo `Double` para representar el saldo.

#### 4.3.2 Session Bean: `CustomerFacade.java`

EJB `@Stateless` que extiende `AbstractFacade<Customer>` e implementa `CustomerFacadeLocal`. Inyecta el `EntityManager` mediante `@PersistenceContext` y proporciona el método `findById(String id)` que ejecuta la `NamedQuery` `"Customer.findById"` para buscar un cliente por su identificador.

#### 4.3.3 ManagedBeans: `BankingBeanBase.java` y `BankingBeanAjax.java`

`BankingBeanBase` es una clase **abstracta** que contiene las propiedades comunes (`customerId`, `password`, `customer`) con sus getters y setters, y declara el método abstracto `showBalance()`. `BankingBeanAjax` la extiende, inyecta el EJB `CustomerFacadeLocal` mediante `@EJB`, y proporciona la implementación concreta del método `showBalance()` con la anotación `@Override`, que:

1. Verifica que la contraseña sea `"secret"`.
2. Busca el cliente por ID mediante el Facade.
3. Genera un mensaje con el saldo formateado o un mensaje de error.
4. Retorna `null` para permanecer en la misma página (comportamiento Ajax).

Este bean se registra en `faces-config.xml` como `managed-bean` con scope `session`, en lugar de usar anotaciones CDI.

#### 4.3.4 Vista JSF: `banco.xhtml`

La vista contiene un formulario envuelto en un `<fieldset>` con la leyenda *"Bank Customer Lookup (with execute=@form)"*. Incluye campos `h:inputText` para el Customer ID y `h:inputSecret` para el Password, seguidos de un `h:commandButton` que ejecuta `showBalance()` mediante Ajax. La etiqueta `<f:ajax execute="@form" render="ajaxMessage1"/>` envía todos los campos del formulario al servidor y actualiza únicamente el componente `h:outputText` con `id="ajaxMessage1"`, mostrando el resultado dentro de una etiqueta `<h2>` sin recargar la página.

### 4.4 Ejercicio 2: Búsqueda Dinámica con CriteriaBuilder

#### 4.4.1 Entity Bean: `Manufacturer.java`

Entidad JPA con `@GeneratedValue(strategy = GenerationType.IDENTITY)` para la clave primaria auto-incremental. Incluye atributos para nombre, dirección, ciudad, estado, teléfono, fax, email y representante.

#### 4.4.2 Session Bean: `ManufacturerFacade.java`

EJB `@Stateless` que implementa el método `findByName(String name)` utilizando `CriteriaBuilder`. El método:

1. Construye un patrón de búsqueda reemplazando espacios por comodines: `"%" + name.replaceAll(" ", "%") + "%"`.
2. Crea un `CriteriaQuery<Manufacturer>` con una cláusula `WHERE` usando `cb.like()`.
3. Ejecuta la consulta y retorna la lista de fabricantes que coinciden.

Esta técnica permite búsquedas flexibles donde el usuario puede escribir palabras parciales separadas por espacios.

#### 4.4.3 ManagedBean: `ManufacturerManagedBean.java`

Bean `@SessionScoped` con `@Named` para CDI. Mantiene la lista de fabricantes en memoria y define:

- `getListByName()`: retorna la lista (la inicializa si es `null`).
- `nombreChangeListener(AjaxBehaviorEvent event)`: método listener que se ejecuta en cada `keyup`, actualizando la lista mediante `findByName()`.

#### 4.4.4 Vista JSF: `manufacturer.xhtml`

La vista contiene un `h:inputText` con `<f:ajax event="keyup" render="manufacturerTable" listener="..."/>`. Cada vez que el usuario presiona una tecla, se envía el valor actual del campo al servidor, se ejecuta la búsqueda dinámica y se re-renderiza la tabla `h:dataTable` con los resultados filtrados, todo sin recargar la página.

### 4.5 Capa genérica: `AbstractFacade.java`

Clase abstracta parametrizada que implementa las operaciones CRUD comunes (`create`, `edit`, `remove`, `find`, `findAll`, `findRange`, `count`) utilizando `CriteriaQuery`. Todas las Facades concretas la extienden, evitando la duplicación de código y siguiendo el principio DRY (Don't Repeat Yourself).

---

## 5. Resultados

Al desplegar la aplicación en GlassFish y acceder a `http://localhost:8080/BancoAjax/`, se obtienen los siguientes resultados:

- **Página principal (`index.xhtml`)**: menú de navegación con enlaces a ambos ejercicios.
  *(Insertar captura de pantalla de la página principal)*

- **Ejercicio 1 – Consulta Bancaria**: al ingresar el ID `C001` y la contraseña `secret`, se muestra el mensaje "Balance for Juan Perez is $1,500,000.00" sin recargar la página. Con contraseña incorrecta muestra "Incorrect password". Con ID inexistente muestra "Unknown customer".
  *(Insertar captura de pantalla de consulta exitosa)*
  *(Insertar captura de pantalla de error de contraseña)*

- **Ejercicio 2 – Búsqueda Dinámica**: al escribir "Ac" en el campo de búsqueda, la tabla se actualiza automáticamente mostrando "Acme Electronics". Al escribir "A", se muestran todos los fabricantes cuyo nombre contiene "A". La actualización ocurre en cada tecla presionada.
  *(Insertar captura de pantalla de la tabla completa)*
  *(Insertar captura de pantalla de búsqueda filtrada)*

---

## 6. Preguntas de Reflexión

### 6.1 ¿Qué ventajas ofrece Ajax frente a la recarga tradicional?

Ajax ofrece múltiples ventajas significativas frente al modelo tradicional de recarga completa de página. En primer lugar, mejora notablemente la experiencia del usuario al proporcionar respuestas inmediatas sin la interrupción visual que genera una recarga completa del navegador. Esto se traduce en interfaces más fluidas y responsivas, similares a las aplicaciones de escritorio. En segundo lugar, Ajax reduce el consumo de ancho de banda, ya que solo se transmiten los datos necesarios entre el cliente y el servidor, en lugar de reenviar toda la página HTML con sus recursos asociados. En tercer lugar, permite un procesamiento parcial del formulario, enviando y actualizando únicamente los componentes relevantes, lo que reduce la carga en el servidor. Finalmente, Ajax posibilita interacciones en tiempo real como la búsqueda dinámica implementada en el Ejercicio 2, donde cada pulsación de tecla desencadena una consulta sin interrumpir la experiencia de escritura del usuario.

### 6.2 ¿Cuál es la diferencia entre execute y render?

En el contexto de `<f:ajax>` en JSF, `execute` y `render` cumplen funciones complementarias pero distintas dentro del ciclo de vida de una petición Ajax. El atributo **`execute`** define qué componentes del lado del cliente se procesan en el servidor durante la fase de ejecución; es decir, determina qué datos del formulario se envían y se validan. Por ejemplo, `execute="@form"` envía todos los campos del formulario al servidor. El atributo **`render`**, en cambio, define qué componentes se re-renderizan en el navegador con la respuesta del servidor; es decir, controla qué parte de la página se actualiza visualmente. Por ejemplo, `render="ajaxMessage1"` actualiza únicamente el componente con ese ID. En resumen, `execute` controla la entrada (qué se envía al servidor) y `render` controla la salida (qué se actualiza en la página).

### 6.3 ¿Por qué CriteriaBuilder es útil en consultas dinámicas?

`CriteriaBuilder` es particularmente útil en consultas dinámicas porque permite construir las cláusulas de una consulta de forma programática en tiempo de ejecución, sin depender de cadenas de texto JPQL que pueden ser propensas a errores. Cuando los criterios de filtrado varían según la interacción del usuario —como en la búsqueda por nombre del Ejercicio 2—, CriteriaBuilder permite agregar o quitar predicados de forma condicional, lo que resulta mucho más flexible que definir múltiples `NamedQueries` estáticas para cada combinación posible de filtros. Además, CriteriaBuilder proporciona verificación de tipos en tiempo de compilación, reduce el riesgo de inyección JPQL, y se integra de forma nativa con el `EntityManager` de JPA, facilitando su uso dentro de los Session Beans sin necesidad de librerías externas.

---

## 7. Conclusiones

1. **Ajax en JSF transforma la experiencia de usuario.** La implementación de Ajax mediante `<f:ajax>` en JSF permite crear interfaces web altamente interactivas que responden en tiempo real a las acciones del usuario. La combinación de `execute` para controlar los datos enviados y `render` para actualizar selectivamente los componentes visuales demuestra que es posible construir aplicaciones empresariales con una experiencia de usuario comparable a aplicaciones SPA (Single Page Applications) modernas.

2. **La arquitectura multicapa Java EE promueve la separación de responsabilidades.** El laboratorio demuestra la eficacia del patrón de capas: las vistas JSF se encargan exclusivamente de la presentación, los ManagedBeans actúan como controladores, los EJB encapsulan la lógica de negocio con gestión automática de transacciones, y JPA abstrae la persistencia. Esta separación facilita la mantenibilidad, la escalabilidad y la testabilidad de cada componente de forma independiente.

3. **CriteriaBuilder y el patrón AbstractFacade potencian la reutilización.** El uso de `CriteriaBuilder` para consultas dinámicas y del patrón genérico `AbstractFacade` para operaciones CRUD elimina la duplicación de código y permite agregar nuevas entidades al sistema con mínimo esfuerzo. Esto demuestra que Java EE proporciona herramientas robustas para implementar patrones de diseño empresariales que reducen significativamente el tiempo de desarrollo.

---

## 8. Repositorio GitHub

El código fuente completo del laboratorio se encuentra disponible en el siguiente repositorio de GitHub:

**https://github.com/IsmaelRQ/lab2**

---

## Referencias

- Oracle – Java EE 7 Tutorial (JSF, EJB, JPA): [https://docs.oracle.com/javaee/7/tutorial/](https://docs.oracle.com/javaee/7/tutorial/)
- JSF 2.2 Ajax Documentation: [https://docs.oracle.com/javaee/7/javaserver-faces-2-2/](https://docs.oracle.com/javaee/7/javaserver-faces-2-2/)
- JPA CriteriaBuilder API: [https://docs.oracle.com/javaee/7/api/javax/persistence/criteria/CriteriaBuilder.html](https://docs.oracle.com/javaee/7/api/javax/persistence/criteria/CriteriaBuilder.html)

---

*Informe elaborado como parte del Laboratorio 2 de Ingeniería de Software II – Tecnológico de Antioquia, 2026.*
