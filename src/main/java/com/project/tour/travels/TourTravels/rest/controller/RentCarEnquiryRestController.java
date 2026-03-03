package com.project.tour.travels.TourTravels.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tour.travels.TourTravels.dto.RentCarEnquiryVo;
import com.project.tour.travels.TourTravels.service.ICrudService;

@RestController
@RequestMapping(value = "/rentCarEnquiryRest")
public class RentCarEnquiryRestController extends AbstractCrudRestController<RentCarEnquiryVo> {

	@Autowired
	public RentCarEnquiryRestController(ICrudService<RentCarEnquiryVo> crudService) {
		super(crudService, "rentCarEnquiryService");
	}

}
