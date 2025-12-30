package com.example.CRUDdeVuelos.services;

import com.example.CRUDdeVuelos.dtos.VueloMapper;
import com.example.CRUDdeVuelos.dtos.VueloResponseDto;
import com.example.CRUDdeVuelos.exceptions.ConflictException;
import com.example.CRUDdeVuelos.exceptions.NotFoundException;
import com.example.CRUDdeVuelos.repositories.VueloRepository;
import com.example.CRUDdeVuelos.models.Vuelo;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

@Service
public class VueloService {
    private final VueloRepository repository;

    public VueloService(VueloRepository repository) {
        this.repository = repository;}

    //Crea un nuevo vuelo
    public Vuelo crear(Vuelo vuelo) {
        if(repository.existsNombreVuelo(vuelo.getNombreVuelo(), null)){
            throw new ConflictException("Vuelo ya existente");
        }
        return repository.save(vuelo);
    }

    //Hace una lista de los vuelos activos

    public List<VueloResponseDto> listarVuelos(
            String empresa,
            String lugarLlegada,
            LocalDate fechaSalida,
            LocalDate fechaLlegada
    ) {
        return repository.findAll()
                .stream()
                .filter(v -> !v.isEliminado())

                // filtros opcionales
                .filter(v -> empresa == null || v.getEmpresa().equalsIgnoreCase(empresa))
                .filter(v -> lugarLlegada == null || v.getLugarLlegada().equalsIgnoreCase(lugarLlegada))
                .filter(v -> fechaSalida == null || v.getFechaSalida().equals(fechaSalida))
                .filter(v -> fechaLlegada == null || v.getFechaLlegada().equals(fechaLlegada))

                // 🔥 ORDEN FIJO por fecha de salida
                .sorted(Comparator.comparing(Vuelo::getFechaSalida))

                .map(VueloMapper::toDTO)
                .toList();
    }

    //Elimina o restaura un vuelo
        public void eliminarVuelo(Long id, boolean eliminar){
            Vuelo vuelo = repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Vuelo no encontrado"));
            vuelo.setEliminado(eliminar);
        }

        //Actualiza un vuelo existente
        public Vuelo actualizar(Long id, Vuelo vuelo){
        Vuelo vueloEncontrado = repository.findById(id)
                .orElseThrow(()-> new RuntimeException("Vuelo no encontrado"));

        if(repository.existsNombreVuelo(vuelo.getNombreVuelo(), id)){
            throw new ConflictException("Id de vuelo ya existente");
        }

        vueloEncontrado.setNombreVuelo(vuelo.getNombreVuelo());
        vueloEncontrado.setEmpresa(vuelo.getEmpresa());
        vueloEncontrado.setLugarLlegada(vuelo.getLugarLlegada());
        vueloEncontrado.setLugarSalida(vuelo.getLugarSalida());
        vueloEncontrado.setFechaLlegada(vuelo.getFechaLlegada());
        vueloEncontrado.setFechaSalida(vuelo.getFechaSalida());

        repository.save(vueloEncontrado);
        return vueloEncontrado;
        }

        //Obtiene un vuelo por su Id
    public VueloResponseDto obtenerPorId(Long id) {
        return VueloMapper.toDTO(
                repository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Vuelo no encontrado"))
        );
    }
    }


