package ru.netology.hibernatetask;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, PersonKey> {

    List<Person> findByCityOfLiving(String city);

    List<Person> findByKeyAgeLessThanOrderByKeyAgeAsc(int age);

    Optional<Person> findByKeyNameAndKeySurname(String name, String surname);
}
