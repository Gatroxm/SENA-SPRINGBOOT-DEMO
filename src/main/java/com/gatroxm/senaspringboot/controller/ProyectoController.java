package com.gatroxm.senaspringboot.controller;

import com.gatroxm.senaspringboot.dto.ProyectoRequest;
import com.gatroxm.senaspringboot.dto.ProyectoResponse;
import com.gatroxm.senaspringboot.service.ProyectoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
@RequiredArgsConstructor
@Tag(name = "Proyecto", description = "Operaciones CRUD sobre la entidad Proyecto")
public class ProyectoController {

    private final ProyectoService proyectoService;

    @GetMapping
    @Operation(summary = "Listar todos los proyectos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Listado de proyectos obtenido correctamente")
    })
    public ResponseEntity<List<ProyectoResponse>> findAll() {
        return ResponseEntity.ok(proyectoService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar un proyecto por su id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Proyecto encontrado"),
            @ApiResponse(responseCode = "404", description = "Proyecto no encontrado")
    })
    public ResponseEntity<ProyectoResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(proyectoService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo proyecto")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Proyecto creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<ProyectoResponse> create(@Valid @RequestBody ProyectoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(proyectoService.create(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un proyecto existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Proyecto actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Proyecto no encontrado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<ProyectoResponse> update(@PathVariable Long id, @Valid @RequestBody ProyectoRequest request) {
        return ResponseEntity.ok(proyectoService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un proyecto por su id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Proyecto eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Proyecto no encontrado")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        proyectoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
