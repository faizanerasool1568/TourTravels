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
import com.project.tour.travels.TourTravels.domain.DriverEnquiry;
import com.project.tour.travels.TourTravels.dto.CodeAndDescriptionDTO;
import com.project.tour.travels.TourTravels.dto.DriverEnquiryVo;
import com.project.tour.travels.TourTravels.dto.FieldErrorVM;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
import com.project.tour.travels.TourTravels.dto.PageWrapperDTO;
import com.project.tour.travels.TourTravels.dto.SearchCriteria;
import com.project.tour.travels.TourTravels.dto.Tour_Services_Constants;
import com.project.tour.travels.TourTravels.mapper.ReportMapper;
import com.project.tour.travels.TourTravels.repo.ConfigurationValueRepository;
import com.project.tour.travels.TourTravels.repo.DriverEnquiryRepository;
import com.project.tour.travels.TourTravels.repo.UserLoginProfileRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class DriverEnquiryServiceImpl extends AbstractCrudService<DriverEnquiryVo, UserLoginProfileRepository> {
	private static final Logger LOGGER = LoggerFactory.getLogger(DriverEnquiryServiceImpl.class);

	private @Autowired ConfigurationValueRepository configurationValueRepository;
	private @Autowired ReportMapper reportMapper;
	private @Autowired ReportsExcelGenerator reportsExcelGenerator;
	private @Autowired DriverEnquiryRepository repo;

	@Autowired
	public DriverEnquiryServiceImpl() {
		super(Tour_Services_Constants.DRIVER_ENQUIRY, DriverEnquiryServiceImpl.class);

	}

	@Override
	public PageWrapperDTO<DriverEnquiryVo> filter(SearchCriteria searchCriteria, Pageable pageable) {
		PageHelper.startPage(pageable.getPageNumber() + 1, pageable.getPageSize());
		List<DriverEnquiryVo> usage = reportMapper.getDriverEnquiryReport(searchCriteria);
		Page<?> page = (Page<?>) usage;
		org.springframework.data.domain.Page<DriverEnquiryVo> pageDto = new PageImpl(page.getResult(), pageable,
				page.getTotal());
		PageWrapperDTO<DriverEnquiryVo> pageWrapperDTO = new PageWrapperDTO<DriverEnquiryVo>(pageDto);
		return pageWrapperDTO;
	}

	@Override
	public List<FieldErrorVM> isDuplicateRecordExists(DriverEnquiryVo Entry) {
		return null;
	}

	@Override
	public DriverEnquiryVo createOrUpdate(DriverEnquiryVo vo, boolean isCreate) {
		DriverEnquiry entity = null;
		if (isCreate) {
			entity = new DriverEnquiry();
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
		entity.setState(configurationValueRepository.findOne(vo.getState().getId()));
		entity.setIndustryExperience(configurationValueRepository.findOne(vo.getIndustyExperience().getId()));

		if (vo.getReferredBy() != null && vo.getReferredBy().getId() != null)
			entity.setReferById(configurationValueRepository.findOne(vo.getReferredBy().getId()));
		// Outstation Detail
		entity.setCity(vo.getCity());
		entity.setReminderRequired(vo.getReminder());
		if (vo.getReminder().equals("YES"))
			entity.setReminderDate(vo.getReminderDate());
		else {
			entity.setReminderDate(null);
			entity.setComments(vo.getComments());
		}
		entity.setEnquiryType(configurationValueRepository.findByConfigurationType_CodeAndCode("DRIVER_ENQUIRY_VALUES",
				vo.getTypeOfEnquiry().getCode()));

		if (vo.getNumberOfYears() != null && vo.getNumberOfYears().getId() != null)
			entity.setNumberOfYear(configurationValueRepository.findOne(vo.getNumberOfYears().getId()));
		if (vo.getTrLicense() != null && vo.getTrLicense().getId() != null)
			entity.setTrLicense(configurationValueRepository.findOne(vo.getTrLicense().getId()));
		if (vo.getDailyCommuter() != null && vo.getDailyCommuter().getId() != null)
			entity.setDailyCommuterId(configurationValueRepository.findOne(vo.getDailyCommuter().getId()));
		if (vo.getPoliceVerification() != null && vo.getPoliceVerification().getId() != null)
			entity.setPoliceVerificationId(configurationValueRepository.findOne(vo.getPoliceVerification().getId()));
		if (vo.getMumbaiExperience() != null && vo.getMumbaiExperience().getId() != null)
			entity.setMumbaiExperience(configurationValueRepository.findOne(vo.getMumbaiExperience().getId()));

		entity.setStatus(configurationValueRepository.findByConfigurationType_CodeAndCode("ENQUIRY_STATUS", "ACTIVE"));
		entity = repo.saveAndFlush(entity);
		vo.setId(entity.getId());
		return vo;
	}

	@Override
	public void delete(IdentityDTO dto, boolean isDelete) {
		DriverEnquiry loginProfile = repo.findOne(dto.getId());
		loginProfile.setStatus(
				configurationValueRepository.findByConfigurationType_CodeAndCode("ENQUIRY_STATUS", "COMPLETED"));
		loginProfile.setModifiedDate(LocalDateTime.now());
		loginProfile.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
		repo.saveAndFlush(loginProfile);
	}

	@Override
	public DriverEnquiryVo mapEntityIntoDTO(Long id, boolean isDelete) {
		DriverEnquiryVo DriverProfileVo = new DriverEnquiryVo();
		DriverEnquiry loginProfile = repo.findOne(id);
		BeanUtils.copyProperties(loginProfile, DriverProfileVo);
		DriverProfileVo.setId(loginProfile.getId());
		DriverProfileVo.setGender(new CodeAndDescriptionDTO(loginProfile.getGenderId().getId()));
		if (loginProfile.getDailyCommuterId() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getDailyCommuterId().getId());
			DriverProfileVo.setDailyCommuter(new CodeAndDescriptionDTO(loginProfile.getDailyCommuterId().getId(),
					value.getCode(), value.getDescription()));
		}
		if (loginProfile.getPoliceVerificationId() != null) {
			ConfigurationValue value = configurationValueRepository
					.findOne(loginProfile.getPoliceVerificationId().getId());
			DriverProfileVo.setPoliceVerification(new CodeAndDescriptionDTO(
					loginProfile.getPoliceVerificationId().getId(), value.getCode(), value.getDescription()));
		}
		if (loginProfile.getReferById() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getReferById().getId());
			DriverProfileVo.setReferredBy(new CodeAndDescriptionDTO(loginProfile.getReferById().getId(),
					value.getCode(), value.getDescription()));
		}
		if (loginProfile.getState() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getState().getId());
			DriverProfileVo.setState(new CodeAndDescriptionDTO(value.getId(), value.getCode(), value.getDescription()));
		}

		if (loginProfile.getIndustryExperience() != null) {
			ConfigurationValue value = configurationValueRepository
					.findOne(loginProfile.getIndustryExperience().getId());
			DriverProfileVo.setIndustyExperience(
					new CodeAndDescriptionDTO(value.getId(), value.getCode(), value.getDescription()));
		}
		if (loginProfile.getNumberOfYear() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getNumberOfYear().getId());
			DriverProfileVo.setNumberOfYears(
					new CodeAndDescriptionDTO(value.getId(), value.getCode(), value.getDescription()));
		}
		if (loginProfile.getTrLicense() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getTrLicense().getId());
			DriverProfileVo
					.setTrLicense(new CodeAndDescriptionDTO(value.getId(), value.getCode(), value.getDescription()));
		}
		if (loginProfile.getMumbaiExperience() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getMumbaiExperience().getId());
			DriverProfileVo.setMumbaiExperience(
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
		list = reportMapper.getDriverEnquiryReportDownload(searchCriteria);
		List<String> headers = Arrays.asList("Full Name", "Mobile Number", "WhatsApp Number", "Email ID",
				"Type of Enquiry", "State", "City", "Industry Experience", "Number of Years", "TR License",
				"Mumbai Experience", "Refer By", "Daily Commuter/Police Verification", "Reminder Flag", "Reminder Date",
				"Status", "Last Approver Comments", "Created Date", "Created By");
		searchCriteria.setReportName(Tour_Services_Constants.DRIVER_ENQUIRY);
		try {
			fileName = reportsExcelGenerator.generateReport(list, headers, "Driver Enquiry Report", searchCriteria);
		} catch (Exception e) {
			LOGGER.info("GOT ERROR : ", e);
		}
		return fileName;
	}

}
