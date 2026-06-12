package com.codedecode.foodcatalogue.mapper;

import com.codedecode.foodcatalogue.entity.FoodItem;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import javax.persistence.AttributeConverter;
import javax.persistence.Converter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Converter
public class FoodItemListConverter implements AttributeConverter<List<FoodItem>, String> {

    private final static ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public String convertToDatabaseColumn(List<FoodItem> foodItems) {
        try {
            return foodItems == null ? "[]" : objectMapper.writeValueAsString(foodItems);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Failed to serialize FoodItem list to JSON", e);
        }
    }

    @Override
    public List<FoodItem> convertToEntityAttribute(String jsonString) {
        try {
            if (jsonString == null || jsonString.trim().isEmpty()) {
                return new ArrayList<>();
            }
            return objectMapper.readValue(jsonString, new TypeReference<List<FoodItem>>() {});
        } catch (IOException e) {
            throw new IllegalArgumentException("Failed to deserialize JSON to FoodItem list", e);
        }
    }
}
