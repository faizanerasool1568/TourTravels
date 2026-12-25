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
import com.project.tour.travels.TourTravels.domain.BusinessPartnerEnquiry;
import com.project.tour.travels.TourTravels.domain.ConfigurationValue;
import com.project.tour.travels.TourTravels.dto.BusinessPartnerEnquiryVo;
import com.project.tour.travels.TourTravels.dto.CodeAndDescriptionDTO;
import com.project.tour.travels.TourTravels.dto.FieldErrorVM;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
import com.project.tour.travels.TourTravels.dto.PageWrapperDTO;
import com.project.tour.travels.TourTravels.dto.SearchCriteria;
import com.project.tour.travels.TourTravels.dto.Tour_Services_Constants;
import com.project.tour.travels.TourTravels.mapper.ReportMapper;
import com.project.tour.travels.TourTravels.repo.BusinessPartnerEnquiryRepository;
import com.project.tour.travels.TourTravels.repo.ConfigurationValueRepository;
import com.project.tour.travels.TourTravels.repo.UserLoginProfileRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class BusinessPartnerEnquiryServiceImpl
		extends AbstractCrudService<BusinessPartnerEnquiryVo, UserLoginProfileRepository> {
	private static final Logger LOGGER = LoggerFactory.getLogger(BusinessPartnerEnquiryServiceImpl.class);

	private @Autowired ConfigurationValueRepository configurationValueRepository;
	private @Autowired ReportMapper reportMapper;
	private @Autowired ReportsExcelGenerator reportsExcelGenerator;
	private @Autowired BusinessPartnerEnquiryRepository repo;

	@Autowired
	public BusinessPartnerEnquiryServiceImpl() {
		super(Tour_Services_Constants.BUSINESS_PARTNER_ENQUIRY, BusinessPartnerEnquiryServiceImpl.class);

	}

	@Override
	public PageWrapperDTO<BusinessPartnerEnquiryVo> filter(SearchCriteria searchCriteria, Pageable pageable) {
		PageHelper.startPage(pageable.getPageNumber() + 1, pageable.getPageSize());
		List<BusinessPartnerEnquiryVo> usage = reportMapper.getBusinessPartnerEnquiryReport(searchCriteria);
		Page<?> page = (Page<?>) usage;
		org.springframework.data.domain.Page<BusinessPartnerEnquiryVo> pageDto = new PageImpl(page.getResult(),
				pageable, page.getTotal());
		PageWrapperDTO<BusinessPartnerEnquiryVo> pageWrapperDTO = new PageWrapperDTO<BusinessPartnerEnquiryVo>(pageDto);
		return pageWrapperDTO;
	}

	@Override
	public List<FieldErrorVM> isDuplicateRecordExists(BusinessPartnerEnquiryVo Entry) {
		return null;
	}

	@Override
	public BusinessPartnerEnquiryVo createOrUpdate(BusinessPartnerEnquiryVo vo, boolean isCreate) {
		BusinessPartnerEnquiry entity = null;
		if (isCreate) {
			entity = new BusinessPartnerEnquiry();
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
		entity.setEnquiryType(configurationValueRepository.findOne(vo.getTypeOfEnquiry().getId()));

		if (vo.getNumberOfYears() != null && vo.getNumberOfYears().getId() != null)
			entity.setNumberOfYears(configurationValueRepository.findOne(vo.getNumberOfYears().getId()));
		if (vo.getDailyCommuter() != null && vo.getDailyCommuter().getId() != null)
			entity.setDailyCommuterId(configurationValueRepository.findOne(vo.getDailyCommuter().getId()));

		entity.setStatus(configurationValueRepository.findByConfigurationType_CodeAndCode("ENQUIRY_STATUS", "ACTIVE"));
		entity = repo.saveAndFlush(entity);
		vo.setId(entity.getId());
		return vo;
	}

	@Override
	public void delete(IdentityDTO dto, boolean isDelete) {
		BusinessPartnerEnquiry loginProfile = repo.findOne(dto.getId());
		loginProfile.setStatus(
				configurationValueRepository.findByConfigurationType_CodeAndCode("ENQUIRY_STATUS", "COMPLETED"));
		loginProfile.setModifiedDate(LocalDateTime.now());
		loginProfile.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
		repo.saveAndFlush(loginProfile);
	}

	@Override
	public BusinessPartnerEnquiryVo mapEntityIntoDTO(Long id, boolean isDelete) {
		BusinessPartnerEnquiryVo DriverProfileVo = new BusinessPartnerEnquiryVo();
		BusinessPartnerEnquiry loginProfile = repo.findOne(id);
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
		if (loginProfile.getState() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getState().getId());
			DriverProfileVo.setState(new CodeAndDescriptionDTO(value.getId(), value.getCode(), value.getDescription()));
		}

		if (loginProfile.getNumberOfYears() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getNumberOfYears().getId());
			DriverProfileVo.setNumberOfYears(
					new CodeAndDescriptionDTO(value.getId(), value.getCode(), value.getDescription()));
		}
		if (loginProfile.getIndustryExperience() != null) {
			ConfigurationValue value = configurationValueRepository
					.findOne(loginProfile.getIndustryExperience().getId());
			DriverProfileVo.setIndustyExperience(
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
		list = reportMapper.getBusinessPartnerEnquiryReportDownload(searchCriteria);
		List<String> headers = Arrays.asList("Full Name", "Mobile Number", "WhatsApp Number", "Email ID",
				"Type of Enquiry", "State", "City", "Industry Experience", "Number of Years", "Refer By",
				"Daily Commuter", "Reminder Flag", "Reminder Date", "Status", "Last Approver Comments", "Created Date",
				"Created By");
		searchCriteria.setReportName(Tour_Services_Constants.BUSINESS_PARTNER_ENQUIRY);
		try {
			fileName = reportsExcelGenerator.generateReport(list, headers, "Business Partner Enquiry Report",
					searchCriteria);
		} catch (Exception e) {
			LOGGER.info("GOT ERROR : ", e);
		}
		return fileName;
	}

}
