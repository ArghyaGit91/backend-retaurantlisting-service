package com.techcode.restaurantlisting.mapper;

import com.techcode.restaurantlisting.dto.RestaurantDTO;
import com.techcode.restaurantlisting.entity.RestaurantEntity;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface RestaurantMapper {


//@Mappings({
//        @Mapping(source = "restaurantName", target = "restaurantName"),
//        @Mapping(source = "address", target = "address"),
//        @Mapping(source = "city", target = "city"),
//        @Mapping(source = "description", target = "description")
//})
    RestaurantEntity mapRestaurantDTOToRestaurantEntity(RestaurantDTO restaurantDTO);
    RestaurantDTO mapRestaurantEntityToRestaurantDTO(RestaurantEntity restaurantEntity);
}
