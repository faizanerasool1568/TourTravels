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
import com.project.tour.travels.TourTravels.domain.QVehicle;
import com.project.tour.travels.TourTravels.domain.Vehicle;
import com.project.tour.travels.TourTravels.dto.CodeAndDescriptionDTO;
import com.project.tour.travels.TourTravels.dto.ErrorConstants;
import com.project.tour.travels.TourTravels.dto.FieldErrorVM;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
import com.project.tour.travels.TourTravels.dto.PageWrapperDTO;
import com.project.tour.travels.TourTravels.dto.SearchCriteria;
import com.project.tour.travels.TourTravels.dto.Tour_Services_Constants;
import com.project.tour.travels.TourTravels.dto.VehicleVo;
import com.project.tour.travels.TourTravels.mapper.ReportMapper;
import com.project.tour.travels.TourTravels.repo.ConfigurationValueRepository;
import com.project.tour.travels.TourTravels.repo.UserLoginProfileRepository;
import com.project.tour.travels.TourTravels.repo.VehicleRepository;
import com.querydsl.core.types.dsl.BooleanExpression;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class VehicleServiceImpl extends AbstractCrudService<VehicleVo, UserLoginProfileRepository> {
	private static final Logger LOGGER = LoggerFactory.getLogger(VehicleServiceImpl.class);

	private @Autowired VehicleRepository vehicleRepository;
	private @Autowired ConfigurationValueRepository configurationValueRepository;
	private @Autowired ReportMapper reportMapper;
	private @Autowired HelperService helperService;
	private @Autowired ReportsExcelGenerator reportsExcelGenerator;

	@Autowired
	public VehicleServiceImpl() {
		super(Tour_Services_Constants.VEHICLE_REGISTRATION, VehicleServiceImpl.class);

	}

	@Override
	public VehicleVo createOrUpdate(VehicleVo vo, boolean isCreate) {
		Vehicle vehicle = null;
		if (isCreate) {
			vehicle = new Vehicle();
		} else {
			vehicle = vehicleRepository.findOne(vo.getId());
		}
		if (isCreate) {
			vehicle.setCreatedDate(LocalDateTime.now());
			vehicle.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
			vehicle.setModifiedDate(LocalDateTime.now());
			vehicle.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
		} else {
			vehicle.setModifiedDate(LocalDateTime.now());
			vehicle.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
		}
		vehicle.setVehicleType(configurationValueRepository.findOne(vo.getVehicleType().getId()));
		vehicle.setMobileNumber(vo.getMobileNumber());
		vehicle.setVehicleNumber(vo.getVehicleNumber().toLowerCase());
		vehicle.setMonth(vo.getMonth().getDescription());
		vehicle.setRegistrationDate(vo.getRegistrationDate());
		vehicle.setNumberofOwners(configurationValueRepository.findOne(vo.getNumberOfOwner().getId()));
		vehicle.setSellerName(vo.getSellerName());
		if (vo.getModelNumber() != null && vo.getModelNumber().getId() != null && vo.getModelNumber().getId() != 0l)
			vehicle.setModelNumber(configurationValueRepository.findOne(vo.getModelNumber().getId()));
		vehicle.setChesisNumber(vo.getChesisNumber());
		vehicle.setVehiclePrice(vo.getVehiclePrice());
		if (vo.getInsuranceProvider() != null && vo.getInsuranceProvider().getId() != null)
			vehicle.setInsuranceProvider(configurationValueRepository.findOne(vo.getInsuranceProvider().getId()));
		vehicle.setYear(vo.getYear().getId());
		vehicle.setBrandType(configurationValueRepository.findOne(vo.getBrandType().getId()));
		vehicle.setOwnership(configurationValueRepository.findOne(vo.getOwnership().getId()));
		if (vo.getPaymentType() != null && vo.getPaymentType().getId() != null)
			vehicle.setPaymentType(configurationValueRepository.findOne(vo.getPaymentType().getId()));
		if (vo.getInsuranceType() != null && vo.getInsuranceType().getId() != null)
			vehicle.setInsuranceType(configurationValueRepository.findOne(vo.getInsuranceType().getId()));
		if (vo.getVehicleRegistrationType() != null && vo.getVehicleRegistrationType().getId() != null)
			vehicle.setVehicleRegistrationType(
					configurationValueRepository.findOne(vo.getVehicleRegistrationType().getId()));
		vehicle.setInsuranceStartDate(vo.getInsuranceStartDate());
		vehicle.setInsuranceEndDate(vo.getInsuranceEndDate());
		vehicle.setPucStartDate(vo.getPucStartDate());
		vehicle.setPucEndDate(vo.getPucEndDate());
		vehicle.setRoadTaxStartDate(vo.getRoadTaxStartDate());
		vehicle.setRoadTaxEndDate(vo.getRoadTaxEndDate());
		vehicle.setPermitStartDate(vo.getPermitStartDate());
		vehicle.setPermitEndDate(vo.getPermitEndDate());
		vehicle.setCngKitStartDate(vo.getCngKitStartDate());
		vehicle.setCngKitEndDate(vo.getCngKitEndDate());
		vehicle.setFitnessStartDate(vo.getFitnessStartDate());
		vehicle.setFitnessEndDate(vo.getFitnessEndDate());
		vehicle.setReminderRequired(vo.getReminder());
		if (vo.getReminder().equals("YES"))
			vehicle.setReminderDate(vo.getReminderDate());
		else {
			vehicle.setReminderDate(null);
			vehicle.setComments(vo.getComments());
		}
		// Documents
		helperService.insertOrUpdateDocuments(vo, vehicle);
		vehicle.setStatus(configurationValueRepository.findByConfigurationType_CodeAndCode("COMMON_STATUS", "ACTIVE"));
		vehicle = vehicleRepository.saveAndFlush(vehicle);
		vo.setId(vehicle.getId());
		return vo;
	}

	@Override
	public void delete(IdentityDTO dto, boolean isDelete) {
		Vehicle vehicle = vehicleRepository.findOne(dto.getId());
		vehicle.setStatus(configurationValueRepository.findByConfigurationType_CodeAndCode("COMMON_STATUS", "INACTIVE"));
		vehicle.setModifiedDate(LocalDateTime.now());
		vehicle.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
		vehicleRepository.saveAndFlush(vehicle);
	}

	@Override
	public VehicleVo mapEntityIntoDTO(Long id, boolean isDelete) {
		VehicleVo vehicleVo = new VehicleVo();
		Vehicle vehicle = vehicleRepository.findOne(id);
		BeanUtils.copyProperties(vehicle, vehicleVo);
		vehicleVo.setVehicleType(new CodeAndDescriptionDTO(vehicle.getVehicleType().getId()));
		vehicleVo.setMonth(new CodeAndDescriptionDTO(vehicle.getMonth()));
		vehicleVo.setYear(new CodeAndDescriptionDTO(vehicle.getYear()));
		vehicleVo.setNumberOfOwner(new CodeAndDescriptionDTO(vehicle.getNumberofOwners().getId()));

		if (vehicle.getInsuranceProvider() != null) {
			vehicleVo.setInsuranceProvider(new CodeAndDescriptionDTO(vehicle.getInsuranceProvider().getId()));
		}
		if (vehicle.getBrandType() != null) {
			vehicleVo.setBrandType(new CodeAndDescriptionDTO(vehicle.getBrandType().getId()));
		}
		if (vehicle.getOwnership() != null) {
			vehicleVo.setOwnership(new CodeAndDescriptionDTO(vehicle.getOwnership().getId()));
		}
		if (vehicle.getPaymentType() != null) {
			vehicleVo.setPaymentType(new CodeAndDescriptionDTO(vehicle.getPaymentType().getId()));
		}
		if (vehicle.getInsuranceType() != null) {
			vehicleVo.setInsuranceType(new CodeAndDescriptionDTO(vehicle.getInsuranceType().getId()));
		}
		if (vehicle.getReminderRequired() != null) {
			vehicleVo.setReminder(vehicle.getReminderRequired());
		}
		if (vehicle.getVehicleRegistrationType() != null) {
			vehicleVo.setVehicleRegistrationType(
					new CodeAndDescriptionDTO(vehicle.getVehicleRegistrationType().getId()));
		}
		if (vehicle.getModelNumber() != null) {
			vehicleVo.setModelNumber(new CodeAndDescriptionDTO(vehicle.getModelNumber().getId()));
		}
		helperService.setDocuments(vehicle, vehicleVo);
		return vehicleVo;
	}

	@Override
	public PageWrapperDTO<VehicleVo> filter(SearchCriteria searchCriteria, Pageable pageable) {
		PageHelper.startPage(pageable.getPageNumber() + 1, pageable.getPageSize());
		List<VehicleVo> usage = reportMapper.getVehicleReport(searchCriteria);
		Page<?> page = (Page<?>) usage;
		org.springframework.data.domain.Page<VehicleVo> pageDto = new PageImpl(page.getResult(), pageable,
				page.getTotal());
		PageWrapperDTO<VehicleVo> pageWrapperDTO = new PageWrapperDTO<VehicleVo>(pageDto);
		return pageWrapperDTO;
	}

	@Override
	public List<FieldErrorVM> isDuplicateRecordExists(VehicleVo Entry) {
		List<FieldErrorVM> errors = new ArrayList<FieldErrorVM>();
		QVehicle qVehicle = QVehicle.vehicle;
		BooleanExpression statusExpr = qVehicle.status.code.in("COMMON_STATUS", "ACTIVE");
		BooleanExpression userIdExpr = qVehicle.vehicleNumber.equalsIgnoreCase(Entry.getVehicleNumber().toLowerCase());
		Long count = vehicleRepository.count(userIdExpr.and(statusExpr));
		if (count > 0) {
			errors.add(new FieldErrorVM(ErrorConstants.DUPLICATE_RECORD, Entry.getClass().getSimpleName(),
					"vehicleNumber", ErrorConstants.DUPLICATE_USER_RECORD));
		}
		return errors;
	}

	@Override
	public String download(SearchCriteria searchCriteria) {
		String fileName = "";
		@SuppressWarnings("rawtypes")
		List list = new ArrayList();
		list = reportMapper.getVehicleReportDownload(searchCriteria);
		List<String> headers = Arrays.asList("Vehicle Manufacturer", "Vehicle Registration Type", "Vehicle Type",
				"Vehicle Number", "Mobile Number", "Model Number", "Chesis Number", "Vehicle Month and Year",
				"Registration Date", "Number of Owners", "Ownership", "Insurance Provider", "Insurance Validity",
				"PUC Validity", "Road Tax Validity", "Fitness Validity", "CNG Kit Validity", "Permit Validity",
				"Reminder Flag", "Reminder Date", "Status", "Last Approver Comments", "Created Date", "Created By");
		searchCriteria.setReportName(Tour_Services_Constants.VEHICLE_REGISTRATION);
		try {
			fileName = reportsExcelGenerator.generateReport(list, headers, "Vehicle Report", searchCriteria);
		} catch (Exception e) {
			LOGGER.info("GOT ERROR : ", e);
		}
		return fileName;
	}

}
