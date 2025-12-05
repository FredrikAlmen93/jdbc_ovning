package se.iths.fredrik.jdbcOvningar.DAO;

import se.iths.fredrik.jdbcOvningar.Model.Person;

import java.util.List;

public interface PersonDAO {
    List<Person> findAll();

    Person findById(Integer id);

    void insert(Person person);

    void update(Person person);

    void delete(Integer id);
}
