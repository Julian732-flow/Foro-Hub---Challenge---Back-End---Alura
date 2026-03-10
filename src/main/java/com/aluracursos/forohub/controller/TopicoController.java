package com.aluracursos.forohub.controller;

import com.aluracursos.forohub.domain.topico.*;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository repository;

    @PostMapping
    @Transactional
    public void registrarTopico(@RequestBody @Valid DatosRegistroTopico datos) {
        // Regla de negocio: Verificar duplicados (mismo título y mensaje)
        var duplicado = repository.findByTituloAndMensaje(datos.titulo(), datos.mensaje());
        if (duplicado.isPresent()) {
            throw new RuntimeException("Este tópico ya existe en el foro.");
        }

        // Si no es duplicado, guardamos en la base de datos
        repository.save(new Topico(datos));
        System.out.println("Tópico registrado con éxito en MySQL.");
    }
    @GetMapping
    public Page<DatosListadoTopico> listarTopicos(
            @PageableDefault(size = 10, sort = "fechaCreacion", direction = Sort.Direction.ASC) Pageable paginacion) {
        // repository.findAll(paginacion) trae los datos paginados de MySQL
        // .map(DatosListadoTopico::new) convierte cada Tópico en un DTO para la respuesta
        return repository.findAll(paginacion).map(DatosListadoTopico::new);
    }
    @GetMapping("/{id}")
    public ResponseEntity detallarTopico(@PathVariable Long id) {
        // Verificamos si el tópico existe antes de intentar mostrarlo
        if (!repository.existsById(id)) {
            throw new RuntimeException("El tópico con el ID suministrado no existe.");
        }

        // Buscamos el tópico por su ID
        var topico = repository.getReferenceById(id);

        // Retornamos los datos envueltos en un DTO para mayor seguridad
        return ResponseEntity.ok(new DatosListadoTopico(topico));
    }
    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity actualizarTopico(@PathVariable Long id, @RequestBody @Valid DatosActualizarTopico datos) {
        var topicoOptional = repository.findById(id);
        if (topicoOptional.isEmpty()) {
            throw new RuntimeException("No se encontró el tópico con el ID proporcionado.");
        }
        var topico = topicoOptional.get();
        topico.actualizarDatos(datos);
        return ResponseEntity.ok(new DatosListadoTopico(topico));
    }
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity eliminarTopico(@PathVariable Long id) {
        // 1. Verificar si existe usando findById para obtener un Optional (como sugiere tu guía)
        var topicoOptional = repository.findById(id);

        if (topicoOptional.isEmpty()) {
            throw new RuntimeException("No se puede eliminar: el tópico con el ID suministrado no existe.");
        }

        // 2. Ejecutar la eliminación física en la base de datos
        repository.deleteById(id);

        // 3. Retornar una respuesta 204 No Content (estándar para eliminaciones exitosas)
        return ResponseEntity.noContent().build();
    }
}