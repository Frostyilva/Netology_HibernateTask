package ru.netology.hibernatetask;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
public class PersonController {

    private final PersonRepository repository;

    public PersonController(PersonRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/persons")
    public List<Person> getAllPersons() {
        return repository.findAll();
    }

    @GetMapping("/persons/by-city")
    public List<Person> getPersonsByCity(@RequestParam("city") String city) {
        return repository.findByCityOfLiving(city);
    }

    @GetMapping("/persons/by-age")
    public List<Person> getPersonsYoungerThan(@RequestParam("age") int age) {
        return repository.findByKeyAgeLessThanOrderByKeyAgeAsc(age);
    }

    @GetMapping("/persons/by-name")
    public Optional<Person> getPersonByNameAndSurname(@RequestParam("name") String name,
                                                      @RequestParam("surname") String surname) {
        return repository.findByKeyNameAndKeySurname(name, surname);
    }

    @PostMapping("/persons")
    public Person addPerson(@RequestBody Person person) {
        return repository.save(person);
    }

    @DeleteMapping("/persons")
    public String deletePerson(@RequestParam("name") String name,
                               @RequestParam("surname") String surname,
                               @RequestParam("age") int age) {
        PersonKey key = new PersonKey();
        key.setName(name);
        key.setSurname(surname);
        key.setAge(age);
        repository.deleteById(key);
        return "Deleted";
    }
}
