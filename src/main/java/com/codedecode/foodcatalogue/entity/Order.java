package com.codedecode.foodcatalogue.entity;

import com.codedecode.foodcatalogue.dto.FoodItemsDTO;
import com.codedecode.foodcatalogue.mapper.FoodItemListConverter;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "orders") // ✅ FIX: This forces PostgreSQL to use a valid, unreserved table name
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer orderId;

    @Convert(converter = FoodItemListConverter.class)
    @Column(columnDefinition = "text")
    private List<FoodItemsDTO> foodItemsList;

    private Integer restaurantId;
    private Integer userId;
}
