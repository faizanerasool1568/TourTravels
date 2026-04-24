package com.project.tour.travels.TourTravels.controller;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.project.tour.travels.TourTravels.dto.LoginRequestDto;
import com.project.tour.travels.TourTravels.dto.MailDTO;
import com.project.tour.travels.TourTravels.dto.PasswordForm;
import com.project.tour.travels.TourTravels.rest.controller.AdminLoginRestController;

@Controller
//@RequestMapping("/prelogin")
public class AdminLoginController {

	@Autowired
	private AdminLoginRestController loginRestController;

	@GetMapping("/prelogin/home")
	public String preLogin(Model model) {
		model.addAttribute("logout", false);
		LoginRequestDto loginRequestDto = new LoginRequestDto();
		model.addAttribute("preLogin", loginRequestDto);
		// String res = loginRestController.login(loginRequestDto);
		return "login/loginform";
	}

	@GetMapping("/prelogin/validateLogin")
	public String validate(Model model) {
		LoginRequestDto loginRequestDto = new LoginRequestDto();
		model.addAttribute("preLogin", loginRequestDto);
		String res = loginRestController.login(loginRequestDto);
		return "login/loginform";
	}

	@GetMapping("/login/home")
	public String login(Model model) {
		LoginRequestDto loginRequestDto = new LoginRequestDto();
		model.addAttribute("preLogin", loginRequestDto);
		// String res = loginRestController.login(loginRequestDto);
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth == null) {
			System.out.println("Authentication is null!");
		} else {
			System.out.println("Authentication: {}" + auth.getClass().getName());
		}
		return "login/home";
	}

	@GetMapping("/prelogin/changePassword")
	public String showForgotPassword(Model model) {
		model.addAttribute("passwordForm", new PasswordForm());
		return "login/fragments/resetPasswordForm";
	}

	@RequestMapping(value = "/prelogin/generateEmail", method = { RequestMethod.GET, RequestMethod.POST })
	public String generateEmail(Model model) {
		model.addAttribute("passwordForm", new PasswordForm());
		Map model1 = new HashMap();
		model1.put("emailMsgEn", "Test");
		MailDTO dto = new MailDTO("faizanerasool556@gamil.com", "Subject", model1, "");
		String res = loginRestController.sendEmail(dto);
		return "login/fragments/resetPasswordForm";
	}

	@GetMapping("/login/login")
	public String customerHome(Model model) {
		model.addAttribute("logout", true);
		return "login/login";
	}

}
