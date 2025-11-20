package com.example.demo.controller;

import com.example.demo.model.Person;
import com.example.demo.service.PersonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/people")
public class PersonRestController {

    private final PersonService service;

    public PersonRestController(PersonService service) {
        this.service = service;
    }

    @GetMapping
    public List<Person> getPeople() {
        return service.getPeople();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Person> getPerson(@PathVariable int id) {
        Person p = service.getPerson(id);
        return p == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(p);
    }

    @PostMapping
    public ResponseEntity<Person> add(@RequestBody Person p) {
        service.addPerson(p);
        return ResponseEntity.ok(p);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Person> update(@PathVariable int id, @RequestBody Person p) {
        boolean ok = service.setPerson(id, p);
        return ok ? ResponseEntity.ok(p) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        boolean ok = service.removePerson(id);
        return ok ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }
}
