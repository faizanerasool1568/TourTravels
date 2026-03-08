package com.project.tour.travels.TourTravels.controller;

import java.io.IOException;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.project.tour.travels.TourTravels.common.WebUtils;
import com.project.tour.travels.TourTravels.config.ValidationUtils;
import com.project.tour.travels.TourTravels.dto.AirportRegisterVo;
import com.project.tour.travels.TourTravels.dto.BookAppointmentVo;
import com.project.tour.travels.TourTravels.dto.BusinessException;
import com.project.tour.travels.TourTravels.dto.CommonDTO;
import com.project.tour.travels.TourTravels.dto.FieldErrorVM;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
import com.project.tour.travels.TourTravels.dto.MasterDetailVo;
import com.project.tour.travels.TourTravels.dto.PageWrapperDTO;
import com.project.tour.travels.TourTravels.dto.SearchCriteria;
import com.project.tour.travels.TourTravels.dto.UsedCarVo;
import com.project.tour.travels.TourTravels.rest.controller.BookAppointmentRestController;
import com.project.tour.travels.TourTravels.rest.controller.MasterRestController;
import com.project.tour.travels.TourTravels.validator.BookAppointmentValidator;

@Controller
@RequestMapping("/bookAppointment")
public class BookAppointmentController {

	private static final String BASE_PAGE_URL = "module/bookAppointment";
	@Autowired
	private MasterRestController masterRestController;
	@Autowired
	BookAppointmentValidator validator;
	@Autowired
	private BookAppointmentRestController profileRestController;
	private @Autowired ValidationUtils validationUtils;

	@RequestMapping(value = "/start", method = { RequestMethod.GET, RequestMethod.POST })
	public String startPage(ModelMap model, @PageableDefault(size = 5) Pageable pageRequest,
			HttpServletRequest request) {
		SearchCriteria dto = new SearchCriteria();
		PageWrapperDTO searchResultPage = (PageWrapperDTO) profileRestController.findBySearchTerm(dto, pageRequest,
				request);
		WebUtils.setPageAndLinks(searchResultPage, model);
		model.addAttribute("dto", dto);
		MasterDetailVo detailVo = new MasterDetailVo("COMMON_STATUS");
		model.addAttribute("USER_STATUS", masterRestController.getDetails(detailVo).getDetails());
		if (searchResultPage.getPage() == null)
			model.addAttribute("page", null);
		return BASE_PAGE_URL + "/bookAppointment-start";
	}

	@RequestMapping(value = "/new", method = { RequestMethod.POST, RequestMethod.GET })
	public String newPage(Model model, HttpSession session) {
		model.addAttribute("dto", new BookAppointmentVo());
		model.addAttribute("isEdit", false);
		model.addAttribute("pageTitle", "Book Appointment");
		model.addAttribute("APPOINTMENT_MODE_VALUES",
				masterRestController.getDetails(new MasterDetailVo("APPOINTMENT_MODE_VALUES")).getDetails());
		model.addAttribute("VEHICLE_TYPE",
				masterRestController.getDetails(new MasterDetailVo("VEHICLE_TYPE")).getDetails());
		model.addAttribute("PRIORITY_LEVEL_VALUES",
				masterRestController.getDetails(new MasterDetailVo("PRIORITY_LEVEL_VALUES")).getDetails());
		model.addAttribute("VEHICLE_BRAND",
				masterRestController.getDetails(new MasterDetailVo("VEHICLE_BRAND")).getDetails());
		model.addAttribute("VEHICLE_REGISTRATION_TYPE",
				masterRestController.getDetails(new MasterDetailVo("VEHICLE_REGISTRATION_TYPE")).getDetails());
		model.addAttribute("APPOINTMENT_TYPE_VALUES",
				masterRestController.getDetails(new MasterDetailVo("APPOINTMENT_TYPE_VALUES")).getDetails());
		model.addAttribute("REMINDER_VALUES",
				masterRestController.getDetails(new MasterDetailVo("REMINDER_VALUES")).getDetails());
		return BASE_PAGE_URL + "/createBookAppointment";
	}

	@RequestMapping(value = "/create", method = { RequestMethod.POST, RequestMethod.GET })
	@ResponseBody
	public Map<String, Object> createUser(BookAppointmentVo vo, Model model, HttpSession session,
			BindingResult bindingResult) {
		Map<String, Object> result = new HashMap<>();
		if (null != validator) {
			validator.validate(vo, bindingResult, true);
			if (bindingResult.hasErrors()) {
				List<FieldErrorVM> errors = validationUtils.processFieldErrors(bindingResult.getFieldErrors());
				throw new BusinessException(errors);
			}
		}
		BookAppointmentVo created = profileRestController.create(vo);
		result.put("result", "CREATED");
		return result;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/filter", method = { RequestMethod.POST, RequestMethod.GET })
	public String summary(@ModelAttribute SearchCriteria dto, @PageableDefault(size = 5) Pageable pageRequest,
			BindingResult result, ModelMap model, HttpServletRequest request) {
		String returnPage = BASE_PAGE_URL + "/bookAppointment-start";
		validate(dto, result);
		if (result.hasErrors()) {
			List<FieldErrorVM> errors = validationUtils.processFieldErrors(result.getFieldErrors());
			throw new BusinessException(errors);
		}
		PageWrapperDTO searchResultPage = (PageWrapperDTO) profileRestController.findBySearchTerm(dto, pageRequest,
				request);
		WebUtils.setPageAndLinks(searchResultPage, model);
		model.addAttribute("USER_STATUS",
				masterRestController.getDetails(new MasterDetailVo("COMMON_STATUS")).getDetails());
		model.addAttribute("dto", dto);
		return returnPage;
	}

	public void validate(SearchCriteria obj, Errors errors) {
		if (obj.getFromDate() != null && obj.getToDate() != null) {
			if (obj.getFromDate().isAfter(obj.getToDate())) {
				errors.rejectValue("fromDate", "from Date should be before To Date.");
			}
			Long monthsBetween = ChronoUnit.MONTHS.between(YearMonth.from(obj.getFromDate()),
					YearMonth.from(obj.getToDate()));
			if (monthsBetween > 3) {
				errors.rejectValue("fromDate", "from and to date should be between 3 months");
			}
		}
	}

	@RequestMapping(value = "/get", method = { RequestMethod.POST, RequestMethod.GET })
	public String get(IdentityDTO dto, Model model, Pageable pageRequest, HttpServletRequest request,
			HttpSession session) {
		BookAppointmentVo vo = profileRestController.findById(dto);
		model.addAttribute("dto", vo);
		model.addAttribute("isEdit", true);
		model.addAttribute("pageTitle", "Edit Book Appointment");
		model.addAttribute("APPOINTMENT_MODE_VALUES",
				masterRestController.getDetails(new MasterDetailVo("APPOINTMENT_MODE_VALUES")).getDetails());
		model.addAttribute("VEHICLE_TYPE",
				masterRestController.getDetails(new MasterDetailVo("VEHICLE_TYPE")).getDetails());
		model.addAttribute("PRIORITY_LEVEL_VALUES",
				masterRestController.getDetails(new MasterDetailVo("PRIORITY_LEVEL_VALUES")).getDetails());
		model.addAttribute("VEHICLE_BRAND",
				masterRestController.getDetails(new MasterDetailVo("VEHICLE_BRAND")).getDetails());
		model.addAttribute("VEHICLE_REGISTRATION_TYPE",
				masterRestController.getDetails(new MasterDetailVo("VEHICLE_REGISTRATION_TYPE")).getDetails());
		model.addAttribute("APPOINTMENT_TYPE_VALUES",
				masterRestController.getDetails(new MasterDetailVo("APPOINTMENT_TYPE_VALUES")).getDetails());
		model.addAttribute("REMINDER_VALUES",
				masterRestController.getDetails(new MasterDetailVo("REMINDER_VALUES")).getDetails());
		return BASE_PAGE_URL + "/editBookAppointment";
	}

	@RequestMapping(value = "/update", method = { RequestMethod.POST, RequestMethod.GET })
	@ResponseBody
	public Map<String, Object> update(BookAppointmentVo vo, Model model, HttpSession session,
			BindingResult bindingResult) {
		Map<String, Object> result = new HashMap<>();
		if (null != validator) {
			validator.validate(vo, bindingResult, false);
			if (bindingResult.hasErrors()) {
				List<FieldErrorVM> errors = validationUtils.processFieldErrors(bindingResult.getFieldErrors());
				throw new BusinessException(errors);
			}
		}
		BookAppointmentVo updated = profileRestController.update(vo);
		result.put("result", "UPDATED");
		return result;
	}

	@PostMapping(value = "/delete")
	public @ResponseBody Map<String, Object> delete(@Valid IdentityDTO identityDTO, BindingResult result) {
		Map<String, Object> result1 = new HashMap<>();
		profileRestController.delete(identityDTO);
		result1.put("result", "DELETED");
		return result1;
	}

	@RequestMapping(value = "/download", method = { RequestMethod.POST, RequestMethod.GET })
	@ResponseBody
	public String downloadStatement(SearchCriteria dto, Model model, HttpServletRequest request) throws IOException {
		String fileName = profileRestController.download(dto);
		if (fileName != null) {
			HttpSession session = request.getSession();
			session.setAttribute("fileName", fileName);
		}
		return fileName;
	}

	@PostMapping(value = "/getFragmentByReminderType")
	public String getFragmentByReminderType(@Valid String code, ModelMap model) {
		BookAppointmentVo outstationVo = new BookAppointmentVo();
		outstationVo.setReminder(code);
		model.addAttribute("dto", outstationVo);
		return "module/common/comments_date";
	}
}
