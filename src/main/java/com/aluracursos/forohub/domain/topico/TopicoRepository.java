package com.aluracursos.forohub.domain.topico;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/*Interfaz para las operaciones de base de datos del Tópico.*/

public interface TopicoRepository extends JpaRepository<Topico, Long> {

    // Regla de negocio: Buscar por título y mensaje para evitar duplicados
    Optional<Topico> findByTituloAndMensaje(String titulo, String mensaje);
}