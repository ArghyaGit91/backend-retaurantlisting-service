package com.techcode.restaurantlisting.repository;

import com.techcode.restaurantlisting.dto.Restaurant;
import com.techcode.restaurantlisting.entity.RestaurantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RestaurantRepository extends JpaRepository<RestaurantEntity, Integer> {
    @Query(value = "select * from restaurant_entity where id = :id",nativeQuery = true)
    Optional<RestaurantEntity> getRestaurantById(Integer id);


    @Query("""
        SELECT new com.techcode.restaurantlisting.dto.Restaurant(
            r.id,
            r.restaurantName,
            r.address,
            r.city,
            r.description
        )
        FROM RestaurantEntity r
        WHERE r.id = :id
    """)
    Optional<Restaurant> getRestaurantByIdInternal(@Param("id") Integer id);


}
