package com.project.tour.travels.TourTravels.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/dashboard")
public class DashboardController {

	@PostMapping("/home")
	public String home(Model model) {
		
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth == null) {
			System.out.println("Authentication is null!");
		} else {
			System.out.println("Authentication: {}"+ auth.getClass().getName());
		}

		return "module/dashboard/dashboard";
	}

}
