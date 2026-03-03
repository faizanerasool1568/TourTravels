package com.project.tour.travels.TourTravels.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tour.travels.TourTravels.dto.VehicleVo;
import com.project.tour.travels.TourTravels.service.ICrudService;

@RestController
@RequestMapping(value = "/vehicleRegister")
public class VehicleRestController extends AbstractCrudRestController<VehicleVo> {

	@Autowired
	public VehicleRestController(ICrudService<VehicleVo> crudService) {
		super(crudService, "vehicleRegister");
	}

}
