package com.micro.perfume.model.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PerfumeDTO {

    private Long id;
    private String nombre;
    private String marca;
    private Integer precio;
    private String imagen;
    private String genero;
    private List<String> notas;
    private String descripcion;
    private Boolean masVendido;
    private Boolean nuevo;
    private Boolean oferta;

}
