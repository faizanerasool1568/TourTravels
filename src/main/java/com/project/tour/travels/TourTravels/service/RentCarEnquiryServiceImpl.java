package com.project.tour.travels.TourTravels.service;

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
import com.project.tour.travels.TourTravels.domain.RentCarEnquiry;
import com.project.tour.travels.TourTravels.dto.CodeAndDescriptionDTO;
import com.project.tour.travels.TourTravels.dto.FieldErrorVM;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
import com.project.tour.travels.TourTravels.dto.PageWrapperDTO;
import com.project.tour.travels.TourTravels.dto.RentCarEnquiryVo;
import com.project.tour.travels.TourTravels.dto.SearchCriteria;
import com.project.tour.travels.TourTravels.dto.Tour_Services_Constants;
import com.project.tour.travels.TourTravels.mapper.ReportMapper;
import com.project.tour.travels.TourTravels.repo.ConfigurationValueRepository;
import com.project.tour.travels.TourTravels.repo.RentCarEnquiryRepository;
import com.project.tour.travels.TourTravels.repo.UserLoginProfileRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class RentCarEnquiryServiceImpl extends AbstractCrudService<RentCarEnquiryVo, UserLoginProfileRepository> {
	private static final Logger LOGGER = LoggerFactory.getLogger(RentCarEnquiryServiceImpl.class);

	private @Autowired ConfigurationValueRepository configurationValueRepository;
	private @Autowired ReportMapper reportMapper;
	private @Autowired ReportsExcelGenerator reportsExcelGenerator;
	private @Autowired RentCarEnquiryRepository repo;

	@Autowired
	public RentCarEnquiryServiceImpl() {
		super(Tour_Services_Constants.RENT_CAR_ENQUIRY, RentCarEnquiryServiceImpl.class);

	}

	@Override
	public PageWrapperDTO<RentCarEnquiryVo> filter(SearchCriteria searchCriteria, Pageable pageable) {
		PageHelper.startPage(pageable.getPageNumber() + 1, pageable.getPageSize());
		List<RentCarEnquiryVo> usage = reportMapper.getRentCarEnquiryReport(searchCriteria);
		Page<?> page = (Page<?>) usage;
		org.springframework.data.domain.Page<RentCarEnquiryVo> pageDto = new PageImpl(page.getResult(), pageable,
				page.getTotal());
		PageWrapperDTO<RentCarEnquiryVo> pageWrapperDTO = new PageWrapperDTO<RentCarEnquiryVo>(pageDto);
		return pageWrapperDTO;
	}

	@Override
	public List<FieldErrorVM> isDuplicateRecordExists(RentCarEnquiryVo Entry) {
		return null;
	}

	@Override
	public RentCarEnquiryVo createOrUpdate(RentCarEnquiryVo vo, boolean isCreate) {
		RentCarEnquiry entity = null;
		if (isCreate) {
			entity = new RentCarEnquiry();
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
		if (vo.getWithDriver() != null && vo.getWithDriver().getId() != null)
			entity.setWithDriver(configurationValueRepository.findOne(vo.getWithDriver().getId()));
		entity.setTypeOfCar(configurationValueRepository.findOne(vo.getTypeOfCar().getId()));

		if (vo.getReferredBy() != null && vo.getReferredBy().getId() != null)
			entity.setReferById(configurationValueRepository.findOne(vo.getReferredBy().getId()));
		// Outstation Detail
		entity.setFromDate(vo.getFromDate());
		entity.setToDate(vo.getToDate());
		entity.setFromTime(vo.getFromTime());
		entity.setToTime(vo.getToTime());
		entity.setFromLocation(vo.getFromLocation());
		entity.setToLocation(vo.getToLocation());
		entity.setReminderRequired(vo.getReminder());
		if (vo.getReminder().equals("YES"))
			entity.setReminderDate(vo.getReminderDate());
		else {
			entity.setReminderDate(null);
			entity.setComments(vo.getComments());
		}
		entity.setEnquiryType(configurationValueRepository.findOne(vo.getTypeOfEnquiry().getId()));

		if (vo.getNumberOfPax() != null && vo.getNumberOfPax().getId() != null)
			entity.setNumberOfPax(configurationValueRepository.findOne(vo.getNumberOfPax().getId()));
		if (vo.getVehicleType() != null && vo.getVehicleType().getId() != null)
			entity.setVehicleType(configurationValueRepository.findOne(vo.getVehicleType().getId()));
		if (vo.getDailyCommuter() != null && vo.getDailyCommuter().getId() != null)
			entity.setDailyCommuterId(configurationValueRepository.findOne(vo.getDailyCommuter().getId()));

		entity.setStatus(configurationValueRepository.findByConfigurationType_CodeAndCode("ENQUIRY_STATUS", "ACTIVE"));
		entity = repo.saveAndFlush(entity);
		vo.setId(entity.getId());
		return vo;
	}

	@Override
	public void delete(IdentityDTO dto, boolean isDelete) {
		RentCarEnquiry loginProfile = repo.findOne(dto.getId());
		loginProfile.setStatus(
				configurationValueRepository.findByConfigurationType_CodeAndCode("ENQUIRY_STATUS", "COMPLETED"));
		loginProfile.setModifiedDate(LocalDateTime.now());
		loginProfile.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
		repo.saveAndFlush(loginProfile);
	}

	@Override
	public RentCarEnquiryVo mapEntityIntoDTO(Long id, boolean isDelete) {
		RentCarEnquiryVo DriverProfileVo = new RentCarEnquiryVo();
		RentCarEnquiry loginProfile = repo.findOne(id);
		BeanUtils.copyProperties(loginProfile, DriverProfileVo);
		DriverProfileVo.setId(loginProfile.getId());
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
		if (loginProfile.getWithDriver() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getWithDriver().getId());
			DriverProfileVo
					.setWithDriver(new CodeAndDescriptionDTO(value.getId(), value.getCode(), value.getDescription()));
		}
		if (loginProfile.getTypeOfCar() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getTypeOfCar().getId());
			DriverProfileVo
					.setTypeOfCar(new CodeAndDescriptionDTO(value.getId(), value.getCode(), value.getDescription()));
		}
		if (loginProfile.getEnquiryType() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getEnquiryType().getId());
			DriverProfileVo.setTypeOfEnquiry(
					new CodeAndDescriptionDTO(value.getId(), value.getCode(), value.getDescription()));
		}
		if (loginProfile.getReminderRequired() != null) {
			DriverProfileVo.setReminder(loginProfile.getReminderRequired());
		}
		return DriverProfileVo;
	}

	@Override
	public String download(SearchCriteria searchCriteria) {
		String fileName = "";
		@SuppressWarnings("rawtypes")
		List list = new ArrayList();
		list = reportMapper.getRentCarEnquiryReportDownload(searchCriteria);
		List<String> headers = Arrays.asList("Full Name", "Mobile Number", "WhatsApp Number", "Email ID",
				"Type of Enquiry", "Rent From Date and Time", "Rent To Date and Time", "From Location", "To Location",
				"Type of Car", "With Driver", "Refer By", "Daily Commuter", "Reminder Flag", "Reminder Date", "Status",
				"Last Approver Comments", "Created Date", "Created By");
		searchCriteria.setReportName(Tour_Services_Constants.RENT_CAR_ENQUIRY);
		try {
			fileName = reportsExcelGenerator.generateReport(list, headers, "Rent Car Enquiry Report", searchCriteria);
		} catch (Exception e) {
			LOGGER.info("GOT ERROR : ", e);
		}
		return fileName;
	}

}
