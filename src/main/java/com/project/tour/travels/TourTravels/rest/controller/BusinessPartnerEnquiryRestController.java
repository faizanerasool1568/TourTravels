package com.project.tour.travels.TourTravels.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tour.travels.TourTravels.dto.BusinessPartnerEnquiryVo;
import com.project.tour.travels.TourTravels.service.ICrudService;

@RestController
@RequestMapping(value = "/businessPartnerEnquiryRest")
public class BusinessPartnerEnquiryRestController extends AbstractCrudRestController<BusinessPartnerEnquiryVo> {

	@Autowired
	public BusinessPartnerEnquiryRestController(ICrudService<BusinessPartnerEnquiryVo> crudService) {
		super(crudService, "businessPartnerEnquiryService");
	}

}
