package com.techcode.restaurantlisting.controller;

import com.techcode.restaurantlisting.bl.RestaurantBL;
import com.techcode.restaurantlisting.dto.Restaurant;
import com.techcode.restaurantlisting.ui.response.BaseUIResponse;
import com.techcode.restaurantlisting.ui.response.RestaurantResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/restaurant")
public class RestaurantController {

    @Autowired
    private RestaurantBL restaurantBL;

    @GetMapping(value = "/api/fetchAllRestaurant",produces = "application/json")
    public ResponseEntity<RestaurantResponse> getAllRestaurants(){

        RestaurantResponse restaurantResponse = restaurantBL.getAllRestaurants();

        return new ResponseEntity<>(restaurantResponse, HttpStatus.OK);
    }

    @GetMapping(value = "/api/fetchRestaurant/{id}",produces = "application/json")
    public ResponseEntity<RestaurantResponse> getRestaurantById(@PathVariable("id") Integer id){

        RestaurantResponse restaurantResponse = restaurantBL.getRestaurantById(id);

        return new ResponseEntity<>(restaurantResponse, HttpStatus.OK);
    }

    @PostMapping(value = "/api/addRestaurant", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<BaseUIResponse> saveRestaurantInDB(@RequestBody @Valid Restaurant restaurant){

        BaseUIResponse response = restaurantBL.saveRestaurant(restaurant);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping(value = "/internal/fetchRestaurant/{id}",produces = "application/json")
    public ResponseEntity<Restaurant> getRestaurantByIdInternal(@PathVariable("id") Integer id){

        Restaurant restaurantResponse = restaurantBL.getRestaurantByIdInternal(id);

        return new ResponseEntity<>(restaurantResponse, HttpStatus.OK);
    }
}
