package com.booking.hotel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@org.springframework.boot.persistence.autoconfigure.EntityScan(basePackages = {"com.hotel.entity", "com.food.entity"})  // scan all entities
@EnableJpaRepositories(basePackages = {"com.hotel.repository", "com.room.repository", "com.food.repository"}) // scan all repositories
public class HotelManagement1Application {

    public static void main(String[] args) {
        SpringApplication.run(HotelManagement1Application.class, args);
    }
}
