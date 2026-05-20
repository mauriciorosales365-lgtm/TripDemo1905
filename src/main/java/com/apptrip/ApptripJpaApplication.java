
package com.apptrip;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.apptrip.model.*;
import com.apptrip.repository.*;

@SpringBootApplication
public class ApptripJpaApplication implements CommandLineRunner {

    @Autowired
    private CategoriaRepository repoCategoria;

    @Autowired
    private TripRepository repoTrip;

    public static void main(String[] args) {
        SpringApplication.run(ApptripJpaApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        Categoria cat = new Categoria();
        cat.setNombre("Aventura");
        repoCategoria.save(cat);

        Trip trip = new Trip();
        trip.setDestino("El Tunco");
        trip.setPrecio(50);
        trip.setCategoria(cat);

        repoTrip.save(trip);

        repoTrip.findAll().forEach(t -> {
            System.out.println(t.getDestino() + " - " + t.getCategoria().getNombre());
        });
    }
}
