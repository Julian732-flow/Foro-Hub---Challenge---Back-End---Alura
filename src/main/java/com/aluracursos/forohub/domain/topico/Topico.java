package com.aluracursos.forohub.domain.topico;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/* Entidad que representa la tabla 'topicos' en la base de datos.
 * Esta clase es el modelo principal del foro. */

@Entity(name = "Topico")
@Table(name = "topicos")
@Getter // Lombok: Genera automáticamente los métodos Getters
@NoArgsConstructor // Lombok: Genera un constructor vacío (obligatorio para JPA)
@AllArgsConstructor // Lombok: Genera un constructor con todos los campos
@EqualsAndHashCode(of = "id") // Lombok: Usa solo el ID para comparar objetos
public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Identificador único autoincremental

    private String titulo;
    private String mensaje;

    // Se asigna la fecha y hora actual al momento de la creación
    private LocalDateTime fechaCreacion = LocalDateTime.now();

    @Enumerated(EnumType.STRING) // Mapea el Enum como texto en la base de datos (evita guardar números)
    private StatusTopico status = StatusTopico.NO_RESPONDIDO;

    private String autor;
    private String curso;

    /* Constructor para convertir un DTO (DatosRegistroTopico) en una Entidad.
     * Este es el puente entre lo que llega por la API y lo que se guarda en MySQL. */

    public Topico(DatosRegistroTopico datos) {
        this.titulo = datos.titulo();
        this.mensaje = datos.mensaje();
        this.autor = datos.autor();
        this.curso = datos.curso();
        this.fechaCreacion = LocalDateTime.now(); // Fecha generada al momento del registro
        this.status = StatusTopico.NO_RESPONDIDO; // Estado inicial por defecto
    }
    public void actualizarDatos(DatosActualizarTopico datos) {
        if (datos.titulo() != null) {
            this.titulo = datos.titulo();
        }
        if (datos.mensaje() != null) {
            this.mensaje = datos.mensaje();
        }
        if (datos.status() != null) {
            this.status = datos.status();
        }
    }
}