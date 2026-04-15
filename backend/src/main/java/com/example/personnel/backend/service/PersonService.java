package com.example.personnel.backend.service;

import com.example.personnel.backend.entity.Person;
import com.example.personnel.backend.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService {

    @Autowired
    private PersonRepository personRepository;

    public List<Person> findAll() {
        return personRepository.findAll();
    }

    public Page<Person> findAll(Pageable pageable) {
        return personRepository.findAll(pageable);
    }

    public Optional<Person> findById(Long id) {
        return personRepository.findById(id);
    }

    @Transactional
    public Person save(Person person) {
        return personRepository.save(person);
    }

    @Transactional
    public Person update(Long id, Person person) {
        Optional<Person> existing = personRepository.findById(id);
        if (existing.isPresent()) {
            Person updated = existing.get();
            updated.setName(person.getName());
            updated.setGender(person.getGender());
            updated.setEmail(person.getEmail());
            updated.setPhone(person.getPhone());
            updated.setDepartment(person.getDepartment());
            updated.setPosition(person.getPosition());
            updated.setAddress(person.getAddress());
            return personRepository.save(updated);
        }
        return null;
    }

    @Transactional
    public void deleteById(Long id) {
        personRepository.deleteById(id);
    }

    public List<Person> search(String keyword) {
        return personRepository.findAll();
    }
}
