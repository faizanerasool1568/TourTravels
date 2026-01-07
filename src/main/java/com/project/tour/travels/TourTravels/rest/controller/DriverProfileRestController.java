package com.project.tour.travels.TourTravels.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tour.travels.TourTravels.dto.DriverProfileVo;
import com.project.tour.travels.TourTravels.service.ICrudService;

@RestController
@RequestMapping(value = "/driverProfile")
public class DriverProfileRestController extends AbstractCrudRestController<DriverProfileVo> {

	@Autowired
	public DriverProfileRestController(ICrudService<DriverProfileVo> crudService) {
		super(crudService, "driverProfile");
	}

}
