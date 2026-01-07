package com.project.tour.travels.TourTravels.rest.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tour.travels.TourTravels.dto.DocumentResponseDTO;
import com.project.tour.travels.TourTravels.dto.DropDownWrapper;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
import com.project.tour.travels.TourTravels.dto.MasterDetailVo;
import com.project.tour.travels.TourTravels.service.HelperService;
import com.project.tour.travels.TourTravels.service.MasterServiceImpl;

@RestController
@RequestMapping("/api/ajaxfile")
public class FileUploadRestController {

	@Autowired
	private MasterServiceImpl serviceImpl;

	@Autowired
	private HelperService helperService;

	@GetMapping("/upload")
	public DropDownWrapper getDetails(@RequestBody MasterDetailVo loginRequestDto) {
		return serviceImpl.getDetails(loginRequestDto);
	}

	@GetMapping("/download")
	public DocumentResponseDTO download(@RequestBody IdentityDTO vo) throws IOException {
		return helperService.downloadDeatilAttachment(vo);
	}

}
