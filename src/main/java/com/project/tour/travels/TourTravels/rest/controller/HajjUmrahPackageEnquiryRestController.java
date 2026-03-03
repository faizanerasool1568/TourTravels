package com.project.tour.travels.TourTravels.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tour.travels.TourTravels.dto.HajjUmrahPackageEnquiryVo;
import com.project.tour.travels.TourTravels.service.ICrudService;

@RestController
@RequestMapping(value = "/hajjUmrahPackageEnquiryRest")
public class HajjUmrahPackageEnquiryRestController extends AbstractCrudRestController<HajjUmrahPackageEnquiryVo> {

	@Autowired
	public HajjUmrahPackageEnquiryRestController(ICrudService<HajjUmrahPackageEnquiryVo> crudService) {
		super(crudService, "hajjUmrahPackageEnquiryService");
	}

}
