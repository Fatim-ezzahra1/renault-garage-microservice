package com.renault.repository;

import com.renault.model.Garage;
import com.renault.model.enums.FuelType;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GarageRepository extends JpaRepository<Garage, Long> {

    @Query("SELECT DISTINCT g FROM Garage g JOIN g.vehicles v WHERE v.fuelType = :type")
    List<Garage> findGaragesByVehicleFuelType(@Param("type") FuelType fuelType);
    @Query("SELECT DISTINCT g FROM Garage g JOIN g.vehicles v JOIN v.accessories a WHERE a.name = :accessory")
    List<Garage> findGaragesByAccessoryName(@Param("accessory") String accessoryName);
}
