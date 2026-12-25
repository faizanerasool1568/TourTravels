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
import com.project.tour.travels.TourTravels.domain.HajjUmrahPackageEnquiry;
import com.project.tour.travels.TourTravels.dto.CodeAndDescriptionDTO;
import com.project.tour.travels.TourTravels.dto.FieldErrorVM;
import com.project.tour.travels.TourTravels.dto.HajjUmrahPackageEnquiryVo;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
import com.project.tour.travels.TourTravels.dto.PageWrapperDTO;
import com.project.tour.travels.TourTravels.dto.SearchCriteria;
import com.project.tour.travels.TourTravels.dto.Tour_Services_Constants;
import com.project.tour.travels.TourTravels.mapper.ReportMapper;
import com.project.tour.travels.TourTravels.repo.ConfigurationValueRepository;
import com.project.tour.travels.TourTravels.repo.HajjUmrahPackageEnquiryRepository;
import com.project.tour.travels.TourTravels.repo.UserLoginProfileRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class HajjUmrahPackageEnquiryServiceImpl
		extends AbstractCrudService<HajjUmrahPackageEnquiryVo, UserLoginProfileRepository> {
	private static final Logger LOGGER = LoggerFactory.getLogger(HajjUmrahPackageEnquiryServiceImpl.class);

	private @Autowired ConfigurationValueRepository configurationValueRepository;
	private @Autowired ReportMapper reportMapper;
	private @Autowired ReportsExcelGenerator reportsExcelGenerator;
	private @Autowired HajjUmrahPackageEnquiryRepository repo;

	@Autowired
	public HajjUmrahPackageEnquiryServiceImpl() {
		super(Tour_Services_Constants.HAJJ_UMRAH_PACKAGE_ENQUIRY, HajjUmrahPackageEnquiryServiceImpl.class);

	}

	@Override
	public PageWrapperDTO<HajjUmrahPackageEnquiryVo> filter(SearchCriteria searchCriteria, Pageable pageable) {
		PageHelper.startPage(pageable.getPageNumber() + 1, pageable.getPageSize());
		List<HajjUmrahPackageEnquiryVo> usage = reportMapper.getHajjUmrahPacakgeEnquiryReport(searchCriteria);
		Page<?> page = (Page<?>) usage;
		org.springframework.data.domain.Page<HajjUmrahPackageEnquiryVo> pageDto = new PageImpl(page.getResult(),
				pageable, page.getTotal());
		PageWrapperDTO<HajjUmrahPackageEnquiryVo> pageWrapperDTO = new PageWrapperDTO<HajjUmrahPackageEnquiryVo>(
				pageDto);
		return pageWrapperDTO;
	}

	@Override
	public List<FieldErrorVM> isDuplicateRecordExists(HajjUmrahPackageEnquiryVo Entry) {
		return null;
	}

	@Override
	public HajjUmrahPackageEnquiryVo createOrUpdate(HajjUmrahPackageEnquiryVo vo, boolean isCreate) {
		HajjUmrahPackageEnquiry entity = null;
		if (isCreate) {
			entity = new HajjUmrahPackageEnquiry();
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
		entity.setPackageType(configurationValueRepository.findOne(vo.getPackageType().getId()));

		if (vo.getReferredBy() != null && vo.getReferredBy().getId() != null)
			entity.setReferBy(configurationValueRepository.findOne(vo.getReferredBy().getId()));
		// Outstation Detail
		entity.setFromDate(vo.getFromDate());
		entity.setToDate(vo.getToDate());
		entity.setFromTime(vo.getFromTime());
		entity.setToTime(vo.getToTime());
		entity.setCity(vo.getCity());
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
		if (vo.getSpecialAssistance() != null && vo.getSpecialAssistance().getId() != null)
			entity.setSpecialAssistance(configurationValueRepository.findOne(vo.getSpecialAssistance().getId()));
		if (vo.getDailyCommuter() != null && vo.getDailyCommuter().getId() != null)
			entity.setDailyCommuter(configurationValueRepository.findOne(vo.getDailyCommuter().getId()));
		if (vo.getPassportStatus() != null && vo.getPassportStatus().getId() != null)
			entity.setPassportStatus(configurationValueRepository.findOne(vo.getPassportStatus().getId()));

		entity.setStatus(configurationValueRepository.findByConfigurationType_CodeAndCode("ENQUIRY_STATUS", "ACTIVE"));
		entity = repo.saveAndFlush(entity);
		vo.setId(entity.getId());
		return vo;
	}

	@Override
	public void delete(IdentityDTO dto, boolean isDelete) {
		HajjUmrahPackageEnquiry loginProfile = repo.findOne(dto.getId());
		loginProfile.setStatus(
				configurationValueRepository.findByConfigurationType_CodeAndCode("ENQUIRY_STATUS", "COMPLETED"));
		loginProfile.setModifiedDate(LocalDateTime.now());
		loginProfile.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
		repo.saveAndFlush(loginProfile);
	}

	@Override
	public HajjUmrahPackageEnquiryVo mapEntityIntoDTO(Long id, boolean isDelete) {
		HajjUmrahPackageEnquiryVo DriverProfileVo = new HajjUmrahPackageEnquiryVo();
		HajjUmrahPackageEnquiry loginProfile = repo.findOne(id);
		BeanUtils.copyProperties(loginProfile, DriverProfileVo);
		DriverProfileVo.setId(loginProfile.getId());
		DriverProfileVo.setGender(new CodeAndDescriptionDTO(loginProfile.getGenderId().getId()));
		if (loginProfile.getDailyCommuter() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getDailyCommuter().getId());
			DriverProfileVo.setDailyCommuter(new CodeAndDescriptionDTO(loginProfile.getDailyCommuter().getId(),
					value.getCode(), value.getDescription()));
		}
		if (loginProfile.getReferBy() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getReferBy().getId());
			DriverProfileVo.setReferredBy(new CodeAndDescriptionDTO(loginProfile.getReferBy().getId(), value.getCode(),
					value.getDescription()));
		}
		if (loginProfile.getNumberOfPax() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getNumberOfPax().getId());
			DriverProfileVo
					.setNumberOfPax(new CodeAndDescriptionDTO(value.getId(), value.getCode(), value.getDescription()));
		}

		if (loginProfile.getState() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getState().getId());
			DriverProfileVo.setState(new CodeAndDescriptionDTO(value.getId(), value.getCode(), value.getDescription()));
		}
		if (loginProfile.getPackageType() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getPackageType().getId());
			DriverProfileVo
					.setPackageType(new CodeAndDescriptionDTO(value.getId(), value.getCode(), value.getDescription()));
		}
		if (loginProfile.getSpecialAssistance() != null) {
			ConfigurationValue value = configurationValueRepository
					.findOne(loginProfile.getSpecialAssistance().getId());
			DriverProfileVo.setSpecialAssistance(
					new CodeAndDescriptionDTO(value.getId(), value.getCode(), value.getDescription()));
		}
		if (loginProfile.getPassportStatus() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getPassportStatus().getId());
			DriverProfileVo.setPassportStatus(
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
		list = reportMapper.getHajjUmrahPackageEnquiryReportDownload(searchCriteria);
		List<String> headers = Arrays.asList("Full Name", "Mobile Number", "WhatsApp Number", "Email ID",
				"Type of Enquiry", "From Date and Time", "To Date and Time", "State", "City", "Package Type",
				"Special Assistance", "Passport Status", "Refer By", "Daily Commuter", "Reminder Flag", "Reminder Date",
				"Status", "Last Approver Comments", "Created Date", "Created By");
		searchCriteria.setReportName(Tour_Services_Constants.HAJJ_UMRAH_PACKAGE_ENQUIRY);
		try {
			fileName = reportsExcelGenerator.generateReport(list, headers, "Hajj & Umrah Enquiry Report",
					searchCriteria);
		} catch (Exception e) {
			LOGGER.info("GOT ERROR : ", e);
		}
		return fileName;
	}

}
