package com.codedecode.foodcatalogue.service;

import com.codedecode.foodcatalogue.dto.OrderDTO;
import com.codedecode.foodcatalogue.dto.OrderDTOFromFE;
import com.codedecode.foodcatalogue.dto.UserDTO;
import com.codedecode.foodcatalogue.entity.Order;
import com.codedecode.foodcatalogue.mapper.OrderMapper;
import com.codedecode.foodcatalogue.repo.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {
    @Autowired
    OrderRepo orderRepo;
    @Autowired
    RestTemplate restTemplate;

    public OrderDTO saveOrderInDb(OrderDTOFromFE orderDetails) {
        Order orderToBeSaved =  orderRepo.save(OrderMapper.INSTANCE.mapOrderDTOToOrder(orderDetails));
        return OrderMapper.INSTANCE.mapOrderToOrderDTO(orderToBeSaved);
    }

    private UserDTO fetchUserDetailsFromUserId(Integer userId) {
       return restTemplate.getForObject("http://USER-SERVICE/user/fetchUserById/" + userId, UserDTO.class);
    }
}
