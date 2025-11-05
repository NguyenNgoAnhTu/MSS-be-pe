package org.example.msbrand_se181559.repository;


import org.example.msbrand_se181559.model.BlindBoxes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlindBoxesRepository extends JpaRepository<BlindBoxes, Integer> {
}
