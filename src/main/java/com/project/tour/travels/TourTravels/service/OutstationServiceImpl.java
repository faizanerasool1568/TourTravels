package com.project.tour.travels.TourTravels.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.project.tour.travels.TourTravels.config.SecurityUtils;
import com.project.tour.travels.TourTravels.domain.ConfigurationValue;
import com.project.tour.travels.TourTravels.domain.OutstationTrip;
import com.project.tour.travels.TourTravels.domain.UserLoginProfile;
import com.project.tour.travels.TourTravels.domain.UserProfileInfo;
import com.project.tour.travels.TourTravels.dto.CodeAndDescriptionDTO;
import com.project.tour.travels.TourTravels.dto.DriverProfileVo;
import com.project.tour.travels.TourTravels.dto.FieldErrorVM;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
import com.project.tour.travels.TourTravels.dto.OutstationVo;
import com.project.tour.travels.TourTravels.dto.PageWrapperDTO;
import com.project.tour.travels.TourTravels.dto.SearchCriteria;
import com.project.tour.travels.TourTravels.dto.Tour_Services_Constants;
import com.project.tour.travels.TourTravels.mapper.ReportMapper;
import com.project.tour.travels.TourTravels.repo.ConfigurationValueRepository;
import com.project.tour.travels.TourTravels.repo.OutstationTripRepository;
import com.project.tour.travels.TourTravels.repo.UserLoginProfileRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class OutstationServiceImpl extends AbstractCrudService<OutstationVo, UserLoginProfileRepository> {
	private static final Logger LOGGER = LoggerFactory.getLogger(OutstationServiceImpl.class);

	private @Autowired ConfigurationValueRepository configurationValueRepository;
	private @Autowired ReportMapper reportMapper;
	private @Autowired HelperService helperService;
	private @Autowired ReportsExcelGenerator reportsExcelGenerator;
	private @Autowired OutstationTripRepository repo;

	@Autowired
	public OutstationServiceImpl() {
		super(Tour_Services_Constants.CREATE_OUTSTATION, OutstationServiceImpl.class);

	}

	@Override
	public PageWrapperDTO<OutstationVo> filter(SearchCriteria searchCriteria, Pageable pageable) {
		PageHelper.startPage(pageable.getPageNumber() + 1, pageable.getPageSize());
		List<OutstationVo> usage = reportMapper.getOutstationReport(searchCriteria);
		Page<?> page = (Page<?>) usage;
		org.springframework.data.domain.Page<OutstationVo> pageDto = new PageImpl(page.getResult(), pageable,
				page.getTotal());
		PageWrapperDTO<OutstationVo> pageWrapperDTO = new PageWrapperDTO<OutstationVo>(pageDto);
		return pageWrapperDTO;
	}

	@Override
	public List<FieldErrorVM> isDuplicateRecordExists(OutstationVo Entry) {
		return null;
	}

	@Override
	public OutstationVo createOrUpdate(OutstationVo vo, boolean isCreate) {
		OutstationTrip entity = null;
		if (isCreate) {
			entity = new OutstationTrip();
		} else {
			entity = repo.findOne(vo.getId());
		}
		if (isCreate) {
			entity.setCreatedDate(LocalDateTime.now());
			entity.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
			entity.setModifiedDate(LocalDateTime.now());
			entity.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
		} else {
			entity.setModifiedDate(LocalDateTime.now());
			entity.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
		}
		// Personal Info
		entity.setFirstName(vo.getFirstName());
		entity.setLastName(vo.getLastName());
		entity.setEmail(vo.getEmail());
		entity.setMobileNumber(vo.getMobileNumber());
		entity.setWhatsAppNumber(vo.getMobileNumber());
		entity.setGenderId(configurationValueRepository.findOne(vo.getGender().getId()));
		entity.setType(
				configurationValueRepository.findByConfigurationType_CodeAndCode("TOUR_TYPES", vo.getType().getCode()));
		if (vo.getReferredBy() != null && vo.getReferredBy().getId() != null)
			entity.setReferById(configurationValueRepository.findOne(vo.getReferredBy().getId()));
		// Outstation Detail
		entity.setFromDate(vo.getFromDate());
		entity.setToDate(vo.getToDate());
		entity.setFromTime(vo.getFromTime());
		entity.setToTime(vo.getToTime());
		entity.setFromLocation(vo.getFromLocation());
		entity.setToLocation(vo.getToLocation());
		entity.setExactFrom(vo.getExactFrom());
		entity.setExactTo(vo.getExactTo());

		entity.setReturnExactFrom(vo.getReturnExactFrom());
		entity.setReturnExactTo(vo.getReturnExactTo());
		entity.setReturnLocation(vo.getReturnLocation());
		entity.setToReturn(vo.getToReturn());

		if (vo.getNumberOfPax() != null && vo.getNumberOfPax().getId() != null)
			entity.setNumberOfPax(configurationValueRepository.findOne(vo.getNumberOfPax().getId()));
		if (vo.getVehicleType() != null && vo.getVehicleType().getId() != null)
			entity.setVehicleType(configurationValueRepository.findOne(vo.getVehicleType().getId()));
		if (vo.getGst() != null && vo.getGst().getId() != null)
			entity.setGst(configurationValueRepository.findOne(vo.getGst().getId()));
		if (vo.getDailyCommuter() != null && vo.getDailyCommuter().getId() != null)
			entity.setDailyCommuterId(configurationValueRepository.findOne(vo.getDailyCommuter().getId()));

		// Salary Details
		entity.setAmount(vo.getAmount().toString());
		entity.setBalanceAmount(vo.getBalanceAmount().toString());
		entity.setAdvPaymentAmount(vo.getAdvPaymentAmount().toString());
		entity.setReminderRequired(vo.getReminder());
		if (vo.getReminder().equals("YES"))
			entity.setReminderDate(vo.getReminderDate());
		else {
			entity.setReminderDate(null);
			entity.setComments(vo.getComments());
		}
		// Documents
		helperService.insertOrUpdateDocuments(vo, entity);
		entity.setStatus(configurationValueRepository.findByConfigurationType_CodeAndCode("ENQUIRY_STATUS", "ACTIVE"));
		entity = repo.saveAndFlush(entity);
		vo.setId(entity.getId());
		return vo;
	}

	@Override
	public void delete(IdentityDTO dto, boolean isDelete) {
		OutstationTrip loginProfile = repo.findOne(dto.getId());
		loginProfile.setStatus(
				configurationValueRepository.findByConfigurationType_CodeAndCode("ENQUIRY_STATUS", "COMPLETED"));
		loginProfile.setModifiedDate(LocalDateTime.now());
		loginProfile.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
		repo.saveAndFlush(loginProfile);
	}

	@Override
	public OutstationVo mapEntityIntoDTO(Long id, boolean isDelete) {
		OutstationVo DriverProfileVo = new OutstationVo();
		OutstationTrip loginProfile = repo.findOne(id);
		BeanUtils.copyProperties(loginProfile, DriverProfileVo);
		DriverProfileVo.setId(loginProfile.getId());
		ConfigurationValue type = configurationValueRepository.findOne(loginProfile.getType().getId());
		DriverProfileVo.setType(new CodeAndDescriptionDTO(type.getId(), type.getCode(), type.getDescription()));
		DriverProfileVo.setGender(new CodeAndDescriptionDTO(loginProfile.getGenderId().getId()));
		if (loginProfile.getDailyCommuterId() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getDailyCommuterId().getId());
			DriverProfileVo.setDailyCommuter(new CodeAndDescriptionDTO(loginProfile.getDailyCommuterId().getId(),
					value.getCode(), value.getDescription()));
		}
		if (loginProfile.getReferById() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getReferById().getId());
			DriverProfileVo.setReferredBy(new CodeAndDescriptionDTO(loginProfile.getReferById().getId(),
					value.getCode(), value.getDescription()));
		}
		if (loginProfile.getNumberOfPax() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getNumberOfPax().getId());
			DriverProfileVo
					.setNumberOfPax(new CodeAndDescriptionDTO(value.getId(), value.getCode(), value.getDescription()));
		}

		if (loginProfile.getVehicleType() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getVehicleType().getId());
			DriverProfileVo
					.setVehicleType(new CodeAndDescriptionDTO(value.getId(), value.getCode(), value.getDescription()));
		}
		if (loginProfile.getGst() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getGst().getId());
			DriverProfileVo.setGst(new CodeAndDescriptionDTO(value.getId(), value.getCode(), value.getDescription()));
		}
		if (loginProfile.getReminderRequired() != null) {
			DriverProfileVo.setReminder(loginProfile.getReminderRequired());
		}
		DriverProfileVo.setAmount(new BigDecimal(loginProfile.getAmount()));
		DriverProfileVo.setBalanceAmount(new BigDecimal(loginProfile.getBalanceAmount()));
		DriverProfileVo.setAdvPaymentAmount(new BigDecimal(loginProfile.getAdvPaymentAmount()));
		helperService.setDocuments(loginProfile, DriverProfileVo);
		return DriverProfileVo;
	}

	@Override
	public String download(SearchCriteria searchCriteria) {
		String fileName = "";
		@SuppressWarnings("rawtypes")
		List list = new ArrayList();
		list = reportMapper.getOutstationReportDownload(searchCriteria);
		List<String> headers = Arrays.asList("Booking Type", "Full Name", "Mobile Number", "WhatsApp Number",
				"Email ID", "Outstation From Date and Time", "Outstation To/Return Date and Time", "From Location",
				"To Location", "Return From Location", "Return To Location", "Final Amount", "Advance Paid Amount",
				"Balance Amount", "Refer By", "Daily Commuter", "Reminder Flag", "Reminder Date", "Status",
				"Last Approver Comments", "Created Date", "Created By");
		searchCriteria.setReportName(Tour_Services_Constants.CREATE_OUTSTATION);
		try {
			fileName = reportsExcelGenerator.generateReport(list, headers, "Outstation Report", searchCriteria);
		} catch (Exception e) {
			LOGGER.info("GOT ERROR : ", e);
		}
		return fileName;
	}

}
