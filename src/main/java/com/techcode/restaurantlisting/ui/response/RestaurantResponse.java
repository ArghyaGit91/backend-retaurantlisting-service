package com.techcode.restaurantlisting.ui.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.techcode.restaurantlisting.dto.RestaurantDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RestaurantResponse extends BaseUIResponse implements Serializable {

    @JsonProperty("restaurant")
    RestaurantDTO restaurantDTO;

    private List<RestaurantDTO> restaurantList = new ArrayList<>();


}
