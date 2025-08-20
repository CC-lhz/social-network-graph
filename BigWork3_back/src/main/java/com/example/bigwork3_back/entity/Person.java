package com.example.bigwork3_back.entity;

public class Person {
    public String name;
    public double longitude;
    public double latitude;

    public void setName(String name) {
        this.name = name;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public String getName(){
        return name;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public Person(String name){
        this.name=name;
    }

    public Person(double longitude,double latitude){
        this.longitude=longitude;
        this.latitude=latitude;
    }

    public Person(String name,double longitude,double latitude){
        this.name=name;
        this.longitude=longitude;
        this.latitude=latitude;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", longitude=" + longitude +
                ", latitude=" + latitude +
                '}';
    }
}

