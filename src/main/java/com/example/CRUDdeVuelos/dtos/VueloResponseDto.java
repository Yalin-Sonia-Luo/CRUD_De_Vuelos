package com.example.CRUDdeVuelos.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class VueloResponseDto {
    //Datos que devuelve la api al cliente (GET, POST, PUT)
    private Long id;
    private String nombreVuelo;
    private String empresa;
    private String lugarSalida;
    private String lugarLlegada;
    private LocalDate fechaSalida;
    private LocalDate fechaLlegada;
    private boolean eliminado;
}
