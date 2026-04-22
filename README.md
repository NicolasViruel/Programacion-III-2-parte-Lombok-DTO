# Lombok y DTO en Java
### Descripción

Este proyecto demuestra el uso de Lombok y DTOs (Data Transfer Objects) en aplicaciones Java, con el objetivo de:

Reducir código repetitivo (boilerplate)
Mejorar la legibilidad del código
Facilitar el transporte de datos entre capas
Aplicar buenas prácticas en arquitectura backend

### Tecnologías utilizadas
Java 14+
Lombok
(Opcional) Spring Boot
(Opcional) MapStruct / ModelMapper
### ¿Qué es Lombok?

Lombok es una librería que permite generar código automáticamente mediante anotaciones.

### Principales anotaciones
@Getter / @Setter → Generan getters y setters
@Data → Incluye getters, setters, toString, equals, hashCode
@Builder → Implementa el patrón Builder
@Value → Crea objetos inmutables
@EqualsAndHashCode → Genera métodos de comparación
@ToString → Genera método toString()
@NonNull → Valida que un campo no sea nulo
@SuperBuilder → Builder con soporte para herencia
### ¿Qué es un DTO?

Un DTO (Data Transfer Object) es un objeto que se utiliza para transportar datos entre capas o sistemas.

### Objetivos del DTO
Evitar exponer entidades del dominio
Transportar datos en APIs (Request / Response)
Separar lógica de negocio de la representación de datos

### Conclusión

El uso combinado de Lombok y DTOs permite escribir código más limpio, mantenible y profesional.

Además, con la introducción de Records en Java, se simplifica aún más la creación de objetos inmutables para transporte de datos.

### Autor

Proyecto realizado como parte del estudio de Programación / Backend en Java. / Nicolas Viruel
