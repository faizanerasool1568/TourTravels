package com.project.tour.travels.TourTravels.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tour.travels.TourTravels.dto.TourTravelPartnerProfileVo;
import com.project.tour.travels.TourTravels.service.ICrudService;

@RestController
@RequestMapping(value = "/tourTravelPartner")
public class TourTravelPartnerRestController extends AbstractCrudRestController<TourTravelPartnerProfileVo> {

	@Autowired
	public TourTravelPartnerRestController(ICrudService<TourTravelPartnerProfileVo> crudService) {
		super(crudService, "tourTravelPartner");
	}

}
