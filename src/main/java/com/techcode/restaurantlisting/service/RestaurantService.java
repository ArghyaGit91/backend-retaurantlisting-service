package com.techcode.restaurantlisting.service;

import com.techcode.restaurantlisting.dto.RestaurantDTO;
import com.techcode.restaurantlisting.entity.RestaurantEntity;
import com.techcode.restaurantlisting.mapper.RestaurantMapper;
import com.techcode.restaurantlisting.repository.RestaurantRepository;
import com.techcode.restaurantlisting.ui.response.BaseUIResponse;
import com.techcode.restaurantlisting.ui.response.RestaurantResponse;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    @Autowired
    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    public List<RestaurantEntity> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    public RestaurantEntity saveRestaurant(RestaurantEntity restaurantEntity) {
        return restaurantRepository.save(restaurantEntity);
    }

    public Optional<RestaurantEntity> getRestaurantById(Integer id) {

        return restaurantRepository.getRestaurantById(id);
    }
}
