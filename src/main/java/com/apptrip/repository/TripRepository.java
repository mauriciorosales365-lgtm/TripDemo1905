
package com.apptrip.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.apptrip.model.Trip;

public interface TripRepository extends JpaRepository<Trip, Integer> {
}
