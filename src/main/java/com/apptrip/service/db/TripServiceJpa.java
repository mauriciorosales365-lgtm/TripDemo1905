package com.apptrip.service.db;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.apptrip.model.Trip;
import com.apptrip.repository.TripRepository;
import com.apptrip.service.ITripService;

@Service
@Primary
public class TripServiceJpa implements ITripService {

    @Autowired
    private TripRepository repo;

    @Override
    public List<Trip> buscarTodas() {
        return repo.findAll();
    }

    @Override
    public void guardar(Trip trip) {
        repo.save(trip);
    }

    @Override
    public Trip buscarPorId(Integer id) {
        Optional<Trip> optional = repo.findById(id);
        return optional.orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        repo.deleteById(id);
    }
}
