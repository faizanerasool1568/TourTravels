package com.project.tour.travels.TourTravels.service;

import java.time.LocalDateTime;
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
import com.project.tour.travels.TourTravels.domain.ConfigurationValue;
import com.project.tour.travels.TourTravels.domain.UserLoginProfile;
import com.project.tour.travels.TourTravels.domain.UserProfileInfo;
import com.project.tour.travels.TourTravels.dto.BusinessException;
import com.project.tour.travels.TourTravels.dto.CodeAndDescriptionDTO;
import com.project.tour.travels.TourTravels.dto.CustomerProfileVo;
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
public class CustomerProfileServiceImpl extends AbstractCrudService<CustomerProfileVo, UserLoginProfileRepository> {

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
	public CustomerProfileServiceImpl() {
		super("CREATE_CUSTOMER_USER", CustomerProfileServiceImpl.class);

	}

	@Override
	public PageWrapperDTO<CustomerProfileVo> filter(SearchCriteria searchCriteria, Pageable pageable) {
		PageHelper.startPage(pageable.getPageNumber() + 1, pageable.getPageSize());
		List<CustomerProfileVo> usage = reportMapper.getCustomerProfileReport(searchCriteria);
		Page<?> page = (Page<?>) usage;
		org.springframework.data.domain.Page<CustomerProfileVo> pageDto = new PageImpl(page.getResult(), pageable,
				page.getTotal());
		PageWrapperDTO<CustomerProfileVo> pageWrapperDTO = new PageWrapperDTO<CustomerProfileVo>(pageDto);
		return pageWrapperDTO;
	}

	@Override
	public void validate(CustomerProfileVo entry, boolean isCreate) throws BusinessException {
		// TODO Auto-generated method stub

	}

	@Override
	public List<FieldErrorVM> isDuplicateRecordExists(CustomerProfileVo Entry) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public CustomerProfileVo mapEntitiesInToWrapperDTO(SearchCriteria searchCriteria) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public CustomerProfileVo createOrUpdate(CustomerProfileVo vo, boolean isCreate) {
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
			if (vo.getReferredBy() != null)
				loginProfile.setReferById(configurationValueRepository.findOne(vo.getReferredBy().getId()));
		} else {
			loginProfile.setModifiedDate(LocalDateTime.now());
			loginProfile.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
		}
		UserProfileInfo userProfileInfo = new UserProfileInfo();
		userProfileInfo.setEmailAddress(vo.getEmail());
		userProfileInfo.setMobileNumber(vo.getMobileNumber());
		userProfileInfo.setWhatsappNumber(vo.getMobileNumber());
		userProfileInfo.setRoomNumber(vo.getRoomNumber());
		userProfileInfo.setPinCode(vo.getPinCode());
		userProfileInfo.setNagar(vo.getNagar());
		userProfileInfo.setStreet(vo.getStreet());
		userProfileInfo.setNearBy(vo.getNearBy());
		userProfileInfo.setGenderId(configurationValueRepository.findOne(vo.getGender().getId()));
		helperService.insertOrUpdateDocuments(vo, userProfileInfo);
		loginProfile.setUserProfileInfo(userProfileInfo);
		loginProfile
				.setStatus(configurationValueRepository.findByConfigurationTypeCodeAndCode("COMMON_STATUS", "ACTIVE"));
		loginProfile.setUserTypeInfo("CUSTOMER");
		if (vo.getDailyCommuter() != null)
			loginProfile.setDailyCommuterId(configurationValueRepository.findOne(vo.getDailyCommuter().getId()));
		loginProfile.setComments(vo.getComments());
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
	public CustomerProfileVo mapEntityIntoDTO(Long id, boolean isDelete) {
		CustomerProfileVo CustomerProfileVo = new CustomerProfileVo();
		UserLoginProfile loginProfile = loginProfileRepository.findOne(id);
		BeanUtils.copyProperties(loginProfile, CustomerProfileVo);
		CustomerProfileVo.setMobileNumber(loginProfile.getUserProfileInfo().getMobileNumber());
		CustomerProfileVo.setEmail(loginProfile.getUserProfileInfo().getEmailAddress());
		CustomerProfileVo.setFirstName(loginProfile.getFullName());
		CustomerProfileVo.setLastName(loginProfile.getLastName());
		CustomerProfileVo.setWhatsAppNumber(loginProfile.getUserProfileInfo().getWhatsappNumber());
		CustomerProfileVo.setGender(new CodeAndDescriptionDTO(loginProfile.getUserProfileInfo().getGenderId().getId()));
		CustomerProfileVo.setRoomNumber(loginProfile.getUserProfileInfo().getRoomNumber());
		CustomerProfileVo.setNagar(loginProfile.getUserProfileInfo().getNagar());
		CustomerProfileVo.setPinCode(loginProfile.getUserProfileInfo().getPinCode());
		CustomerProfileVo.setStreet(loginProfile.getUserProfileInfo().getStreet());
		CustomerProfileVo.setNearBy(loginProfile.getUserProfileInfo().getNearBy());
		if (loginProfile.getDailyCommuterId() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getDailyCommuterId().getId());
			CustomerProfileVo.setDailyCommuter(new CodeAndDescriptionDTO(loginProfile.getDailyCommuterId().getId(),
					value.getCode(), value.getDescription()));
		}
		if (loginProfile.getReferById() != null) {
			ConfigurationValue value = configurationValueRepository.findOne(loginProfile.getReferById().getId());
			CustomerProfileVo.setReferredBy(new CodeAndDescriptionDTO(loginProfile.getReferById().getId(),
					value.getCode(), value.getDescription()));
		}

		return CustomerProfileVo;
	}

	@Override
	public String download(SearchCriteria searchCriteria) {
		List<CustomerProfileVo> reports = reportMapper.getCustomerProfileReport(searchCriteria);
		return null;
	}

}
