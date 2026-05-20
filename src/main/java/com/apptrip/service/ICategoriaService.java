package com.apptrip.service;

import java.util.List;
import com.apptrip.model.Categoria;

public interface ICategoriaService {
    List<Categoria> buscarTodas();
    void guardar(Categoria categoria);
    Categoria buscarPorId(Integer id);
    void eliminar(Integer id);
}
