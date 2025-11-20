package com.example.demo.service;

import com.example.demo.model.Person;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonService {

    private List<Person> people;

    @PostConstruct
    public void init() {
        people = new ArrayList<>();
        people.add(new Person("Jan", "Kowalski"));
        people.add(new Person("Anna", "Nowak"));
    }

    public List<Person> getPeople() {
        return people;
    }

    public Person getPerson(int id) {
        if (id < 0 || id >= people.size()) return null;
        return people.get(id);
    }

    public void addPerson(Person p) {
        people.add(p);
    }

    public boolean setPerson(int id, Person p) {
        if (id < 0 || id >= people.size()) return false;
        people.set(id, p);
        return true;
    }

    public boolean removePerson(int id) {
        if (id < 0 || id >= people.size()) return false;
        people.remove(id);
        return true;
    }
}
