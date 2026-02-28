package com.example.listycity;

import java.util.Objects;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable{
    /**
     * The name of the City.
     */
    private String city;
    /**
     * The province of the city
     */
    private String province;

    /**
     * This creates a City with the provided city and province.
     * @param city The name of the city.
     * @param province The name of the province.
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * This returns the name of the City
     * @return Return the City Name
     */
    String getCityName(){
        return this.city;
    }

    /**
     * This returns the province of the City
     * @return Return the City province.
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * This is needed for CityList to be sortable
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }

    /**
     * Indicates whether some other object is "equal to" this one (for testing purposes)
     * @param o The reference object with which to compare.
     * @return True if this object is the same as the obj argument; false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city1 = (City) o;
        return city.equals(city1.city) && province.equals(city1.province);
    }

    /**
     * Returns a hash code value for the object.
     * @return A hash code value for this object.
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }

}
