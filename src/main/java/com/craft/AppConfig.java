package com.craft;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Address address() {
        Address address = new Address();
        address.setCity("Addis");
        address.setCountry("Ethiopia");
        return address;
    }

    @Bean
    public Student student() {
        Student student = new Student();
        student.setId(101);
        student.setName("John Doe");
        student.setAge(20);
        student.setAddress(address());
        return student;
    }

}