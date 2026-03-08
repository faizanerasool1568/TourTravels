package com.project.tour.travels.TourTravels.controller;

import java.io.IOException;
import java.time.Year;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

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
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.project.tour.travels.TourTravels.common.WebUtils;
import com.project.tour.travels.TourTravels.config.ValidationUtils;
import com.project.tour.travels.TourTravels.dto.BusinessException;
import com.project.tour.travels.TourTravels.dto.CodeAndDescriptionDTO;
import com.project.tour.travels.TourTravels.dto.DropDownDetailVo;
import com.project.tour.travels.TourTravels.dto.DropDownWrapper;
import com.project.tour.travels.TourTravels.dto.FieldErrorVM;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
import com.project.tour.travels.TourTravels.dto.MasterDetailVo;
import com.project.tour.travels.TourTravels.dto.PageWrapperDTO;
import com.project.tour.travels.TourTravels.dto.SearchCriteria;
import com.project.tour.travels.TourTravels.dto.VehicleVo;
import com.project.tour.travels.TourTravels.rest.controller.MasterRestController;
import com.project.tour.travels.TourTravels.rest.controller.VehicleRestController;
import com.project.tour.travels.TourTravels.validator.VehicleValidator;

@Controller
@RequestMapping("/vehicle")
public class VehicleController {

	private static final String BASE_PAGE_URL = "module/vehicle";
	@Autowired
	private MasterRestController masterRestController;
	@Autowired
	VehicleValidator validator;
	@Autowired
	private VehicleRestController profileRestController;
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
		return BASE_PAGE_URL + "/vehicle-start";
	}

	@RequestMapping(value = "/new", method = { RequestMethod.POST, RequestMethod.GET })
	public String newPage(Model model, HttpSession session) {
		model.addAttribute("dto", new VehicleVo());
		model.addAttribute("isEdit", false);
		model.addAttribute("pageTitle", "Vehicle Registration");
		DropDownDetailVo vo = masterRestController.getDetailByTypeCode(new MasterDetailVo("YEAR_APPLICABLE"));
		int currentYear = Year.now().getValue();
		List<Long> years = LongStream.rangeClosed(currentYear - Integer.parseInt(vo.getDescription()), currentYear)
				.boxed().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		model.addAttribute("VEHICLE_TYPE",
				masterRestController.getDetails(new MasterDetailVo("VEHICLE_TYPE")).getDetails());
		model.addAttribute("OWNERS", masterRestController.getDetails(new MasterDetailVo("OWNERS")).getDetails());
		model.addAttribute("INSURANCE_PROVIDER",
				masterRestController.getDetails(new MasterDetailVo("INSURANCE_PROVIDER")).getDetails());
		model.addAttribute("VEHICLE_BRAND",
				masterRestController.getDetails(new MasterDetailVo("VEHICLE_BRAND")).getDetails());
		model.addAttribute("OWNERSHIP", masterRestController.getDetails(new MasterDetailVo("OWNERSHIP")).getDetails());
		model.addAttribute("PAYMENT_METHOD",
				masterRestController.getDetails(new MasterDetailVo("PAYMENT_METHOD")).getDetails());
		model.addAttribute("INSURANCE_TYPES",
				masterRestController.getDetails(new MasterDetailVo("INSURANCE_TYPES")).getDetails());
		model.addAttribute("VEHICLE_MONTH", getMonths().getDetails());
		model.addAttribute("YEARS", getYears(years));
		model.addAttribute("REMINDER_VALUES",
				masterRestController.getDetails(new MasterDetailVo("REMINDER_VALUES")).getDetails());
		model.addAttribute("VEHICLE_REGISTRATION_TYPE",
				masterRestController.getDetails(new MasterDetailVo("VEHICLE_REGISTRATION_TYPE")).getDetails());
		return BASE_PAGE_URL + "/createVehicle";
	}

	private List<DropDownDetailVo> getYears(List<Long> years) {
		List<DropDownDetailVo> details = new ArrayList<>();
		for (Long year : years) {
			details.add(new DropDownDetailVo(year, year.toString(), year.toString()));
		}
		return details;
	}

	private DropDownWrapper getMonths() {
		DropDownWrapper downWrapper = new DropDownWrapper();
		downWrapper.getDetails().add(new DropDownDetailVo(1l, "January", "January"));
		downWrapper.getDetails().add(new DropDownDetailVo(2l, "February", "February"));
		downWrapper.getDetails().add(new DropDownDetailVo(3l, "March", "March"));
		downWrapper.getDetails().add(new DropDownDetailVo(4l, "April", "April"));
		downWrapper.getDetails().add(new DropDownDetailVo(5l, "May", "May"));
		downWrapper.getDetails().add(new DropDownDetailVo(6l, "June", "June"));
		downWrapper.getDetails().add(new DropDownDetailVo(7l, "July", "July"));
		downWrapper.getDetails().add(new DropDownDetailVo(8l, "August", "August"));
		downWrapper.getDetails().add(new DropDownDetailVo(9l, "September", "September"));
		downWrapper.getDetails().add(new DropDownDetailVo(10l, "October", "October"));
		downWrapper.getDetails().add(new DropDownDetailVo(11l, "November", "November"));
		downWrapper.getDetails().add(new DropDownDetailVo(12l, "December", "December"));
		return downWrapper;
	}

	@RequestMapping(value = "/create", method = { RequestMethod.POST, RequestMethod.GET })
	@ResponseBody
	public Map<String, Object> createUser(VehicleVo vo, Model model, HttpSession session, BindingResult bindingResult) {
		Map<String, Object> result = new HashMap<>();
		if (null != validator) {
			validator.validate(vo, bindingResult, true);
			if (bindingResult.hasErrors()) {
				List<FieldErrorVM> errors = validationUtils.processFieldErrors(bindingResult.getFieldErrors());
				throw new BusinessException(errors);
			}
		}
		VehicleVo created = profileRestController.create(vo);
		result.put("result", "CREATED");
		return result;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/filter", method = { RequestMethod.POST, RequestMethod.GET })
	public String summary(@ModelAttribute SearchCriteria dto, @PageableDefault(size = 5) Pageable pageRequest,
			BindingResult result, ModelMap model, HttpServletRequest request) {
		String returnPage = BASE_PAGE_URL + "/vehicle-start";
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
		VehicleVo vo = profileRestController.findById(dto);
		model.addAttribute("isEdit", true);
		model.addAttribute("pageTitle", "Edit Vehicle Registration");
		DropDownDetailVo detailVo = masterRestController.getDetailByTypeCode(new MasterDetailVo("YEAR_APPLICABLE"));
		int currentYear = Year.now().getValue();
		List<Long> years = LongStream
				.rangeClosed(currentYear - Integer.parseInt(detailVo.getDescription()), currentYear).boxed()
				.collect(Collectors.toList());
		model.addAttribute("VEHICLE_TYPE",
				masterRestController.getDetails(new MasterDetailVo("VEHICLE_TYPE")).getDetails());
		model.addAttribute("OWNERS", masterRestController.getDetails(new MasterDetailVo("OWNERS")).getDetails());
		model.addAttribute("INSURANCE_PROVIDER",
				masterRestController.getDetails(new MasterDetailVo("INSURANCE_PROVIDER")).getDetails());
		model.addAttribute("VEHICLE_BRAND",
				masterRestController.getDetails(new MasterDetailVo("VEHICLE_BRAND")).getDetails());
		model.addAttribute("OWNERSHIP", masterRestController.getDetails(new MasterDetailVo("OWNERSHIP")).getDetails());
		model.addAttribute("PAYMENT_METHOD",
				masterRestController.getDetails(new MasterDetailVo("PAYMENT_METHOD")).getDetails());
		model.addAttribute("INSURANCE_TYPES",
				masterRestController.getDetails(new MasterDetailVo("INSURANCE_TYPES")).getDetails());
		model.addAttribute("VEHICLE_MONTH", getMonths().getDetails());
		model.addAttribute("YEARS", getYears(years));
		model.addAttribute("REMINDER_VALUES",
				masterRestController.getDetails(new MasterDetailVo("REMINDER_VALUES")).getDetails());
		model.addAttribute("VEHICLE_REGISTRATION_TYPE",
				masterRestController.getDetails(new MasterDetailVo("VEHICLE_REGISTRATION_TYPE")).getDetails());
		if (vo.getModelNumber() != null)
			model.addAttribute("MODEL_NUMBER_VALUES",
					masterRestController.getDetails(new MasterDetailVo("MODEL_NUMBER_VALUES")).getDetails());
		else {
			List<DropDownDetailVo> detail = new ArrayList<>();
			detail.add(new DropDownDetailVo(0l, "NOT_APPLICABLE", "Not Applicable"));
			model.addAttribute("MODEL_NUMBER_VALUES", detail);
			vo.setModelNumber(new CodeAndDescriptionDTO(0l));
		}
		model.addAttribute("dto", vo);
		return BASE_PAGE_URL + "/editVehicle";
	}

	@RequestMapping(value = "/update", method = { RequestMethod.POST, RequestMethod.GET })
	@ResponseBody
	public Map<String, Object> update(VehicleVo vo, Model model, HttpSession session, BindingResult bindingResult) {
		Map<String, Object> result = new HashMap<>();
		if (null != validator) {
			validator.validate(vo, bindingResult, false);
			if (bindingResult.hasErrors()) {
				List<FieldErrorVM> errors = validationUtils.processFieldErrors(bindingResult.getFieldErrors());
				throw new BusinessException(errors);
			}
		}
		VehicleVo updated = profileRestController.update(vo);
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
		VehicleVo outstationVo = new VehicleVo();
		outstationVo.setReminder(code);
		model.addAttribute("dto", outstationVo);
		return "module/common/comments_date";
	}

	@PostMapping(value = "/getFragmentByVehicleManufacturer")
	@ResponseBody
	public List<DropDownDetailVo> getFragmentByVehicleManufacturer(@Valid Long id, ModelMap model) {
		return masterRestController.getDetailByTypeId(new MasterDetailVo("MODEL_NUMBER_VALUES", id));
	}
}
