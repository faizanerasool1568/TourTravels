package com.project.tour.travels.TourTravels;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@MapperScan("com.project.tour.travels.TourTravels.mapper")
@EntityScan(basePackages = "com.project.tour.travels.TourTravels.domain")
@EnableJpaRepositories(basePackages = "com.project.tour.travels.TourTravels.repository")
public class TourTravelsApplication {

	public static void main(String[] args) {
		SpringApplication.run(TourTravelsApplication.class, args);
	}

}
