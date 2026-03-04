package com.techcode.restaurantlisting.bl;

import com.google.gson.Gson;
import com.techcode.restaurantlisting.dto.Restaurant;
import com.techcode.restaurantlisting.entity.RestaurantEntity;
import com.techcode.restaurantlisting.mapper.RestaurantMapper;
import com.techcode.restaurantlisting.service.RestaurantService;
import com.techcode.restaurantlisting.ui.response.BaseUIResponse;
import com.techcode.restaurantlisting.ui.response.RestaurantResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@Slf4j
@RefreshScope
public class RestaurantBL {

    @Autowired
    private RestaurantService restaurantService;

    private final RestaurantMapper restaurantMapper;

    @Autowired
    public RestaurantBL(RestaurantMapper restaurantMapper) {
        this.restaurantMapper = restaurantMapper;
    }

    public RestaurantResponse getAllRestaurants() {
        RestaurantResponse restaurantResponse = new RestaurantResponse();
        List<RestaurantEntity> restaurantList = restaurantService.getAllRestaurants();
//        List<RestaurantDTO> restaurantDTOList = restaurantList.stream().map( restaurantEntity -> restaurantMapper.mapRestaurantEntityToRestaurantDTO(restaurantEntity)).toList();
        List<Restaurant> restaurantDTOList = restaurantList.stream().map(restaurantMapper::mapRestaurantEntityToRestaurantDTO).toList();
        restaurantResponse.setRestaurantList(restaurantDTOList);

        return restaurantResponse;
    }

    public BaseUIResponse saveRestaurant(Restaurant restaurant) {

        RestaurantEntity restaurantEntity = restaurantService.saveRestaurant(
                restaurantMapper.mapRestaurantDTOToRestaurantEntity(restaurant)
        );
//        BaseUIResponse response = new BaseUIResponse();
        if (restaurantEntity!= null){

            return new BaseUIResponse();
        }
        return null;
    }

    public RestaurantResponse getRestaurantById(Integer id) {
        Optional<RestaurantEntity> restaurant = restaurantService.getRestaurantById(id);
        Restaurant restaurantDTO = null;
        if (restaurant.isPresent()) {
            Gson gson = new Gson();
            String json = gson.toJson(restaurant.get());
            log.info("RestaurantEntity: -{}",json);
            restaurantDTO = restaurantMapper.mapRestaurantEntityToRestaurantDTO(restaurant.get());
        }
        RestaurantResponse restaurantResponse = new RestaurantResponse();
        restaurantResponse.setRestaurant(restaurantDTO);

        return restaurantResponse;
    }

    public Restaurant getRestaurantByIdInternal(Integer id) {
        Optional<Restaurant> restaurant = restaurantService.getRestaurantByIdInternal(id);
        Restaurant restaurantResponse = null;
        if (restaurant.isPresent()) {
            Gson gson = new Gson();
            String json = gson.toJson(restaurant.get());
            log.info("RestaurantEntity: -{}",json);
//            restaurantDTO = restaurantMapper.mapRestaurantEntityToRestaurantDTO(restaurant.get());
            restaurantResponse = restaurant.get();
        }


        return restaurantResponse;
    }
}
