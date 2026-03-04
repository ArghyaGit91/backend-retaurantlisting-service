package com.techcode.restaurantlisting.bl;

import com.google.gson.Gson;
import com.techcode.restaurantlisting.dto.RestaurantDTO;
import com.techcode.restaurantlisting.entity.RestaurantEntity;
import com.techcode.restaurantlisting.mapper.RestaurantMapper;
import com.techcode.restaurantlisting.service.RestaurantService;
import com.techcode.restaurantlisting.ui.response.BaseUIResponse;
import com.techcode.restaurantlisting.ui.response.RestaurantResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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
        List<RestaurantDTO> restaurantDTOList = restaurantList.stream().map(restaurantMapper::mapRestaurantEntityToRestaurantDTO).toList();
        restaurantResponse.setRestaurantList(restaurantDTOList);

        return restaurantResponse;
    }

    public BaseUIResponse saveRestaurant(RestaurantDTO restaurantDTO) {

        RestaurantEntity restaurantEntity = restaurantService.saveRestaurant(
                restaurantMapper.mapRestaurantDTOToRestaurantEntity(restaurantDTO)
        );
//        BaseUIResponse response = new BaseUIResponse();
        if (restaurantEntity!= null){

            return new BaseUIResponse();
        }
        return null;
    }

    public RestaurantResponse getRestaurantById(Integer id) {
        Optional<RestaurantEntity> restaurant = restaurantService.getRestaurantById(id);
        RestaurantDTO restaurantDTO = null;
        if (restaurant.isPresent()) {
            Gson gson = new Gson();
            String json = gson.toJson(restaurant.get());
            log.info("RestaurantEntity: -{}",json);
            restaurantDTO = restaurantMapper.mapRestaurantEntityToRestaurantDTO(restaurant.get());
        }
        RestaurantResponse restaurantResponse = new RestaurantResponse();
        restaurantResponse.setRestaurantDTO(restaurantDTO);

        return restaurantResponse;
    }
}
