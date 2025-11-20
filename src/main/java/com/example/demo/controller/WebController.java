package com.example.demo.controller;

import com.example.demo.model.Person;
import com.example.demo.service.PersonService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {

    private final PersonService service;

    public WebController(PersonService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String people(Model model) {
        model.addAttribute("people", service.getPeople());
        return "people";
    }

    @GetMapping("/person/{id}")
    public String person(@PathVariable int id, Model model) {
        model.addAttribute("person", service.getPerson(id));
        model.addAttribute("id", id);
        return "person";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("person", new Person());
        return "addPerson";
    }

    @PostMapping("/add")
    public String save(@ModelAttribute Person person) {
        service.addPerson(person);
        return "redirect:/";
    }
}
