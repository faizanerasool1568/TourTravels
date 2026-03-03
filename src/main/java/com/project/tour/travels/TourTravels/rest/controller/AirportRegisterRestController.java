package com.project.tour.travels.TourTravels.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tour.travels.TourTravels.dto.AirportRegisterVo;
import com.project.tour.travels.TourTravels.service.ICrudService;

@RestController
@RequestMapping(value = "/airportRegister")
public class AirportRegisterRestController extends AbstractCrudRestController<AirportRegisterVo> {

	@Autowired
	public AirportRegisterRestController(ICrudService<AirportRegisterVo> crudService) {
		super(crudService, "airportRegisterService");
	}

}
