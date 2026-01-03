package com.project.tour.travels.TourTravels.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tour.travels.TourTravels.dto.CustomerProfileVo;
import com.project.tour.travels.TourTravels.service.ICrudService;

@RestController
@RequestMapping(value = "/customerProfile")
public class CustomerProfileRestController extends AbstractCrudRestController<CustomerProfileVo> {

	@Autowired
	public CustomerProfileRestController(ICrudService<CustomerProfileVo> crudService) {
		super(crudService, "customerProfile");
	}

}
