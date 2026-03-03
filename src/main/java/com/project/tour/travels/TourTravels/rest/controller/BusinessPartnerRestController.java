package com.project.tour.travels.TourTravels.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tour.travels.TourTravels.dto.BusinessPartnerProfileVo;
import com.project.tour.travels.TourTravels.service.ICrudService;

@RestController
@RequestMapping(value = "/businessPartnerProfile")
public class BusinessPartnerRestController extends AbstractCrudRestController<BusinessPartnerProfileVo> {

	@Autowired
	public BusinessPartnerRestController(ICrudService<BusinessPartnerProfileVo> crudService) {
		super(crudService, "businessPartnerProfile");
	}

}
