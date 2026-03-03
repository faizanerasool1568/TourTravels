package com.project.tour.travels.TourTravels.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tour.travels.TourTravels.dto.OutstationVo;
import com.project.tour.travels.TourTravels.service.ICrudService;

@RestController
@RequestMapping(value = "/outstationTrip")
public class OutstationRestController extends AbstractCrudRestController<OutstationVo> {

	@Autowired
	public OutstationRestController(ICrudService<OutstationVo> crudService) {
		super(crudService, "outstation");
	}

}
