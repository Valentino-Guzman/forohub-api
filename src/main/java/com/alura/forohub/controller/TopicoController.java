package com.alura.forohub.controller;

import com.alura.forohub.domain.curso.CursoRepository;
import com.alura.forohub.domain.topico.*;
import com.alura.forohub.domain.usuario.Usuario;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Optional;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    TopicoRepositorio topicoRepositorio;

    @Autowired
    CursoRepository cursoRepository;

    @GetMapping
    public ResponseEntity<Page<DatosObtenerTopico>> obtenerTopicos(@PageableDefault(size = 10, sort = {"titulo"}) Pageable paginacion) {
        var page = topicoRepositorio.findAll(paginacion).map(DatosObtenerTopico::new);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity detallarTopico(@PathVariable Long id) {
        return topicoRepositorio.findById(id)
                .map(topico -> ResponseEntity.ok(new DatosObtenerTopico(topico)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Transactional
    public ResponseEntity registrarTopico(@RequestBody @Valid DatosRegistroTopico datos, @AuthenticationPrincipal Usuario usuario , UriComponentsBuilder uriComponentsBuilder) {
        var curso = cursoRepository.getReferenceById(datos.cursoId());
        var topico = new Topico(datos, usuario, curso);

        topicoRepositorio.save(topico);

        var uri = uriComponentsBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();

        return ResponseEntity.created(uri).body(new DatosRegistroTopico(datos));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity actualizarTopico(@PathVariable Long id, @RequestBody DatosActualizaTopico datos) {
        Optional<Topico> topico = topicoRepositorio.findById(id);

        if (topico.isPresent()) {
            Topico topicoActualizado = topico.get();
            topicoActualizado.actualizar(datos);
            return ResponseEntity.ok(new DatosObtenerTopico(topicoActualizado));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity eliminarTopico(@PathVariable Long id) {
        var topico = topicoRepositorio.findById(id);

        if (topico.isPresent()) {
            Topico topicoEliminado = topico.get();
            topicoRepositorio.delete(topicoEliminado);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
