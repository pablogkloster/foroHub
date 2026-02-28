package com.aluracursos.foroHub.domain.topico;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface TopicoRepository extends JpaRepository<Topico, Long> {

    boolean existsByTituloAndMensaje(String titulo, String mensaje);

    // Listado general: Solo los activos
    Page<Topico> findByActivoTrue(Pageable pageable);

    @Query("""
           SELECT t FROM Topico t 
           WHERE t.activo = true 
           AND t.curso = :curso 
           AND YEAR(t.fechaCreacion) = :year
           """)
    Page<Topico> findByCursoAndAnio(String curso, int year, Pageable pageable);

    Optional<Topico> findByIdAndActivoTrue(Long id);
}
