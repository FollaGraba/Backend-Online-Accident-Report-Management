package com.spring.Econstat.Reposotories;

import com.spring.Econstat.Entities.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleReposotory extends JpaRepository<Vehicle,Long> {
}
