# evaluacion_integral_poo
Evaluación final del curso de Programación Orientada a Objetos.
# EVALUACIÓN INTEGRAL – CREADOR DE PERSONAJES POO

**Curso:** Programación Orientada a Objetos
**Proyecto:** Creador de Personajes POO
**Repositorio:** [evaluacion_integral_poo](https://github.com/japinator420/evaluacion_integral_poo)

---

# 1. DESCRIPCIÓN DEL PROYECTO

El Creador de Personajes POO es una aplicación desarrollada en Java que permite administrar personajes de un entorno de fantasía mediante una interfaz de consola.

El sistema permite crear, listar y eliminar personajes, entrenarlos, subir de nivel, combatir contra otros personajes y explorar mazmorras con generación de monstruos.

Además, incorpora una funcionalidad de estadísticas generales que permite consultar información resumida sobre los personajes registrados en la base de datos.

El proyecto aplica los principios fundamentales de la Programación Orientada a Objetos y utiliza MySQL para almacenar la información de manera persistente.

# 2. OBJETIVOS

## 2.1. Objetivo general

Desarrollar una aplicación de administración de personajes utilizando Java, aplicando los principios de la Programación Orientada a Objetos, interfaces, herencia, polimorfismo y conexión con bases de datos relacionales.

## 2.2. Objetivos específicos

- Aplicar los principios de abstracción, encapsulamiento, herencia y polimorfismo.
- Implementar diferentes categorías de personajes con características y habilidades propias.
- Desarrollar funcionalidades de creación, consulta y eliminación de personajes.
- Implementar sistemas de entrenamiento y subida de nivel.
- Desarrollar combates por turnos entre personajes y monstruos.
- Implementar la exploración de mazmorras y generación de monstruos.
- Integrar una base de datos MySQL mediante JDBC.
- Incorporar estadísticas generales de los personajes registrados.
- Utilizar Git y GitHub para el desarrollo colaborativo y control de versiones.

# 3. TECNOLOGÍAS UTILIZADAS

| Tecnología         | Descripción                            |
| ------------------ | -------------------------------------- |
| Java 21            | Lenguaje de programación utilizado.    |
| Visual Studio Code | Entorno de desarrollo.                 |
| Apache Maven       | Gestión de dependencias y compilación. |
| MySQL              | Sistema de gestión de base de datos.   |
| JDBC               | Conexión entre Java y MySQL.           |
| Git                | Control de versiones.                  |
| GitHub             | Repositorio y trabajo colaborativo.    |
| Markdown           | Documentación del proyecto.            |

# 4. FUNCIONAMIENTO DEL SISTEMA

El sistema funciona mediante una interfaz de consola que presenta un menú principal con diferentes opciones para administrar los personajes.

## 4.1. Entrada

El usuario ingresa información mediante el teclado, seleccionando las opciones del menú y proporcionando los datos solicitados para cada operación.

## 4.2. Procesamiento

La aplicación procesa la información utilizando las clases del modelo, los repositorios y los servicios correspondientes.

Se realizan operaciones de administración de personajes, entrenamiento, combate, exploración de mazmorras y cálculo de estadísticas.

## 4.3. Salida

Los resultados se muestran en la consola mediante mensajes informativos, fichas de personajes, resultados de combate y estadísticas generales.

# 5. PROGRAMACIÓN ORIENTADA A OBJETOS

El proyecto aplica los principales conceptos de la Programación Orientada a Objetos.

### 5.1. Encapsulamiento

Permite proteger los atributos de las clases y controlar su acceso mediante métodos.

### 5.2. Herencia

Se utiliza una clase principal denominada `Personaje`, de la cual heredan las diferentes categorías de personajes.

### 5.3. Polimorfismo

Permite utilizar referencias de una clase común para trabajar con diferentes tipos de personajes y ejecutar comportamientos especializados.

### 5.4. Abstracción

Permite representar las características y comportamientos esenciales de los personajes sin exponer todos los detalles internos de implementación.

### 5.5. Interfaces

Se utilizan interfaces para establecer contratos de comportamiento relacionados con el combate y el equipamiento de los personajes.

# 6. CATEGORÍAS DE PERSONAJES

El sistema contempla cinco categorías de personajes:

- **Guerrero:** personaje especializado en fuerza y resistencia.
- **Mago:** personaje especializado en el uso de maná y poder mágico.
- **Pícaro:** personaje que utiliza agilidad y probabilidad de golpe crítico.
- **Arquero:** personaje especializado en precisión y alcance.
- **Clérigo:** personaje que utiliza fe y habilidades de curación.

Cada categoría cuenta con atributos y características particulares que permiten diferenciar sus habilidades y comportamientos dentro del sistema.

# 7. ESTRUCTURA DEL PROYECTO

El proyecto se encuentra organizado mediante paquetes que separan las responsabilidades de cada componente.

```text
evaluacion_integral_poo/
│
├── src/
│   └── main/
│       ├── java/
│       │   ├── model/
│       │   │   ├── Personaje.java
│       │   │   ├── Guerrero.java
│       │   │   ├── Mago.java
│       │   │   ├── Picaro.java
│       │   │   ├── Arquero.java
│       │   │   ├── Clerigo.java
│       │   │   └── Monstruo.java
│       │   │
│       │   ├── repository/
│       │   │   ├── ConexionBD.java
│       │   │   └── PersonajeRepository.java
│       │   │
│       │   ├── service/
│       │   │   ├── Mazmorra.java
│       │   │   └── SistemaCombate.java
│       │   │
│       │   └── ui/
│       │       ├── Main.java
│       │       ├── ConsolaUI.java
│       │       └── LectorConsola.java
│       │
│       └── resources/
│
├── pom.xml
├── README.md
└── .gitignore
```

## 7.1. Responsabilidad de los paquetes

| Paquete    | Responsabilidad                                           |
| ---------- | --------------------------------------------------------- |
| model      | Contiene las clases de personajes y monstruos.            |
| repository | Gestiona la conexión y operaciones con la base de datos.  |
| service    | Contiene la lógica de combate y exploración de mazmorras. |
| ui         | Gestiona la interacción con el usuario mediante consola.  |
| resources  | Contiene los recursos del proyecto.                       |

# 8. FUNCIONALIDADES DEL SISTEMA

El menú principal permite acceder a las siguientes operaciones:

| Opción | Funcionalidad                         |
| ------ | ------------------------------------- |
| 1      | Crear personaje.                      |
| 2      | Listar personajes.                    |
| 3      | Eliminar personaje por ID.            |
| 4      | Entrenar personaje.                   |
| 5      | Combatir personajes.                  |
| 6      | Explorar mazmorra.                    |
| 7      | Estadísticas generales de personajes. |
| 0      | Salir del sistema.                    |

## 8.1. Creación de personajes

Permite registrar personajes seleccionando una categoría e ingresando sus características principales y atributos específicos.

## 8.2. Listado de personajes

Permite consultar los personajes registrados y visualizar sus características, estadísticas y poder de combate.

## 8.3. Eliminación de personajes

Permite eliminar un personaje mediante su identificador único.

## 8.4. Entrenamiento

Permite mejorar los atributos de los personajes mediante diferentes modalidades de entrenamiento y subida de nivel.

## 8.5. Sistema de combate

Permite realizar enfrentamientos por turnos, calcular el daño producido y determinar al ganador.

## 8.6. Exploración de mazmorras

Permite explorar mazmorras mediante la generación de monstruos y la ejecución de combates por turnos.

## 8.7. Estadísticas generales

Permite consultar información estadística de todos los personajes registrados en la base de datos.

# 9. MÓDULO DE ESTADÍSTICAS GENERALES DE PERSONAJES

Se incorporó una nueva funcionalidad al menú principal del sistema mediante la opción número 7, denominada **Estadísticas generales de personajes**.

Este módulo permite obtener información resumida y organizada sobre los personajes almacenados en la base de datos.

## 9.1. Funcionalidades implementadas

- Conteo total de personajes registrados.
- Clasificación y conteo de personajes por clase.
- Cálculo del nivel promedio.
- Cálculo del HP máximo promedio.
- Cálculo del poder de combate promedio.
- Identificación del personaje destacado según su nivel.

## 9.2. Funcionamiento

La funcionalidad utiliza el método `listarTodos()` de la clase `PersonajeRepository` para recuperar los personajes registrados.

Posteriormente, procesa la información obtenida mediante estructuras de control y acumuladores para realizar los cálculos estadísticos.

Finalmente, presenta los resultados en la consola de manera organizada y comprensible.

También contempla el caso en que no existan personajes registrados y maneja las excepciones relacionadas con las consultas a la base de datos.

## 9.3. Integración

La funcionalidad fue implementada en la clase `ConsolaUI.java`, incorporando la opción 7 tanto en el menú principal como en el control de navegación del sistema.

Se reutilizó el repositorio existente, respetando la estructura y organización del proyecto grupal.

# 10. BASE DE DATOS Y CONEXIÓN

El proyecto utiliza MySQL para almacenar y consultar la información de los personajes.

La conexión se realiza mediante JDBC, utilizando la clase `ConexionBD.java`.

Base de datos utilizada:

`creador_personajes_poo`

La conexión permite realizar operaciones de persistencia mediante el repositorio `PersonajeRepository`.

Los parámetros de conexión deben configurarse de acuerdo con las credenciales y el entorno local de cada integrante.

# 11. INSTRUCCIONES DE INSTALACIÓN Y EJECUCIÓN

## 11.1. Requisitos previos

Para ejecutar el proyecto se requiere:

- Java JDK 21.
- Apache Maven.
- MySQL Server.
- Visual Studio Code o un entorno compatible con Java.
- Git.

## 11.2. Clonar el repositorio

Abrir una terminal y ejecutar:

```bash
git clone https://github.com/japinator420/evaluacion_integral_poo.git
```

## 11.3. Ingresar a la carpeta del proyecto

```bash
cd evaluacion_integral_poo
```

## 11.4. Configurar la base de datos

Iniciar el servidor MySQL y preparar la base de datos `creador_personajes_poo` utilizando el script SQL proporcionado por el proyecto.

## 11.5. Configurar la conexión JDBC

Abrir el archivo:

`src/main/java/repository/ConexionBD.java`

Configurar los siguientes parámetros según el entorno local:

- URL de conexión.
- Usuario de MySQL.
- Contraseña de MySQL.

## 11.6. Compilar el proyecto

Desde la terminal ejecutar:

```bash
mvn clean compile
```

## 11.7. Ejecutar el sistema

Abrir el archivo:

`src/main/java/ui/Main.java`

Ejecutar el método `main()` desde Visual Studio Code o el entorno de desarrollo utilizado.

Una vez iniciado el sistema, aparecerá el menú principal con las funcionalidades disponibles.

# 12. INTEGRANTES DEL EQUIPO Y PORCENTAJES DE PARTICIPACIÓN

| N.º | Integrante              | Porcentaje de participación |
| --: | ----------------------- | --------------------------: |
|   1 | Ariana Tiparra Reyes    |                        100% |
|   2 | Amir Alvarez Alvarez    |                        100% |
|   3 | Andreu Antonio Rangel   |                        100% |
|   4 | Diana Cueva Cerna       |                        100% |
|   5 | Fátima Gallardo Ramírez |                        100% |

# 13. DISTRIBUCIÓN DE RESPONSABILIDADES Y APORTES INDIVIDUALES

## 13.1. Ariana Tiparra Reyes

**Aporte: Desarrollo de funcionalidades de combate, administración de vida y magia de los personajes.**

- Implementación de la reducción de puntos de vida (HP) cuando un personaje recibe daño.
- Verificación del estado de vida del personaje.
- Implementación del cálculo del daño producido por un golpe.
- Implementación de la reducción del daño recibido mediante el uso de armadura.
- Implementación del consumo de maná para lanzar hechizos.
- Implementación de la recuperación de maná, evitando superar el máximo permitido.
- Desarrollo de hechizos que consumen 10 puntos de maná.
- Implementación del método para consultar el maná disponible.
- Implementación de funcionalidades para curar a otro personaje.

## 13.2. Amir Alvarez Alvarez

**Aporte: Organización y desarrollo de la estructura principal del proyecto.**

- Creación del repositorio del proyecto.
- Organización del proyecto base y distribución de los módulos de trabajo.
- Creación de la clase padre `Personaje` y sus clases hijas correspondientes a las diferentes categorías de personajes.
- Creación e implementación de las interfaces `Combatible` y `Equipable`.
- Creación de la base de datos y configuración de la conexión mediante JDBC.
- Desarrollo de la interfaz de usuario mediante consola.
- Implementación de un menú persistente de navegación.

## 13.3. Andreu Antonio Rangel

**Aporte: Desarrollo e integración del módulo de estadísticas generales de personajes.**

- Incorporación de la opción número 7 al menú principal del sistema.
- Implementación del método `mostrarEstadisticasGenerales()` en la clase `ConsolaUI.java`.
- Consulta de los personajes registrados mediante `PersonajeRepository`.
- Cálculo del total de personajes registrados.
- Clasificación y conteo de personajes según su clase: guerreros, magos, pícaros, arqueros y clérigos.
- Cálculo del nivel promedio.
- Cálculo del HP máximo promedio.
- Cálculo del poder de combate promedio.
- Identificación del personaje destacado según su nivel.
- Manejo de excepciones SQL durante las consultas.
- Ejecución de pruebas de compilación y funcionamiento mediante Apache Maven.
- Documentación e integración de la contribución mediante Git y GitHub.

 Elaboración y actualización del archivo README.md, documentando la descripción del proyecto, objetivos, tecnologías utilizadas, estructura del sistema, funcionalidades, integrantes del equipo y aportes individuales, incluyendo la documentación de mi contribución al módulo de estadísticas generales.

## 13.4. Diana Cueva Cerna

**Aporte: Desarrollo del sistema de monstruos y exploración de mazmorras.**

- Creación de la clase `Monstruo`, que implementa la interfaz `Combateable`.
- Creación de la clase `Mazmorra`.
- Implementación de la generación de monstruos.
- Desarrollo del sistema de combate por turnos durante la exploración de mazmorras.
- Aplicación de interfaces y encapsulamiento.
- Implementación de polimorfismo.
- Utilización de colecciones para administrar los elementos del sistema.
- Aplicación de métodos de la clase `Math`.
- Implementación de mecanismos de persistencia.

## 13.5. Fátima Gallardo Ramírez

**Aporte: Desarrollo del sistema de entrenamiento y combate entre personajes.**

- Implementación de los métodos de entrenamiento y subida de nivel en la clase `Personaje`.
- Implementación del entrenamiento especializado mediante polimorfismo en las clases hijas.
- Creación de la clase `SistemaCombate` para gestionar los combates por turnos, calcular el daño y determinar al ganador.
- Integración de las opciones Entrenar personaje y Combatir personajes en el menú de consola.

# 14. TRABAJO COLABORATIVO CON GIT Y GITHUB

El desarrollo del proyecto se realizó de manera colaborativa, utilizando Git y GitHub para gestionar los cambios y mantener un historial de las contribuciones.

Se trabajó mediante ramas independientes, permitiendo que cada integrante desarrollara sus funcionalidades sin afectar directamente el trabajo de los demás.

## 14.1. Flujo de trabajo utilizado

1. Clonación del repositorio grupal.
2. Creación de ramas individuales para desarrollar funcionalidades.
3. Implementación de los cambios correspondientes.
4. Verificación de las modificaciones realizadas.
5. Compilación y pruebas del proyecto.
6. Registro de cambios mediante `git commit`.
7. Publicación de las ramas mediante `git push`.
8. Creación de Pull Requests.
9. Revisión y aprobación de las contribuciones.
10. Integración de los cambios en la rama principal.

## 14.2. Contribución de Andreu Antonio Rangel

La funcionalidad de estadísticas generales fue desarrollada en una rama independiente:

`feature/estadisticas-personajes`

Posteriormente, se publicó en GitHub y se creó el Pull Request número 3, denominado:

**Agregar estadísticas generales - Andreu Rangel**

La solicitud fue aprobada y fusionada correctamente en la rama principal del proyecto.

# 15. PRUEBAS Y RESULTADOS OBTENIDOS

Se realizaron pruebas de compilación y funcionamiento de las funcionalidades desarrolladas.

## 15.1. Prueba de compilación

Comando ejecutado:

```bash
mvn clean compile
```

Resultado obtenido:

**BUILD SUCCESS**

La compilación finalizó correctamente, procesando los 16 archivos fuente del proyecto.

## 15.2. Prueba del módulo de estadísticas generales

Se ejecutó la aplicación y se seleccionó la opción número 7 del menú principal.

Durante la prueba se obtuvo el siguiente resultado:

| Indicador                 | Resultado |
| ------------------------- | --------: |
| Total de personajes       |         1 |
| Guerreros                 |         1 |
| Magos                     |         0 |
| Pícaros                   |         0 |
| Arqueros                  |         0 |
| Clérigos                  |         0 |
| Nivel promedio            |      2.00 |
| HP máximo promedio        |    115.00 |
| Poder de combate promedio |    104.00 |

### Personaje destacado

| Característica | Resultado |
| -------------- | --------- |
| Nombre         | Andreu    |
| Clase          | GUERRERO  |
| Nivel          | 2         |

Los resultados corresponden a una ejecución de prueba con un personaje registrado en la base de datos.

## 15.3. Evidencias del proyecto

Se recomienda incorporar capturas de pantalla que permitan comprobar:

- Estructura del proyecto en Visual Studio Code.
- Clases principales y clases especializadas.
- Implementación de las funcionalidades de entrenamiento y combate.
- Implementación de la exploración de mazmorras.
- Código de la clase `ConsolaUI.java`.
- Incorporación de la opción 7 del menú.
- Ejecución de las estadísticas generales.
- Resultado de compilación mediante Maven.
- Pull Request número 3.
- Confirmación de integración de los cambios en GitHub.

# 16. Video de exposición

**Enlace del video: https://youtu.be/zHa8JFYXpHc**

# 17. CONCLUSIONES

El desarrollo del proyecto Creador de Personajes POO permitió aplicar los fundamentos de la Programación Orientada a Objetos mediante una aplicación que integra diferentes clases, interfaces, servicios y operaciones.

La implementación de las diferentes categorías de personajes permitió trabajar con herencia, encapsulamiento y polimorfismo, mientras que los sistemas de combate y exploración de mazmorras ampliaron las funcionalidades del programa.

La integración con MySQL mediante JDBC permitió gestionar la información de los personajes de manera persistente.

Asimismo, la incorporación del módulo de estadísticas generales permitió complementar el sistema con una herramienta para analizar la información de los personajes registrados, facilitando la consulta de cantidades, promedios y características destacadas.

Finalmente, el trabajo colaborativo mediante Git y GitHub permitió distribuir responsabilidades, desarrollar funcionalidades independientes y realizar integraciones mediante Pull Requests.

El resultado es una aplicación que reúne los aportes de los integrantes del equipo y demuestra la aplicación práctica de los conocimientos adquiridos durante el curso de Programación Orientada a Objetos.

---

**Proyecto académico desarrollado de manera colaborativa por:**

- Ariana Tiparra Reyes
- Amir Alvarez Alvarez
- Andreu Antonio Rangel
- Diana Cueva Cerna
- Fátima Gallardo Ramírez

**Evaluación Integral – Programación Orientada a Objetos.**
