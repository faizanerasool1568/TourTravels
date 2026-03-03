package com.project.tour.travels.TourTravels.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tour.travels.TourTravels.dto.BookAppointmentVo;
import com.project.tour.travels.TourTravels.service.ICrudService;

@RestController
@RequestMapping(value = "/bookAppointmentRegister")
public class BookAppointmentRestController extends AbstractCrudRestController<BookAppointmentVo> {

	@Autowired
	public BookAppointmentRestController(ICrudService<BookAppointmentVo> crudService) {
		super(crudService, "bookAppointmentReg");
	}

}
