package com.medichat.healthcarebot;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdviceRepository extends JpaRepository<Advice, Integer> {

    List<Advice> findByDiseaseContainingAndMinAgeLessThanEqualAndMaxAgeGreaterThanEqual(
            String disease, int age1, int age2
    );
}