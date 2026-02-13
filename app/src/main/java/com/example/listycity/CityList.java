package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * this class keeps a list of cities
 */
public class CityList {

    /**
     * list of cities
     */
    private List<City> cities = new ArrayList<>();

    /**
     * adds a city if it does not exist
     * @param city candidate city
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * returns a sorted list of cities
     * @return sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * checks if the list has this city
     * @param city city to check
     * @return true if it is in the list
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * removes a city if it exists
     * throws if it is not in the list
     * @param city city to delete
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.remove(city);
    }

    /**
     * counts how many cities are in the list
     * @return number of cities
     */
    public int countCities() {
        return cities.size();
    }
}
