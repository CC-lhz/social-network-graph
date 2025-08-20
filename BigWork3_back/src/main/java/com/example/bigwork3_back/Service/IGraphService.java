package com.example.bigwork3_back.Service;

import com.example.bigwork3_back.entity.Person;

import java.util.List;

public interface IGraphService {
    public void addPerson(Person person);

    public void addConnection(Person person1, Person person2, double intimacy);

    public List<Person> getFriends(Person person);

    public int getNodeDegree(Person person);

    public int getNodeDegree(String name);

    public List<Person> getPeopleNearby(Person targetPerson, Double radius);

    public List<Person> getPeopleNearby(String name, Double radius);

    public Person findPersonByName(String name);

    public List<Person> getShortestPathByNumber(Person start, Person end);

    public List<Person> getIntimacyByNames(String name1, String name2);

    public List<Person> getShortestPathByNames(String name1, String name2);

    public void getPopularByDegree(String name);

    public void printIntimacyMatrix();

    public List<Person> initializeSocialNetwork();

    public List<Person> getSocialCircle(String name);
}
