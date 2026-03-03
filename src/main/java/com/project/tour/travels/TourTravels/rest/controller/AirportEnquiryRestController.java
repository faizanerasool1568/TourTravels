package com.project.tour.travels.TourTravels.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tour.travels.TourTravels.dto.AirportEnquiryVo;
import com.project.tour.travels.TourTravels.service.ICrudService;

@RestController
@RequestMapping(value = "/airportEnquiryRest")
public class AirportEnquiryRestController extends AbstractCrudRestController<AirportEnquiryVo> {

	@Autowired
	public AirportEnquiryRestController(ICrudService<AirportEnquiryVo> crudService) {
		super(crudService, "airportEnquiryService");
	}

}
