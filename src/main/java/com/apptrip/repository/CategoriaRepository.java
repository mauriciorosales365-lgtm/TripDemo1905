
package com.apptrip.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.apptrip.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}
