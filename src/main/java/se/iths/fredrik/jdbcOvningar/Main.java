package se.iths.fredrik.jdbcOvningar;

import se.iths.fredrik.jdbcOvningar.DAO.PersonDAO;
import se.iths.fredrik.jdbcOvningar.DAO.PersonDAOImpl;
import se.iths.fredrik.jdbcOvningar.Model.Person;

import java.sql.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        PersonDAO dao = new PersonDAOImpl();

        //Lägg till en person
        Person insertPerson = new Person("Bengan", "Karlsson", Date.valueOf("1960-01-3"), 55000);
        dao.insert(insertPerson);

        System.out.println("-----------------------------------");

        //Lista alla personer
        List<Person> ppl = dao.findAll();
        for (Person p : ppl) {
            System.out.println(p);
        }

        System.out.println("-----------------------------------");

        //Lista en person med hjälp av personId
        int tempId = 1;
        Person person = dao.findById(tempId);
        if (person != null) {
            System.out.println(person);
        } else {
            System.out.println("No person with that ID found with ID: " + tempId);
        }
    }
}
