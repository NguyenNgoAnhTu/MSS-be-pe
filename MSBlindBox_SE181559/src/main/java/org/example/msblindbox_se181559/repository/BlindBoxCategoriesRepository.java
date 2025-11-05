package org.example.msblindbox_se181559.repository;

import org.example.msblindbox_se181559.model.BlindBoxCategories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlindBoxCategoriesRepository extends JpaRepository<BlindBoxCategories,Integer> {

}
