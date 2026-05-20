package com.apptrip.service.db;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.apptrip.model.Categoria;
import com.apptrip.repository.CategoriaRepository;
import com.apptrip.service.ICategoriaService;

@Service
@Primary
public class CategoriaServiceJpa implements ICategoriaService {

    @Autowired
    private CategoriaRepository repo;

    @Override
    public List<Categoria> buscarTodas() {
        return repo.findAll();
    }

    @Override
    public void guardar(Categoria categoria) {
        repo.save(categoria);
    }

    @Override
    public Categoria buscarPorId(Integer id) {
        Optional<Categoria> optional = repo.findById(id);
        return optional.orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        repo.deleteById(id);
    }
}
