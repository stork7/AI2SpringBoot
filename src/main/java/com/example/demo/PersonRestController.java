package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/people")
public class PersonRestController {

    private final PersonService personService;

    public PersonRestController(PersonService personService) {
        this.personService = personService;
    }

    // GET /api/people - wszystkie osoby
    @GetMapping
    public List<Person> getPeople() {
        return personService.getPeople();
    }

    // GET /api/people/{index} - pojedyncza osoba
    @GetMapping("/{index}")
    public Person getPerson(@PathVariable int index) {
        Person person = personService.getPerson(index);
        if (person == null) {
            throw new PersonNotFoundException(index);
        }
        return person;
    }

    // POST /api/people - dodanie nowej osoby
    @PostMapping
    public ResponseEntity<Person> addPerson(@RequestBody Person person) {
        personService.addPerson(person);
        int newIndex = personService.getPeople().size() - 1;

        return ResponseEntity
                .created(URI.create("/api/people/" + newIndex))
                .body(person);
    }

    // PUT /api/people/{index} - aktualizacja istniejącej osoby
    @PutMapping("/{index}")
    public ResponseEntity<Person> updatePerson(@PathVariable int index,
                                               @RequestBody Person person) {
        if (personService.getPerson(index) == null) {
            throw new PersonNotFoundException(index);
        }

        personService.setPerson(index, person);
        return ResponseEntity.ok(person);
    }

    // DELETE /api/people/{index} - usunięcie osoby
    @DeleteMapping("/{index}")
    public ResponseEntity<Void> removePerson(@PathVariable int index) {
        if (personService.getPerson(index) == null) {
            throw new PersonNotFoundException(index);
        }

        personService.removePerson(index);
        return ResponseEntity.noContent().build();
    }

    // Obsługa wyjątku -> HTTP 404 Not Found
    @ExceptionHandler(PersonNotFoundException.class)
    public ResponseEntity<Void> handleNotFound(PersonNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
