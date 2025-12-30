package com.example.CRUDdeVuelos.dtos;

import com.example.CRUDdeVuelos.models.Vuelo;
import jakarta.validation.Valid;

public class VueloMapper {

    //Convierte un VueloRequestDto (lo que llega desde el cliente), en un objeto Vuelo (modelo interno de la aplicación).
    public static Vuelo toModel(VueloRequestDto dto) {

        //Se usa al CREAR o ACTUALIZAR un vuelo.
        Vuelo v = new Vuelo();
        //No se asigna el id porque lo gestiona el repositorio.
        v.setNombreVuelo(dto.getNombreVuelo());
        v.setEmpresa(dto.getEmpresa());
        v.setFechaSalida(dto.getFechaSalida());
        v.setFechaLlegada(dto.getFechaLlegada());
        v.setLugarSalida(dto.getLugarSalida());
        v.setLugarLlegada(dto.getLugarLlegada());
        return v;
    }

    //Convierte un objeto Vuelo, en un VueloResponseDto
    public static VueloResponseDto toDTO(Vuelo vuelo) {
        return new VueloResponseDto(
                vuelo.getId(),
                vuelo.getNombreVuelo(),
                vuelo.getEmpresa(),
                vuelo.getLugarSalida(),
                vuelo.getLugarLlegada(),
                vuelo.getFechaSalida(),
                vuelo.getFechaLlegada(),
                vuelo.isEliminado()
        );
    }
}
