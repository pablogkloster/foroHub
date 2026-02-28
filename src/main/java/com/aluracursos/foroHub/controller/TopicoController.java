package com.aluracursos.foroHub.controller;

import com.aluracursos.foroHub.domain.topico.*;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Optional;

@RestController
@RequestMapping("/topicos")
@SecurityRequirement(name = "bearer-key")
public class TopicoController {

    @Autowired
    private TopicoRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity registrar(@RequestBody @Valid DatosRegistroTopico datos, UriComponentsBuilder uriBuilder) {

        var existe = repository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje());
        if(existe) {
            return ResponseEntity.badRequest().body("Ya existe un tópico con el mismo nombre y mensaje!");
        }

        var topico = new Topico(datos);
        repository.save(topico);

        var uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();

        return ResponseEntity.created(uri).body(new DatosDetalleTopico(topico));
    }

    @GetMapping("/{id}")
    public ResponseEntity detallar(@PathVariable Long id) {
        // Buscamos solo si está activo. Si no, lanzamos la excepción que maneja tu GestorDeErrores
        var topico = repository.findByIdAndActivoTrue(id)
                .orElseThrow(() -> new IllegalArgumentException("No se encontró el tópico o ha sido eliminado."));

        return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }

    @GetMapping
    public ResponseEntity<Page<DatosListadoTopico>> listar(
            @RequestParam(required = false) String curso,
            @RequestParam(required = false) Integer year,
            @org.springdoc.core.annotations.ParameterObject Pageable paginacion) {

        Page<Topico> pagina;

        if (curso != null && year != null) {
            pagina = repository.findByCursoAndAnio(curso, year, paginacion);
        } else {
            pagina = repository.findByActivoTrue(paginacion);
        }

        // Convertimos la página de entidad a página de DTO
        var respuesta = pagina.map(DatosListadoTopico::new);

        return ResponseEntity.ok(respuesta);
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity actualizar(@PathVariable Long id, @RequestBody @Valid DatosActualizarTopico datos) {
        var topico = repository.findByIdAndActivoTrue(id)
                .orElseThrow(() -> new IllegalArgumentException("No se puede actualizar un tópico inexistente o eliminado."));

        topico.actualizarDatos(datos);
        return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }

    @DeleteMapping("/{id}")
    @Transactional // Muy importante para que los cambios se guarden al final del método
    public ResponseEntity eliminar(@PathVariable Long id) {
        // 1. Buscamos el tópico en la base de datos
        var topico = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No se encontró el tópico con ID: " + id));

        // 2. Llamamos al método de la ENTIDAD que cambia el booleano
        topico.eliminar();

        // Al terminar el método, @Transactional detecta el cambio y hace un UPDATE automático
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/todos")
    public ResponseEntity<Page<DatosListadoTopico>> listarTodo(
            @org.springdoc.core.annotations.ParameterObject
            @PageableDefault(size = 10, sort = {"fechaCreacion"}, direction = Sort.Direction.ASC)
            Pageable paginacion) {

        var pagina = repository.findAll(paginacion).map(DatosListadoTopico::new);
        return ResponseEntity.ok(pagina);
    }
}
