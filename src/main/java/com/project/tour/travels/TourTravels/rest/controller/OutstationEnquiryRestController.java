package com.project.tour.travels.TourTravels.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tour.travels.TourTravels.dto.OutstationEnquiryVo;
import com.project.tour.travels.TourTravels.service.ICrudService;

@RestController
@RequestMapping(value = "/outstationEnquiryRest")
public class OutstationEnquiryRestController extends AbstractCrudRestController<OutstationEnquiryVo> {

	@Autowired
	public OutstationEnquiryRestController(ICrudService<OutstationEnquiryVo> crudService) {
		super(crudService, "outstationEnquiryService");
	}

}
