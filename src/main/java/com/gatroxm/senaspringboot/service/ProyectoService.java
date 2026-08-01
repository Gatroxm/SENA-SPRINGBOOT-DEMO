package com.gatroxm.senaspringboot.service;

import com.gatroxm.senaspringboot.dto.ProyectoRequest;
import com.gatroxm.senaspringboot.dto.ProyectoResponse;
import com.gatroxm.senaspringboot.entity.Proyecto;
import com.gatroxm.senaspringboot.exception.ResourceNotFoundException;
import com.gatroxm.senaspringboot.repository.ProyectoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProyectoService {

    private static final String MENSAJE_NO_ENCONTRADO = "No se encontró el proyecto con id: ";

    private final ProyectoRepository proyectoRepository;

    @Transactional(readOnly = true)
    public List<ProyectoResponse> findAll() {
        return proyectoRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProyectoResponse findById(Long id) {
        Proyecto proyecto = proyectoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(MENSAJE_NO_ENCONTRADO + id));
        return toResponse(proyecto);
    }

    @Transactional
    public ProyectoResponse create(ProyectoRequest request) {
        Proyecto proyecto = Proyecto.builder()
                .nombre(trim(request.getNombre()))
                .descripcion(trim(request.getDescripcion()))
                .tecnologia(trim(request.getTecnologia()))
                .estado(trim(request.getEstado()))
                .build();
        return toResponse(proyectoRepository.save(proyecto));
    }

    @Transactional
    public ProyectoResponse update(Long id, ProyectoRequest request) {
        Proyecto proyecto = proyectoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(MENSAJE_NO_ENCONTRADO + id));
        proyecto.setNombre(trim(request.getNombre()));
        proyecto.setDescripcion(trim(request.getDescripcion()));
        proyecto.setTecnologia(trim(request.getTecnologia()));
        proyecto.setEstado(trim(request.getEstado()));
        return toResponse(proyectoRepository.save(proyecto));
    }

    @Transactional
    public void delete(Long id) {
        Proyecto proyecto = proyectoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(MENSAJE_NO_ENCONTRADO + id));
        proyectoRepository.delete(proyecto);
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }

    private ProyectoResponse toResponse(Proyecto proyecto) {
        return ProyectoResponse.builder()
                .id(proyecto.getId())
                .nombre(proyecto.getNombre())
                .descripcion(proyecto.getDescripcion())
                .tecnologia(proyecto.getTecnologia())
                .estado(proyecto.getEstado())
                .build();
    }
}
