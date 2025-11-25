package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
@RequestMapping("/people")
public class PersonController {

    private final PersonService personService;

    // Wstrzyknięcie serwisu przez konstruktor
    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    // GET /people - lista wszystkich osób
    @GetMapping
    public String listPeople(Model model) {
        model.addAttribute("people", personService.getPeople());
        return "people";
    }

    // GET /people/{index} - pojedyncza osoba
    @GetMapping("/{index}")
    public String showPerson(@PathVariable int index, Model model) {
        Person person = personService.getPerson(index);
        if (person == null) {
            return "person-not-found";
        }
        model.addAttribute("person", person);
        model.addAttribute("index", index);
        return "person";
    }

    // GET /people/new - formularz dodawania nowej osoby
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("person", new Person());
        return "person-form";
    }

    // POST /people - obsługa wysłanego formularza
    @PostMapping
    public String addPerson(@ModelAttribute Person person) {
        personService.addPerson(person);
        return "redirect:/people";
    }

}
