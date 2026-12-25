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
import com.project.tour.travels.TourTravels.domain.HolidayPackageEnquiry;
import com.project.tour.travels.TourTravels.dto.CodeAndDescriptionDTO;
import com.project.tour.travels.TourTravels.dto.FieldErrorVM;
import com.project.tour.travels.TourTravels.dto.HolidayPackageEnquiryVo;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
import com.project.tour.travels.TourTravels.dto.PageWrapperDTO;
import com.project.tour.travels.TourTravels.dto.SearchCriteria;
import com.project.tour.travels.TourTravels.dto.Tour_Services_Constants;
import com.project.tour.travels.TourTravels.mapper.ReportMapper;
import com.project.tour.travels.TourTravels.repo.ConfigurationValueRepository;
import com.project.tour.travels.TourTravels.repo.HolidayPackageEnquiryRepository;
import com.project.tour.travels.TourTravels.repo.UserLoginProfileRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class HolidayPackageEnquiryServiceImpl
		extends AbstractCrudService<HolidayPackageEnquiryVo, UserLoginProfileRepository> {
	private static final Logger LOGGER = LoggerFactory.getLogger(HolidayPackageEnquiryServiceImpl.class);

	private @Autowired ConfigurationValueRepository configurationValueRepository;
	private @Autowired ReportMapper reportMapper;
	private @Autowired ReportsExcelGenerator reportsExcelGenerator;
	private @Autowired HolidayPackageEnquiryRepository repo;

	@Autowired
	public HolidayPackageEnquiryServiceImpl() {
		super(Tour_Services_Constants.HOLIDAY_PACKAGE_ENQUIRY, HolidayPackageEnquiryServiceImpl.class);

	}

	@Override
	public PageWrapperDTO<HolidayPackageEnquiryVo> filter(SearchCriteria searchCriteria, Pageable pageable) {
		PageHelper.startPage(pageable.getPageNumber() + 1, pageable.getPageSize());
		List<HolidayPackageEnquiryVo> usage = reportMapper.getHolidayPacakgeEnquiryReport(searchCriteria);
		Page<?> page = (Page<?>) usage;
		org.springframework.data.domain.Page<HolidayPackageEnquiryVo> pageDto = new PageImpl(page.getResult(), pageable,
				page.getTotal());
		PageWrapperDTO<HolidayPackageEnquiryVo> pageWrapperDTO = new PageWrapperDTO<HolidayPackageEnquiryVo>(pageDto);
		return pageWrapperDTO;
	}

	@Override
	public List<FieldErrorVM> isDuplicateRecordExists(HolidayPackageEnquiryVo Entry) {
		return null;
	}

	@Override
	public HolidayPackageEnquiryVo createOrUpdate(HolidayPackageEnquiryVo vo, boolean isCreate) {
		HolidayPackageEnquiry entity = null;
		if (isCreate) {
			entity = new HolidayPackageEnquiry();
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
		entity.setDestinationId(configurationValueRepository.findOne(vo.getDestination().getId()));
		entity.setHolidayPackageId(configurationValueRepository.findOne(vo.getHolidayPackage().getId()));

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
		HolidayPackageEnquiry loginProfile = repo.findOne(dto.getId());
		loginProfile.setStatus(
				configurationValueRepository.findByConfigurationType_CodeAndCode("ENQUIRY_STATUS", "COMPLETED"));
		loginProfile.setModifiedDate(LocalDateTime.now());
		loginProfile.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
		repo.saveAndFlush(loginProfile);
	}

	@Override
	public HolidayPackageEnquiryVo mapEntityIntoDTO(Long id, boolean isDelete) {
		HolidayPackageEnquiryVo DriverProfileVo = new HolidayPackageEnquiryVo();
		HolidayPackageEnquiry loginProfile = repo.findOne(id);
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
		if (loginProfile.getDestinationId() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getDestinationId().getId());
			DriverProfileVo
					.setDestination(new CodeAndDescriptionDTO(value.getId(), value.getCode(), value.getDescription()));
		}
		if (loginProfile.getHolidayPackageId() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getHolidayPackageId().getId());
			DriverProfileVo.setHolidayPackage(
					new CodeAndDescriptionDTO(value.getId(), value.getCode(), value.getDescription()));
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
		list = reportMapper.getHolidayPackageEnquiryReportDownload(searchCriteria);
		List<String> headers = Arrays.asList("Full Name", "Mobile Number", "WhatsApp Number", "Email ID",
				"Type of Enquiry", "From Date and Time", "To Date and Time", "From Location", "To Location",
				"Holiday Package", "Destination", "Refer By", "Daily Commuter", "Reminder Flag", "Reminder Date",
				"Status", "Last Approver Comments", "Created Date", "Created By");
		searchCriteria.setReportName(Tour_Services_Constants.HOLIDAY_PACKAGE_ENQUIRY);
		try {
			fileName = reportsExcelGenerator.generateReport(list, headers, "Holiday Package Enquiry Report",
					searchCriteria);
		} catch (Exception e) {
			LOGGER.info("GOT ERROR : ", e);
		}
		return fileName;
	}

}
