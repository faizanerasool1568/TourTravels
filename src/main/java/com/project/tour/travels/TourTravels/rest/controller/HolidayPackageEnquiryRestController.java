package com.project.tour.travels.TourTravels.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tour.travels.TourTravels.dto.HolidayPackageEnquiryVo;
import com.project.tour.travels.TourTravels.service.ICrudService;

@RestController
@RequestMapping(value = "/holidayPackageEnquiryRest")
public class HolidayPackageEnquiryRestController extends AbstractCrudRestController<HolidayPackageEnquiryVo> {

	@Autowired
	public HolidayPackageEnquiryRestController(ICrudService<HolidayPackageEnquiryVo> crudService) {
		super(crudService, "holidayPackageEnquiryService");
	}

}
