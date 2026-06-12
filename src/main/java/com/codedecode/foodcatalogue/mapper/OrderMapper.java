package com.codedecode.foodcatalogue.mapper;

import com.codedecode.foodcatalogue.dto.OrderDTO;
import com.codedecode.foodcatalogue.dto.OrderDTOFromFE;
import com.codedecode.foodcatalogue.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface OrderMapper {

    OrderMapper INSTANCE = Mappers.getMapper(OrderMapper.class);

    // 1. From Front-End Payload -> Database Entity
    // ✅ FIX: Use "restaurant.id" and the direct "userId" as recommended by the compiler
    @Mapping(target = "restaurantId", source = "restaurant.id")
    @Mapping(target = "userId", source = "userId")
    Order mapOrderDTOToOrder(OrderDTOFromFE orderDTO);

    // 2. From Database Entity -> API Response DTO
    @Mapping(target = "restaurant", ignore = true)
    @Mapping(target = "userDTO", ignore = true)
    OrderDTO mapOrderToOrderDTO(Order order);
}
