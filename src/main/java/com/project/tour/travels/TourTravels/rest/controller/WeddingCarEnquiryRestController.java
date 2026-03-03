package com.project.tour.travels.TourTravels.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tour.travels.TourTravels.dto.WeddingCarEnquiryVo;
import com.project.tour.travels.TourTravels.service.ICrudService;

@RestController
@RequestMapping(value = "/weddingCarEnquiryRest")
public class WeddingCarEnquiryRestController extends AbstractCrudRestController<WeddingCarEnquiryVo> {

	@Autowired
	public WeddingCarEnquiryRestController(ICrudService<WeddingCarEnquiryVo> crudService) {
		super(crudService, "weddingCarEnquiryService");
	}

}
