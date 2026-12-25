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
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.project.tour.travels.TourTravels.config.SecurityUtils;
import com.project.tour.travels.TourTravels.domain.ConfigurationValue;
import com.project.tour.travels.TourTravels.domain.QUserLoginProfile;
import com.project.tour.travels.TourTravels.domain.UserLoginProfile;
import com.project.tour.travels.TourTravels.domain.UserProfileInfo;
import com.project.tour.travels.TourTravels.dto.CodeAndDescriptionDTO;
import com.project.tour.travels.TourTravels.dto.ErrorConstants;
import com.project.tour.travels.TourTravels.dto.FieldErrorVM;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
import com.project.tour.travels.TourTravels.dto.PageWrapperDTO;
import com.project.tour.travels.TourTravels.dto.SearchCriteria;
import com.project.tour.travels.TourTravels.dto.Tour_Services_Constants;
import com.project.tour.travels.TourTravels.dto.TourTravelPartnerProfileVo;
import com.project.tour.travels.TourTravels.mapper.ReportMapper;
import com.project.tour.travels.TourTravels.repo.ConfigurationValueRepository;
import com.project.tour.travels.TourTravels.repo.UserLoginProfileRepository;
import com.querydsl.core.types.dsl.BooleanExpression;

import lombok.AllArgsConstructor;

@Service()
@AllArgsConstructor
public class TourTravelPartnerServiceImpl
		extends AbstractCrudService<TourTravelPartnerProfileVo, UserLoginProfileRepository> {
	private static final Logger LOGGER = LoggerFactory.getLogger(TourTravelPartnerServiceImpl.class);

	@Autowired
	private UserLoginProfileRepository loginProfileRepository;
	private @Autowired PasswordEncoder passwordEncoder;
	@Autowired
	private ConfigurationValueRepository configurationValueRepository;
	@Autowired
	private ReportMapper reportMapper;
	@Autowired
	private HelperService helperService;

	@Autowired
	private ReportsExcelGenerator reportsExcelGenerator;

	@Autowired
	public TourTravelPartnerServiceImpl() {
		super(Tour_Services_Constants.CREATE_TOUR_PARTNER_USER, TourTravelPartnerServiceImpl.class);

	}

	@Override
	public PageWrapperDTO<TourTravelPartnerProfileVo> filter(SearchCriteria searchCriteria, Pageable pageable) {
		PageHelper.startPage(pageable.getPageNumber() + 1, pageable.getPageSize());
		List<TourTravelPartnerProfileVo> usage = reportMapper.getTourPartnerReport(searchCriteria);
		Page<?> page = (Page<?>) usage;
		org.springframework.data.domain.Page<TourTravelPartnerProfileVo> pageDto = new PageImpl(page.getResult(),
				pageable, page.getTotal());
		PageWrapperDTO<TourTravelPartnerProfileVo> pageWrapperDTO = new PageWrapperDTO<TourTravelPartnerProfileVo>(
				pageDto);
		return pageWrapperDTO;
	}

	@Override
	public List<FieldErrorVM> isDuplicateRecordExists(TourTravelPartnerProfileVo Entry) {
		List<FieldErrorVM> errors = new ArrayList<FieldErrorVM>();
		QUserLoginProfile qUserLoginProfile = QUserLoginProfile.userLoginProfile;
		BooleanExpression statusExpr = qUserLoginProfile.status.code.in("COMMON_STATUS", "ACTIVE");
		BooleanExpression userTypeExpr = qUserLoginProfile.userTypeInfo.equalsIgnoreCase("TOUR_PARTNER");
		BooleanExpression userIdExpr = qUserLoginProfile.userId.equalsIgnoreCase(Entry.getEmail().toLowerCase());
		Long count = loginProfileRepository.count(userIdExpr.and(statusExpr).and(userTypeExpr));
		if (count > 0) {
			errors.add(new FieldErrorVM(ErrorConstants.DUPLICATE_RECORD, Entry.getClass().getSimpleName(), "email",
					ErrorConstants.DUPLICATE_USER_RECORD));
		}
		return errors;
	}

	@Override
	public TourTravelPartnerProfileVo createOrUpdate(TourTravelPartnerProfileVo vo, boolean isCreate) {
		UserLoginProfile loginProfile = null;
		if (isCreate) {
			loginProfile = new UserLoginProfile();
		} else {
			loginProfile = loginProfileRepository.findOne(vo.getId());
		}
		loginProfile.setFullName(vo.getFirstName());
		loginProfile.setLastName(vo.getLastName());
		loginProfile.setUserId(vo.getEmail());
		if (isCreate) {
			loginProfile.setCreatedDate(LocalDateTime.now());
			loginProfile.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
			loginProfile.setModifiedDate(LocalDateTime.now());
			loginProfile.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
			loginProfile.setPassword(passwordEncoder.encode(vo.getMobileNumber()));
		} else {
			loginProfile.setModifiedDate(LocalDateTime.now());
			loginProfile.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
		}
		UserProfileInfo userProfileInfo = new UserProfileInfo();
		// Personal Info
		userProfileInfo.setEmail(vo.getEmail());
		userProfileInfo.setMobileNumber(vo.getMobileNumber());
		userProfileInfo.setWhatsAppNumber(vo.getMobileNumber());
		userProfileInfo.setGenderId(configurationValueRepository.findOne(vo.getGender().getId()));
		userProfileInfo.setExperinceId(configurationValueRepository.findByConfigurationType_CodeAndCode("EXPERIENCE",
				vo.getExperience().getCode()));
		if (vo.getReferredBy() != null && vo.getReferredBy().getId() != null)
			loginProfile.setReferById(configurationValueRepository.findOne(vo.getReferredBy().getId()));
		// Personal Address
		userProfileInfo.setRoomNumber(vo.getRoomNumber());
		userProfileInfo.setPinCode(vo.getPinCode());
		userProfileInfo.setNagar(vo.getNagar());
		userProfileInfo.setStreet(vo.getStreet());
		userProfileInfo.setNearBy(vo.getNearBy());
		// Permanent Address
		userProfileInfo.setPermanentRoomNumber(vo.getPermanentRoomNumber());
		userProfileInfo.setPermanentPinCode(vo.getPermanentPinCode());
		userProfileInfo.setPermanentNagar(vo.getPermanentNagar());
		userProfileInfo.setPermanentStreet(vo.getPermanentStreet());
		userProfileInfo.setPermanentNearBy(vo.getPermanentNearBy());

		// Company Information
		userProfileInfo.setCompanyName(vo.getCompanyName());

		// Company Address
		userProfileInfo.setShopNumber(vo.getShopNumber());
		userProfileInfo.setCompanyPinCode(vo.getCompanyPinCode());
		userProfileInfo.setCompanyNagar(vo.getCompanyNagar());
		userProfileInfo.setCompanyStreet(vo.getCompanyStreet());
		userProfileInfo.setCompanyNearBy(vo.getCompanyNearBy());
		userProfileInfo.setGstNumber(vo.getGstNumber());
		userProfileInfo.setReminderRequired(vo.getReminder());
		if (vo.getReminder().equals("YES"))
			userProfileInfo.setReminderDate(vo.getReminderDate());
		else {
			userProfileInfo.setReminderDate(null);
			loginProfile.setComments(vo.getComments());
		}
		// Documents
		helperService.insertOrUpdateDocuments(vo, userProfileInfo);
		loginProfile.setUserProfileInfo(userProfileInfo);
		loginProfile
				.setStatus(configurationValueRepository.findByConfigurationType_CodeAndCode("COMMON_STATUS", "ACTIVE"));
		loginProfile.setUserTypeInfo("TOUR_PARTNER");
		loginProfile = loginProfileRepository.saveAndFlush(loginProfile);
		vo.setId(loginProfile.getId());
		return vo;
	}

	@Override
	public void delete(IdentityDTO dto, boolean isDelete) {
		UserLoginProfile loginProfile = loginProfileRepository.findOne(dto.getId());
		loginProfile.setStatus(
				configurationValueRepository.findByConfigurationType_CodeAndCode("COMMON_STATUS", "INACTIVE"));
		loginProfile.setModifiedDate(LocalDateTime.now());
		loginProfile.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
		loginProfileRepository.saveAndFlush(loginProfile);
	}

	@Override
	public TourTravelPartnerProfileVo mapEntityIntoDTO(Long id, boolean isDelete) {
		TourTravelPartnerProfileVo DriverProfileVo = new TourTravelPartnerProfileVo();
		UserLoginProfile loginProfile = loginProfileRepository.findOne(id);
		BeanUtils.copyProperties(loginProfile, DriverProfileVo);
		BeanUtils.copyProperties(loginProfile.getUserProfileInfo(), DriverProfileVo);
		DriverProfileVo.setId(loginProfile.getId());
		DriverProfileVo.setFirstName(loginProfile.getFullName());
		DriverProfileVo.setGender(new CodeAndDescriptionDTO(loginProfile.getUserProfileInfo().getGenderId().getId()));
		if (loginProfile.getReferById() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getReferById().getId());
			DriverProfileVo.setReferredBy(new CodeAndDescriptionDTO(loginProfile.getReferById().getId(),
					value.getCode(), value.getDescription()));
		}
		if (loginProfile.getUserProfileInfo().getExperinceId() != null) {
			ConfigurationValue value = configurationValueRepository
					.findOne(loginProfile.getUserProfileInfo().getExperinceId().getId());
			DriverProfileVo
					.setExperience(new CodeAndDescriptionDTO(loginProfile.getUserProfileInfo().getExperinceId().getId(),
							value.getCode(), value.getDescription()));
		}
		if (loginProfile.getUserProfileInfo().getReminderRequired() != null) {
			DriverProfileVo.setReminder(loginProfile.getUserProfileInfo().getReminderRequired());
		}
		helperService.setDocuments(loginProfile.getUserProfileInfo(), DriverProfileVo);
		return DriverProfileVo;
	}

	@Override
	public String download(SearchCriteria searchCriteria) {
		String fileName = "";
		@SuppressWarnings("rawtypes")
		List list = new ArrayList();
		list = reportMapper.getTourPartnerReportDownload(searchCriteria);
		List<String> headers = Arrays.asList("Email ID", "Full Name", "Mobile Number", "WhatsApp Number", "Experience",
				"Refer By", "Reminder Flag", "Reminder Date", "Status", "Last Approver Comments", "Created Date",
				"Created By");
		searchCriteria.setReportName(Tour_Services_Constants.CREATE_TOUR_PARTNER_USER);
		try {
			fileName = reportsExcelGenerator.generateReport(list, headers, "Tour Partner User Report", searchCriteria);
		} catch (Exception e) {
			LOGGER.info("GOT ERROR : ", e);
		}
		return fileName;
	}

}
