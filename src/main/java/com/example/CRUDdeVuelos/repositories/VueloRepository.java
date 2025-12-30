package com.example.CRUDdeVuelos.repositories;

import com.example.CRUDdeVuelos.models.Vuelo;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;

@Repository
public class VueloRepository {
    private final Map<Long, Vuelo> vuelos = new HashMap<>();
    private Long contadorId = 1L;

    public VueloRepository() {
        save(new Vuelo(contadorId++,"AX47291", "Qatar airways", "Madrid", "Doha", LocalDate.of(2025, 12, 6 ), LocalDate.of(2025,12,7)));
        save(new Vuelo(contadorId++, "QJ903158", "Iberia", "Valencia", "Mallorca", LocalDate.of(2026, 2, 16 ), LocalDate.of(2026, 2, 16 )));
        save(new Vuelo(contadorId++, "LT225904", "ANA All Nippon Airways", "Roma", "Japon", LocalDate.of(2025, 12, 19 ), LocalDate.of(2025,12,20)));
        save(new Vuelo(contadorId++, "BR781036", "Hainan Airlines", "EEUU", "Xi'an", LocalDate.of(2026, 5, 22 ), LocalDate.of(2026, 5, 23 )));
        save(new Vuelo(contadorId++, "XM549827", "Ryanair", "Madrid", "Mexico", LocalDate.of(2026, 8, 25 ), LocalDate.of(2026, 8, 26)));
        save(new Vuelo(contadorId++, "FV112945", "Iberia", "Barcelona", "Lanzarote", LocalDate.of(2025, 6, 13 ), LocalDate.of(2025, 6, 13 )));
        save(new Vuelo(contadorId++, "CP760331", "Ryanair", "Madrid", "Fuerteventura", LocalDate.of(2027, 7, 6 ), LocalDate.of(2027, 7, 6)));
        save(new Vuelo(contadorId++, "ZN308492", "Avianca", "Bogotá", "Lima", LocalDate.of(2026, 11, 20 ), LocalDate.of(2026, 11, 20 )));
        save(new Vuelo(contadorId++, "HK992570", "Gol Linhas Aéreas", "São Paulo", "Río de Janeiro", LocalDate.of(2026, 1, 9 ), LocalDate.of(2026, 1, 10)));
        save(new Vuelo(contadorId++, "TR614782", "Air Canada", "Toronto", "Chicago", LocalDate.of(2025, 12, 12 ), LocalDate.of(2025,12,12)));
    }

    //guarda el vuelo en el repositorio
   public  Vuelo save(Vuelo vuelo){
        if (vuelo.getId() == null) {
            vuelo.setId(contadorId++);
        }
        vuelos.put(vuelo.getId(), vuelo);
        return vuelo;
   }

   //Devuelve todos los vuelos almacenados
    public List<Vuelo> findAll() {
        return new ArrayList<>(vuelos.values());
    }

    //Busca un vuelo por ID
   public Optional<Vuelo> findById(Long id){
        return Optional.ofNullable(vuelos.get(id));
   }

   //Comprueba si existe un vuelo con el mismmo nombre
   public boolean existsNombreVuelo(String nombreVuelo, Long id){
        return vuelos.values().stream().anyMatch(v -> v.getNombreVuelo().equalsIgnoreCase(nombreVuelo)&& (!v.getId().equals(id)));
   }

}
