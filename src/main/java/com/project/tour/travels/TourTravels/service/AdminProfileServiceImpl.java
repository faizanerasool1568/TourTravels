package com.project.tour.travels.TourTravels.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.project.tour.travels.TourTravels.config.SecurityUtils;
import com.project.tour.travels.TourTravels.domain.UserAccessRight;
import com.project.tour.travels.TourTravels.domain.UserLoginProfile;
import com.project.tour.travels.TourTravels.domain.UserProfileInfo;
import com.project.tour.travels.TourTravels.dto.AdminProfileVo;
import com.project.tour.travels.TourTravels.dto.BusinessException;
import com.project.tour.travels.TourTravels.dto.FieldErrorVM;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
import com.project.tour.travels.TourTravels.dto.PageWrapperDTO;
import com.project.tour.travels.TourTravels.dto.SearchCriteria;
import com.project.tour.travels.TourTravels.mapper.ReportMapper;
import com.project.tour.travels.TourTravels.repo.ConfigurationValueRepository;
import com.project.tour.travels.TourTravels.repo.UserAccessRightRepository;
import com.project.tour.travels.TourTravels.repo.UserLoginProfileRepository;
import com.project.tour.travels.TourTravels.repo.UserServiceRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AdminProfileServiceImpl extends AbstractCrudService<AdminProfileVo, UserLoginProfileRepository> {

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
	private HelperService helperService;

	@Autowired
	public AdminProfileServiceImpl() {
		super("CREATE_ADMIN_USER", AdminProfileServiceImpl.class);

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
	public void validate(AdminProfileVo entry, boolean isCreate) throws BusinessException {
		// TODO Auto-generated method stub

	}

	@Override
	public List<FieldErrorVM> isDuplicateRecordExists(AdminProfileVo Entry) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public AdminProfileVo mapEntitiesInToWrapperDTO(SearchCriteria searchCriteria) {
		// TODO Auto-generated method stub
		return null;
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
		userProfileInfo.setEmailAddress(vo.getEmail());
		userProfileInfo.setMobileNumber(vo.getMobileNumber());
		userProfileInfo.setValidityStartDate(vo.getEffectiveFromDate());
		if (vo.getEffectiveToDate() != null)
			userProfileInfo.setValidityEndDate(vo.getEffectiveToDate());
		helperService.insertOrUpdateDocuments(vo, userProfileInfo);
		loginProfile.setUserProfileInfo(userProfileInfo);
		loginProfile
				.setStatus(configurationValueRepository.findByConfigurationTypeCodeAndCode("COMMON_STATUS", "ACTIVE"));
		loginProfile.setUserTypeInfo("ADMIN");
		List<UserAccessRight> rights = new ArrayList<UserAccessRight>();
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
		adminProfileVo.setMobileNumber(loginProfile.getUserProfileInfo().getMobileNumber());
		adminProfileVo.setEmail(loginProfile.getUserProfileInfo().getEmailAddress());
		adminProfileVo.setEffectiveFromDate(loginProfile.getUserProfileInfo().getValidityStartDate());
		adminProfileVo.setEffectiveToDate(loginProfile.getUserProfileInfo().getValidityEndDate());
		List<UserAccessRight> accessRights = userAccessRightRepository.getUserAccessRightByUserLoginProfileId(id,
				configurationValueRepository.findByConfigurationTypeCodeAndCode("COMMON_STATUS", "ACTIVE").getId());
		for (UserAccessRight accessRight : accessRights)
			adminProfileVo.getServices().add(accessRight.getUserService().getId());
		return adminProfileVo;
	}

	@Override
	public String download(SearchCriteria searchCriteria) {
		List<AdminProfileVo> reports = reportMapper.getAdminProfileReport(searchCriteria);
		return null;
	}

}
