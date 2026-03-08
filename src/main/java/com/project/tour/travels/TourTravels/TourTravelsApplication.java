package com.project.tour.travels.TourTravels;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.project.tour.travels.TourTravels.mapper")
public class TourTravelsApplication {

	public static void main(String[] args) {
		SpringApplication.run(TourTravelsApplication.class, args);
	}

}
