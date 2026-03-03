package com.project.tour.travels.TourTravels.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tour.travels.TourTravels.dto.UsedCarVo;
import com.project.tour.travels.TourTravels.service.ICrudService;

@RestController
@RequestMapping(value = "/buyCarRegister")
public class BuyCarRestController extends AbstractCrudRestController<UsedCarVo> {

	@Autowired
	public BuyCarRestController(ICrudService<UsedCarVo> crudService) {
		super(crudService, "buyCarReg");
	}

}
