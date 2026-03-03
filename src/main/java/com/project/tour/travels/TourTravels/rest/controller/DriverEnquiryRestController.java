package com.project.tour.travels.TourTravels.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tour.travels.TourTravels.dto.DriverEnquiryVo;
import com.project.tour.travels.TourTravels.service.ICrudService;

@RestController
@RequestMapping(value = "/driverEnquiryRest")
public class DriverEnquiryRestController extends AbstractCrudRestController<DriverEnquiryVo> {

	@Autowired
	public DriverEnquiryRestController(ICrudService<DriverEnquiryVo> crudService) {
		super(crudService, "driverEnquiryService");
	}

}
