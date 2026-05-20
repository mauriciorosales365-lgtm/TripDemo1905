package com.apptrip.service;

import java.util.List;
import com.apptrip.model.Trip;

public interface ITripService {
    List<Trip> buscarTodas();
    void guardar(Trip trip);
    Trip buscarPorId(Integer id);
    void eliminar(Integer id);
}
