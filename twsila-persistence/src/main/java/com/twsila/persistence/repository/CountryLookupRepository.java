package com.twsila.persistence.repository;

import com.twsila.common.entity.lookup.CountryLookup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CountryLookupRepository extends JpaRepository<CountryLookup, Long> {
    List<CountryLookup> findAllByLanguage(String language);
}
