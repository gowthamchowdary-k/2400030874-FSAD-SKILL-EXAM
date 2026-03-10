package com.klef.fsad.exam;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

import com.klef.fsad.exam.model.Restaurant;
import com.klef.fsad.exam.repository.RestaurantRepository;

@SpringBootApplication
public class ExamApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExamApplication.class, args);
    }

    @Bean
    public org.springframework.boot.CommandLineRunner loadData(RestaurantRepository repo) {
        return args -> {

            Restaurant r1 = new Restaurant();
            r1.setRestaurantId(1);
            r1.setName("Paradise");
            r1.setDate(new Date());
            r1.setStatus("Open");

            Restaurant r2 = new Restaurant();
            r2.setRestaurantId(2);
            r2.setName("KFC");
            r2.setDate(new Date());
            r2.setStatus("Open");

            Restaurant r3 = new Restaurant();
            r3.setRestaurantId(3);
            r3.setName("Dominos");
            r3.setDate(new Date());
            r3.setStatus("Closed");

            repo.save(r1);
            repo.save(r2);
            repo.save(r3);

        };
    }

}