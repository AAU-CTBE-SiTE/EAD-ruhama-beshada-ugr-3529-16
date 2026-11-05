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
        return new Student(101, "John Doe", 20, address());
    }

}