package com.gatroxm.senaspringboot.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProyectoResponse {

    private Long id;
    private String nombre;
    private String descripcion;
    private String tecnologia;
    private String estado;
}
