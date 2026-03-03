package com.project.tour.travels.TourTravels.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tour.travels.TourTravels.dto.SellCarVo;
import com.project.tour.travels.TourTravels.service.ICrudService;

@RestController
@RequestMapping(value = "/sellCarRegister")
public class SellCarRestController extends AbstractCrudRestController<SellCarVo> {

	@Autowired
	public SellCarRestController(ICrudService<SellCarVo> crudService) {
		super(crudService, "sellCarReg");
	}

}
