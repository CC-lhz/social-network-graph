package com.example.bigwork3_back.Service.util;


import com.example.bigwork3_back.entity.Person;

import java.util.ArrayList;
import java.util.List;

public class PersonFunctions {

    public Person[] initPersonList(String[] names) {
        // 构造Person
        Person[] persons = new Person[names.length];
        for (int i = 0; i < names.length; i++) {
            persons[i] = new Person(names[i]);
        }
        return persons;
    }


}