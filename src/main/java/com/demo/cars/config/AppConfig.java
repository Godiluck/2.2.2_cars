package com.demo.cars.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class AppConfig {

    @Value("${app.maxCar}")
    private int maxCar;

    @Value("${app.sorting.enabled}")
    private boolean sortingEnabled;

    @Value("${app.sortableFields}")
    private String sortableFieldsString; // будем конвертировать в список

    public List<String> getSortableFields() {
        return Arrays.asList(sortableFieldsString.split(","));
    }

    public int getMaxCar() {
        return maxCar;
    }

    public boolean isSortingEnabled() {
        return sortingEnabled;
    }
}
