package com.twsila.persistence.repository.lookup;

import com.twsila.common.entity.related_entity.CarModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Set;

public interface CarModelRepository extends JpaRepository<CarModel, Long> {
    @Query("select c from CarModel c where c.carManufacturer.showInTwsila = true ")
    Set<CarModel> findAllEnabled();
}
