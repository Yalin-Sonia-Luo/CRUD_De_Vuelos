package com.example.CRUDdeVuelos.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class VueloRequestDto {
    //Campos que el usuario puede introducir, no incluye el id ya que es gestioando por el repositorio, ni si está eliminado
    @NotBlank(message = "Nombre del vuelo oligatorio")
    private String nombreVuelo;
    @NotBlank(message = "Nombre de empresa obligatorio")
    private String empresa;
    @NotBlank(message = "Lugar de salida obligatorio")
    private String lugarSalida;
    @NotBlank(message = "Lugar de llegada obligatorio")
    private String lugarLlegada;
    @NotNull(message = "Fecha de salida obligatoria")
    private LocalDate fechaSalida;
    @NotNull(message = "Fecha de llegada obligatoria")
    private LocalDate fechaLlegada;

}
