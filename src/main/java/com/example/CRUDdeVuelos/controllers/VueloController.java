package com.example.CRUDdeVuelos.controllers;

import com.example.CRUDdeVuelos.dtos.VueloMapper;
import com.example.CRUDdeVuelos.dtos.VueloRequestDto;
import com.example.CRUDdeVuelos.dtos.VueloResponseDto;
import com.example.CRUDdeVuelos.models.ApiResponse;
import com.example.CRUDdeVuelos.services.VueloService;
import com.example.CRUDdeVuelos.models.Vuelo;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/vuelos")
public class VueloController {
    private final VueloService service;
    public VueloController(VueloService service){this.service = service;
    }

    //permite crear un nuevo vuelo con los parametros establecidos
    @PostMapping
    public ResponseEntity<ApiResponse<VueloResponseDto>> crear(@Valid @RequestBody VueloRequestDto vuelo){
        Vuelo vueloCreado = service.crear(VueloMapper.toModel(vuelo));

        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true, "Vuelo creado", VueloMapper.toDTO(vueloCreado)));
    }

    //Recibe los vuelos existentes para mostrarlos ordenados en la aplicacion
    //Si el vuelo está eliminado no se mostrará
    @GetMapping
    public ResponseEntity<ApiResponse<List<VueloResponseDto>>> listar(
            @RequestParam(required = false) String empresa,
            @RequestParam(required = false) String lugarLlegada,
            @RequestParam(required = false) LocalDate fechaSalida,
            @RequestParam(required = false) LocalDate fechaLlegada

    ) {
        List<VueloResponseDto> vuelos = service.listarVuelos(
                empresa,
                lugarLlegada,
                fechaSalida,
                fechaLlegada

        );

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Lista de vuelos", vuelos)
        );
    }

    //Muestra el vuelo con el id correspondiente, te indica si el vuelo está eliminado
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<VueloResponseDto>> obtenerPorId(@PathVariable Long id) {
        VueloResponseDto vuelo = service.obtenerPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true, "Vuelo encontrado", vuelo));
    }

    //Elimina un vuelo existente (borrado lógico, no se borra, se marca como eliminado)
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id){
        service.eliminarVuelo(id, true);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true, "Vuelo eliminado correctamente", null));
    }

    //Restaura el vuelo eliminado
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<VueloResponseDto>> restaurar(@PathVariable Long id) {
        service.eliminarVuelo(id, false);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true, "Vuelo restaurado correctamente", null));
    }

    //Permite actualizar un vuelo
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<VueloResponseDto>> actualizarVuelo(@PathVariable Long id, @Valid @RequestBody VueloRequestDto vuelo) {
        Vuelo usuarioModificado = service.actualizar(id, VueloMapper.toModel(vuelo));
        return ResponseEntity.status(HttpStatus.OK).body(new  ApiResponse<>(true, "Usuario modificado", VueloMapper.toDTO(usuarioModificado)));
    }
}

