package com.example.listycity;

/**
 * this class defines a city
 */
public class City implements Comparable<City> {

    /**
     * city name
     */
    private String city;

    /**
     * province name
     */
    private String province;

    /**
     * makes a city
     * @param city city name
     * @param province province name
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * gets the city name
     * @return city name
     */
    String getCityName() {
        return this.city;
    }

    /**
     * gets the province name
     * @return province name
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * compares city names
     * @param o other city
     * @return compare result
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    /**
     * checks if two cities are the same
     * @param obj other object
     * @return true if same city and province
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        City other = (City) obj;
        return city.equals(other.city) && province.equals(other.province);
    }

    /**
     * hash for the city
     * @return hash value
     */
    @Override
    public int hashCode() {
        return 31 * city.hashCode() + province.hashCode();
    }
}
