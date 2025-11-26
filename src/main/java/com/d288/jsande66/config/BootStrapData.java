package com.d288.jsande66.config;

import com.d288.jsande66.dao.CustomerRepository;
import com.d288.jsande66.dao.DivisionRepository;
import com.d288.jsande66.entities.Customer;
import com.d288.jsande66.entities.Division;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class BootStrapData implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final DivisionRepository divisionRepository;

    public BootStrapData(CustomerRepository customerRepository, DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;


    }

    @Override
    public void run(String... args) throws Exception {

        if(customerRepository.count() <= 1) {

            Optional<Division> divisionOptional = divisionRepository.findById(103L);
            Division custDivision = divisionOptional.get();

            Customer freddy = new Customer("Freddy", "Kreuger", "666 Elm St", "66666", "(666)846-5836");
            freddy.setDivision(custDivision);

            Customer jason = new Customer("Jason", "Vorhees", "186 State Route 94", "66666", "(666)639-4638");
            jason.setDivision(custDivision);

            Customer michael = new Customer("Michael", "Myers", "45 Lampkin Lane", "66666", "(666)663-6994");
            michael.setDivision(custDivision);

            Customer orlok = new Customer("Count", "Orlok", "217 Essex St", "66666", "(666)338-4478");
            orlok.setDivision(custDivision);

            Customer victor = new Customer("Victor", "Frankenstein", "1818 Belrive St", "66666", "(666)294-9975");
            victor.setDivision(custDivision);

            customerRepository.save(freddy);
            customerRepository.save(jason);
            customerRepository.save(michael);
            customerRepository.save(orlok);
            customerRepository.save(victor);


        }
        System.out.println("Number of customers: " + customerRepository.count());

    }
}
