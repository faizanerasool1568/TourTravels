package com.project.tour.travels.TourTravels.controller;

import java.io.IOException;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.project.tour.travels.TourTravels.common.WebUtils;
import com.project.tour.travels.TourTravels.config.ValidationUtils;
import com.project.tour.travels.TourTravels.dto.BusinessException;
import com.project.tour.travels.TourTravels.dto.CodeAndDescriptionDTO;
import com.project.tour.travels.TourTravels.dto.FieldErrorVM;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
import com.project.tour.travels.TourTravels.dto.MasterDetailVo;
import com.project.tour.travels.TourTravels.dto.OutstationEnquiryVo;
import com.project.tour.travels.TourTravels.dto.OutstationVo;
import com.project.tour.travels.TourTravels.dto.PageWrapperDTO;
import com.project.tour.travels.TourTravels.dto.SearchCriteria;
import com.project.tour.travels.TourTravels.rest.controller.MasterRestController;
import com.project.tour.travels.TourTravels.rest.controller.OutstationEnquiryRestController;
import com.project.tour.travels.TourTravels.validator.OutstationEnquiryValidator;

@Controller
@RequestMapping("/outstationEnquiry")
public class OutstationEnquiryController {

	private static final String BASE_PAGE_URL = "module/outstationEnquiry";
	private @Autowired MasterRestController masterRestController;
	private @Autowired OutstationEnquiryValidator validator;
	private @Autowired OutstationEnquiryRestController profileRestController;
	private @Autowired ValidationUtils validationUtils;

	@GetMapping("/map")
	public String showMapForm() {
		return "mapForm";
	}

	@PostMapping("/map")
	public String submitLocation(@RequestParam("latitude") String lat, @RequestParam("longitude") String lng,
			Model model) {
		model.addAttribute("latitude", lat);
		model.addAttribute("longitude", lng);
		return "mapForm";
	}

	@RequestMapping(value = "/start", method = { RequestMethod.GET, RequestMethod.POST })
	public String startPage(ModelMap model, @PageableDefault(size = 5) Pageable pageRequest,
			HttpServletRequest request) {
		SearchCriteria dto = new SearchCriteria();
		PageWrapperDTO searchResultPage = (PageWrapperDTO) profileRestController.findBySearchTerm(dto, pageRequest,
				request);
		WebUtils.setPageAndLinks(searchResultPage, model);
		model.addAttribute("dto", dto);
		MasterDetailVo detailVo = new MasterDetailVo("ENQUIRY_STATUS");
		model.addAttribute("USER_STATUS", masterRestController.getDetails(detailVo).getDetails());
		if (searchResultPage.getPage() == null)
			model.addAttribute("page", null);
		return BASE_PAGE_URL + "/outstationEnquiry-start";
		// return BASE_PAGE_URL +"/mapForm";
	}

	@RequestMapping(value = "/new", method = { RequestMethod.POST, RequestMethod.GET })
	public String newPage(Model model, HttpSession session) {
		model.addAttribute("dto", new OutstationEnquiryVo());
		model.addAttribute("pageTitle", "New Outstation Enquiry");
		model.addAttribute("isEdit", false);
		model.addAttribute("TOUR_TYPES",
				masterRestController.getDetails(new MasterDetailVo("TOUR_TYPES")).getDetails());
		return BASE_PAGE_URL + "/createOutstationEnquiry";
	}

	@RequestMapping(value = "/create", method = { RequestMethod.POST, RequestMethod.GET })
	@ResponseBody
	public Map<String, Object> createUser(OutstationEnquiryVo vo, Model model, HttpSession session,
			BindingResult bindingResult) {
		Map<String, Object> result = new HashMap<>();
		if (null != validator) {
			validator.validate(vo, bindingResult, true);
			if (bindingResult.hasErrors()) {
				List<FieldErrorVM> errors = validationUtils.processFieldErrors(bindingResult.getFieldErrors());
				throw new BusinessException(errors);
			}
		}
		OutstationEnquiryVo created = profileRestController.create(vo);
		result.put("result", "CREATED");
		return result;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/filter", method = { RequestMethod.POST, RequestMethod.GET })
	public String summary(@ModelAttribute SearchCriteria dto, @PageableDefault(size = 5) Pageable pageRequest,
			BindingResult result, ModelMap model, HttpServletRequest request) {
		String returnPage = BASE_PAGE_URL + "/outstationEnquiry-start";
		validate(dto, result);
		if (result.hasErrors()) {
			List<FieldErrorVM> errors = validationUtils.processFieldErrors(result.getFieldErrors());
			throw new BusinessException(errors);
		}
		PageWrapperDTO searchResultPage = (PageWrapperDTO) profileRestController.findBySearchTerm(dto, pageRequest,
				request);
		WebUtils.setPageAndLinks(searchResultPage, model);
		model.addAttribute("USER_STATUS",
				masterRestController.getDetails(new MasterDetailVo("ENQUIRY_STATUS")).getDetails());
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
		OutstationEnquiryVo vo = profileRestController.findById(dto);
		model.addAttribute("dto", vo);
		model.addAttribute("pageTitle", "Edit Outstation Enquiry");
		model.addAttribute("isEdit", true);
		model.addAttribute("TOUR_TYPES",
				masterRestController.getDetails(new MasterDetailVo("TOUR_TYPES")).getDetails());
		model.addAttribute("GENDERS", masterRestController.getDetails(new MasterDetailVo("GENDERS")).getDetails());
		model.addAttribute("REFER_BY", masterRestController.getDetails(new MasterDetailVo("REFER_BY")).getDetails());
		model.addAttribute("DAILY_COMMUTER",
				masterRestController.getDetails(new MasterDetailVo("DAILY_COMMUTER")).getDetails());
		model.addAttribute("PAX_NUMBERS",
				masterRestController.getDetails(new MasterDetailVo("PAX_NUMBERS")).getDetails());
		model.addAttribute("VEHICLE_TYPE",
				masterRestController.getDetails(new MasterDetailVo("VEHICLE_TYPE")).getDetails());
		model.addAttribute("REMINDER_VALUES",
				masterRestController.getDetails(new MasterDetailVo("REMINDER_VALUES")).getDetails());
		model.addAttribute("OUTSTATION_ENQUIRY_VALUES",
				masterRestController.getDetails(new MasterDetailVo("OUTSTATION_ENQUIRY_VALUES")).getDetails());
		return BASE_PAGE_URL + "/editOutstationEnquiry";
	}

	@RequestMapping(value = "/update", method = { RequestMethod.POST, RequestMethod.GET })
	@ResponseBody
	public Map<String, Object> update(OutstationEnquiryVo vo, Model model, HttpSession session,
			BindingResult bindingResult) {
		Map<String, Object> result = new HashMap<>();
		if (null != validator) {
			validator.validate(vo, bindingResult, false);
			if (bindingResult.hasErrors()) {
				List<FieldErrorVM> errors = validationUtils.processFieldErrors(bindingResult.getFieldErrors());
				throw new BusinessException(errors);
			}
		}
		OutstationEnquiryVo updated = profileRestController.update(vo);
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

	@PostMapping(value = "/getFragmentByType")
	public String getFragmentByType(@Valid String code, @Valid Long id, ModelMap model) {
		OutstationEnquiryVo outstationVo = new OutstationEnquiryVo();
		if (id != null) {
			outstationVo = profileRestController.findById(new IdentityDTO(id));
			model.addAttribute("isEdit", true);
		}
		outstationVo.setType(new CodeAndDescriptionDTO(1l, code));
		model.addAttribute("dto", outstationVo);
		model.addAttribute("GENDERS", masterRestController.getDetails(new MasterDetailVo("GENDERS")).getDetails());
		model.addAttribute("REFER_BY", masterRestController.getDetails(new MasterDetailVo("REFER_BY")).getDetails());
		model.addAttribute("DAILY_COMMUTER",
				masterRestController.getDetails(new MasterDetailVo("DAILY_COMMUTER")).getDetails());
		model.addAttribute("PAX_NUMBERS",
				masterRestController.getDetails(new MasterDetailVo("PAX_NUMBERS")).getDetails());
		model.addAttribute("VEHICLE_TYPE",
				masterRestController.getDetails(new MasterDetailVo("VEHICLE_TYPE")).getDetails());
		model.addAttribute("REMINDER_VALUES",
				masterRestController.getDetails(new MasterDetailVo("REMINDER_VALUES")).getDetails());
		model.addAttribute("OUTSTATION_ENQUIRY_VALUES",
				masterRestController.getDetails(new MasterDetailVo("OUTSTATION_ENQUIRY_VALUES")).getDetails());
		return BASE_PAGE_URL + "/formOutstationEnquiry";
	}
	
	@PostMapping(value = "/getFragmentByReminderType")
	public String getFragmentByReminderType(@Valid String code, ModelMap model) {
		OutstationEnquiryVo outstationVo = new OutstationEnquiryVo();
		outstationVo.setReminder(code);
		model.addAttribute("dto", outstationVo);
		return "module/common/comments_date";
	}
}
