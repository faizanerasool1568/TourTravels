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
import com.project.tour.travels.TourTravels.domain.QUserLoginProfile;
import com.project.tour.travels.TourTravels.domain.UserAccessRight;
import com.project.tour.travels.TourTravels.domain.UserLoginProfile;
import com.project.tour.travels.TourTravels.domain.UserProfileInfo;
import com.project.tour.travels.TourTravels.dto.AdminProfileVo;
import com.project.tour.travels.TourTravels.dto.DropDownDetailVo;
import com.project.tour.travels.TourTravels.dto.DropDownWrapper;
import com.project.tour.travels.TourTravels.dto.ErrorConstants;
import com.project.tour.travels.TourTravels.dto.FieldErrorVM;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
import com.project.tour.travels.TourTravels.dto.MasterDetailVo;
import com.project.tour.travels.TourTravels.dto.PageWrapperDTO;
import com.project.tour.travels.TourTravels.dto.SearchCriteria;
import com.project.tour.travels.TourTravels.dto.Tour_Services_Constants;
import com.project.tour.travels.TourTravels.mapper.ReportMapper;
import com.project.tour.travels.TourTravels.repo.ConfigurationValueRepository;
import com.project.tour.travels.TourTravels.repo.UserAccessRightRepository;
import com.project.tour.travels.TourTravels.repo.UserLoginProfileRepository;
import com.project.tour.travels.TourTravels.repo.UserServiceRepository;
import com.querydsl.core.types.dsl.BooleanExpression;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AdminProfileServiceImpl extends AbstractCrudService<AdminProfileVo, UserLoginProfileRepository> {
	private static final Logger LOGGER = LoggerFactory.getLogger(AdminProfileServiceImpl.class);

	@Autowired
	private UserLoginProfileRepository loginProfileRepository;
	private @Autowired PasswordEncoder passwordEncoder;
	@Autowired
	private ConfigurationValueRepository configurationValueRepository;
	@Autowired
	private UserServiceRepository userAccessRepository;
	@Autowired
	private ReportMapper reportMapper;
	@Autowired
	private UserAccessRightRepository userAccessRightRepository;

	@Autowired
	private ReportsExcelGenerator reportsExcelGenerator;
	@Autowired
	private MasterServiceImpl masterServiceImpl;

	@Autowired
	public AdminProfileServiceImpl() {
		super(Tour_Services_Constants.CREATE_ADMIN_USER, AdminProfileServiceImpl.class);

	}

	@Override
	public PageWrapperDTO<AdminProfileVo> filter(SearchCriteria searchCriteria, Pageable pageable) {
		PageHelper.startPage(pageable.getPageNumber() + 1, pageable.getPageSize());
		List<AdminProfileVo> usage = reportMapper.getAdminProfileReport(searchCriteria);
		Page<?> page = (Page<?>) usage;
		org.springframework.data.domain.Page<AdminProfileVo> pageDto = new PageImpl(page.getResult(), pageable,
				page.getTotal());
		PageWrapperDTO<AdminProfileVo> pageWrapperDTO = new PageWrapperDTO<AdminProfileVo>(pageDto);
		return pageWrapperDTO;
	}

	@Override
	public List<FieldErrorVM> isDuplicateRecordExists(AdminProfileVo Entry) {
		List<FieldErrorVM> errors = new ArrayList<FieldErrorVM>();
		QUserLoginProfile qUserLoginProfile = QUserLoginProfile.userLoginProfile;
		BooleanExpression statusExpr = qUserLoginProfile.status.code.in("COMMON_STATUS", "ACTIVE");
		BooleanExpression userTypeExpr = qUserLoginProfile.userTypeInfo.equalsIgnoreCase("ADMIN");
		BooleanExpression userIdExpr = qUserLoginProfile.userId.equalsIgnoreCase(Entry.getUserId().toLowerCase());
		Long count = loginProfileRepository.count(userIdExpr.and(statusExpr).and(userTypeExpr));
		if (count > 0) {
			errors.add(new FieldErrorVM(ErrorConstants.DUPLICATE_RECORD, Entry.getClass().getSimpleName(), "userId",
					ErrorConstants.DUPLICATE_USER_RECORD));
		}
		return errors;
	}

	@Override
	public AdminProfileVo createOrUpdate(AdminProfileVo vo, boolean isCreate) {
		UserLoginProfile loginProfile = null;
		if (isCreate) {
			loginProfile = new UserLoginProfile();
		} else {
			loginProfile = loginProfileRepository.findOne(vo.getId());
		}
		loginProfile.setUserId(vo.getUserId());
		loginProfile.setFullName(vo.getFullName());
		if (isCreate) {
			loginProfile.setCreatedDate(LocalDateTime.now());
			loginProfile.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
			loginProfile.setModifiedDate(LocalDateTime.now());
			loginProfile.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
			loginProfile.setPassword(passwordEncoder.encode(vo.getNewConfirmPassword()));
		} else {
			loginProfile.setModifiedDate(LocalDateTime.now());
			loginProfile.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());

		}
		UserProfileInfo userProfileInfo = new UserProfileInfo();
		userProfileInfo.setEmail(vo.getEmail());
		userProfileInfo.setMobileNumber(vo.getMobileNumber());
		loginProfile.setUserProfileInfo(userProfileInfo);
		loginProfile
				.setStatus(configurationValueRepository.findByConfigurationTypeCodeAndCode("COMMON_STATUS", "ACTIVE"));
		loginProfile.setUserTypeInfo("ADMIN");
		List<UserAccessRight> rights = new ArrayList<UserAccessRight>();
		if (vo.getServices().size() == 1 && 0l == vo.getServices().get(0)) {
			vo.getServices().clear();
			DropDownWrapper dropDownWrapper = masterServiceImpl.getServicesDetails(new MasterDetailVo("ADMIN"));
			for (DropDownDetailVo detailVo : dropDownWrapper.getDetails()) {
				vo.getServices().add(detailVo.getId());
			}
		}
		for (Long id : vo.getServices()) {
			UserAccessRight right = userAccessRightRepository
					.getUserAccessRightByUserLoginProfileIdAndUserService(loginProfile.getId(), id);
			if (right != null) {
				right.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
				right.setModifiedDate(LocalDateTime.now());
				right.setStatus(
						configurationValueRepository.findByConfigurationTypeCodeAndCode("COMMON_STATUS", "ACTIVE"));
			} else {
				right = new UserAccessRight();
				right.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				right.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
				right.setCreatedDate(LocalDateTime.now());
				right.setModifiedDate(LocalDateTime.now());
				right.setStatus(
						configurationValueRepository.findByConfigurationTypeCodeAndCode("COMMON_STATUS", "ACTIVE"));
				right.setUserService(userAccessRepository.findOne(id));
				right.setUserLoginProfileId(loginProfile);
			}
			rights.add(right);
		}
		loginProfile.getServices().clear();
		loginProfile.getServices().addAll(rights);
		loginProfile = loginProfileRepository.saveAndFlush(loginProfile);
		vo.setId(loginProfile.getId());
		return vo;
	}

	@Override
	public void delete(IdentityDTO dto, boolean isDelete) {
		UserLoginProfile loginProfile = loginProfileRepository.findOne(dto.getId());
		loginProfile.setStatus(
				configurationValueRepository.findByConfigurationTypeCodeAndCode("COMMON_STATUS", "INACTIVE"));
		loginProfile.setModifiedDate(LocalDateTime.now());
		loginProfile.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
		loginProfileRepository.saveAndFlush(loginProfile);
	}

	@Override
	public AdminProfileVo mapEntityIntoDTO(Long id, boolean isDelete) {
		AdminProfileVo adminProfileVo = new AdminProfileVo();
		UserLoginProfile loginProfile = loginProfileRepository.findOne(id);
		BeanUtils.copyProperties(loginProfile, adminProfileVo);
		BeanUtils.copyProperties(loginProfile.getUserProfileInfo(), adminProfileVo);
		adminProfileVo.setId(loginProfile.getId());
		List<UserAccessRight> accessRights = userAccessRightRepository.getUserAccessRightByUserLoginProfileId(id,
				configurationValueRepository.findByConfigurationTypeCodeAndCode("COMMON_STATUS", "ACTIVE").getId());
		for (UserAccessRight accessRight : accessRights)
			adminProfileVo.getServices().add(accessRight.getUserService().getId());
		return adminProfileVo;
	}

	@Override
	public String download(SearchCriteria searchCriteria) {
		String fileName = "";
		@SuppressWarnings("rawtypes")
		List list = new ArrayList();
		list = reportMapper.getAdminReportDownload(searchCriteria);
		List<String> headers = Arrays.asList("User ID", "Full Name", "Mobile Number", "Email ID", "Status",
				"Created Date", "Created By");
		searchCriteria.setReportName(Tour_Services_Constants.CREATE_ADMIN_USER);
		LOGGER.info("GOT test : ");
		try {
			fileName = reportsExcelGenerator.generateReport(list, headers, "Admin User Report", searchCriteria);
		} catch (Exception e) {
			LOGGER.info("GOT ERROR : ", e);
		}
		return fileName;
	}

}
