package com.twsila.persistence.repository.lookup;

import com.twsila.common.entity.related_entity.CarManufacturer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Set;

public interface CarManufacturerRepository extends JpaRepository<CarManufacturer, Long> {
    @Query("select cm from CarManufacturer cm where cm.showInTwsila = true AND cm.produceBus is true")
    Set<CarManufacturer> findAllBusManufacturersAndShowInTwsilaIsTrue();

    @Query("select cm from CarManufacturer cm where cm.showInTwsila = true AND cm.produceSedan is true")
    Set<CarManufacturer> findAllSedanManufacturersAndShowInTwsilaIsTrue();
}
