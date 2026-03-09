package com.example.propertyapi.service;

import com.example.propertyapi.model.Property;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PropertyService {

    private List<Property> properties = new ArrayList<>();
    private Long idCounter = 1L;

    public Property addProperty(Property property) {

        property.setId(idCounter++);
        properties.add(property);

        return property;
    }

    public List<Property> getAllProperties() {
        return properties;
    }
}