package com.popa.foodcatalog.repository;

import com.popa.foodcatalog.entity.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FoodCatalogRepository extends JpaRepository<FoodItem, Integer> {


    List<FoodItem> findByRestaurantId(Integer id);
}
