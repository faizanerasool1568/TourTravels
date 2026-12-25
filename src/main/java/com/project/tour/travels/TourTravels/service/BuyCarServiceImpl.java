package com.project.tour.travels.TourTravels.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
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
import com.project.tour.travels.TourTravels.config.WebAppProperties;
import com.project.tour.travels.TourTravels.domain.BuySellCar;
import com.project.tour.travels.TourTravels.domain.DocumentDetail;
import com.project.tour.travels.TourTravels.domain.QBuySellCar;
import com.project.tour.travels.TourTravels.dto.CodeAndDescriptionDTO;
import com.project.tour.travels.TourTravels.dto.ErrorConstants;
import com.project.tour.travels.TourTravels.dto.FieldErrorVM;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
import com.project.tour.travels.TourTravels.dto.PageWrapperDTO;
import com.project.tour.travels.TourTravels.dto.SearchCriteria;
import com.project.tour.travels.TourTravels.dto.Tour_Services_Constants;
import com.project.tour.travels.TourTravels.dto.UsedCarVo;
import com.project.tour.travels.TourTravels.mapper.ReportMapper;
import com.project.tour.travels.TourTravels.repo.BuySellCarRepository;
import com.project.tour.travels.TourTravels.repo.ConfigurationValueRepository;
import com.project.tour.travels.TourTravels.repo.DocumentDetailRepository;
import com.project.tour.travels.TourTravels.repo.UserLoginProfileRepository;
import com.querydsl.core.types.dsl.BooleanExpression;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class BuyCarServiceImpl extends AbstractCrudService<UsedCarVo, UserLoginProfileRepository> {
	private static final Logger LOGGER = LoggerFactory.getLogger(BuyCarServiceImpl.class);

	private @Autowired BuySellCarRepository repository;
	private @Autowired ConfigurationValueRepository configurationValueRepository;
	private @Autowired ReportMapper reportMapper;
	private @Autowired HelperService helperService;
	private @Autowired ReportsExcelGenerator reportsExcelGenerator;
	private @Autowired WebAppProperties props;
	@Autowired
	private DocumentDetailRepository DocumentDetailRepo;

	@Autowired
	public BuyCarServiceImpl() {
		super(Tour_Services_Constants.BUY_USED_CAR, BuyCarServiceImpl.class);
	}

	@Override
	public UsedCarVo createOrUpdate(UsedCarVo vo, boolean isCreate) {
		BuySellCar vehicle = null;
		if (isCreate) {
			vehicle = new BuySellCar();
		} else {
			vehicle = repository.findOne(vo.getId());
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
		vehicle.setRegisterType("BUY_CAR");
		vehicle.setVehicleType(configurationValueRepository.findOne(vo.getVehicleType().getId()));
		vehicle.setVehicleManufacturer(configurationValueRepository.findOne(vo.getVehicleManufacturer().getId()));
		vehicle.setBodyType(configurationValueRepository.findOne(vo.getBodyType().getId()));
		vehicle.setOwnership(configurationValueRepository.findOne(vo.getOwnership().getId()));
		vehicle.setSeats(configurationValueRepository.findOne(vo.getSeats().getId()));
		vehicle.setVehicleName(configurationValueRepository.findOne(vo.getVehicleName().getId()));
		vehicle.setVehicleNumber(vo.getVehicleNumber().toLowerCase());
		vehicle.setChesisNumber(vo.getChesisNumber());
		vehicle.setColor(vo.getColor());
		vehicle.setModelNumber(vo.getModelNumber());
		vehicle.setMonthYearOfManufacture(vo.getMonthYearOfManufacture());
		vehicle.setFuelType(configurationValueRepository.findOne(vo.getFuelType().getId()));
		vehicle.setTransmission(vo.getTransmission());
		vehicle.setRegistrationDate(vo.getRegistrationDate());
		vehicle.setRegistrationNumber(vo.getRegistrationNumber());
		vehicle.setRegistrationType(configurationValueRepository.findOne(vo.getRegistrationType().getId()));
		vehicle.setKmDriven(vo.getKmDriven());
		vehicle.setRtoLocation(vo.getRtoLocation());
		vehicle.setPartnerName(vo.getPartnerName());
		vehicle.setCompanyName(vo.getCompanyName());
		vehicle.setSelfPartner(configurationValueRepository.findOne(vo.getSelfPartner().getId()));
		vehicle.setPurchasedDate(vo.getPurchasedDate());
		vehicle.setOnLoan(configurationValueRepository.findOne(vo.getOnLoan().getId()));
		vehicle.setOnlineAmount(vo.getOnlineAmount());
		vehicle.setVehiclePrice(vo.getVehiclePrice());
		vehicle.setCashAmount(vo.getCashAmount());
		vehicle.setAskingPrice(vo.getAskingPrice());
		vehicle.setPendingLoanAmount(vo.getPendingLoanAmount());
		vehicle.setFinalBuyPrice(vo.getFinalBuyPrice());
		vehicle.setBankName(configurationValueRepository.findOne(vo.getBankName().getId()));
		vehicle.setBuyingFor(configurationValueRepository.findOne(vo.getBuyingFor().getId()));
		vehicle.setNegotiable(configurationValueRepository.findOne(vo.getNegotiable().getId()));
		vehicle.setFirstName(vo.getFirstName());
		vehicle.setLastName(vo.getLastName());
		vehicle.setFullAddress(vo.getFullAddress());
		vehicle.setEmail(vo.getEmail());
		vehicle.setAreaLocation(vo.getAreaLocation());
		vehicle.setPinCode(vo.getPinCode());
		vehicle.setCity(vo.getCity());
		vehicle.setMobileNumber2(vo.getMobileNumber2());
		vehicle.setMobileNumber(vo.getMobileNumber());
		vehicle.setOccupation(configurationValueRepository.findOne(vo.getOccupation().getId()));
		vehicle.setState(configurationValueRepository.findOne(vo.getState().getId()));
		vehicle.setCustomerConsent(configurationValueRepository.findOne(vo.getCustomerConsent().getId()));
		vehicle.setInsurance(configurationValueRepository.findOne(vo.getInsurance().getId()));
		vehicle.setRoadTax(configurationValueRepository.findOne(vo.getRoadTax().getId()));
		vehicle.setPermit(configurationValueRepository.findOne(vo.getPermit().getId()));
		vehicle.setFitness(configurationValueRepository.findOne(vo.getFitness().getId()));
		vehicle.setChallan(configurationValueRepository.findOne(vo.getChallan().getId()));
		vehicle.setCngPassing(configurationValueRepository.findOne(vo.getCngPassing().getId()));
		vehicle.setPuc(configurationValueRepository.findOne(vo.getPuc().getId()));
		vehicle.setServiceStatus(configurationValueRepository.findOne(vo.getServiceStatus().getId()));
		vehicle.setTransmissionType(configurationValueRepository.findOne(vo.getTransmissionType().getId()));
		vehicle.setHeater(configurationValueRepository.findOne(vo.getHeater().getId()));
		vehicle.setParkingSensor(configurationValueRepository.findOne(vo.getParkingSensor().getId()));
		vehicle.setLuggageHook(configurationValueRepository.findOne(vo.getLuggageHook().getId()));
		vehicle.setAdjustableSteering(configurationValueRepository.findOne(vo.getAdjustableSteering().getId()));
		vehicle.setFoldableRearSeat(configurationValueRepository.findOne(vo.getFoldableRearSeat().getId()));
		vehicle.setIdleTime(configurationValueRepository.findOne(vo.getIdleTime().getId()));
		vehicle.setAccessoryPowerOutlet(configurationValueRepository.findOne(vo.getAccessoryPowerOutlet().getId()));
		vehicle.setKeylessEntry(configurationValueRepository.findOne(vo.getKeylessEntry().getId()));
		vehicle.setVanityMirror(configurationValueRepository.findOne(vo.getVanityMirror().getId()));
		vehicle.setGearShiftIndicator(configurationValueRepository.findOne(vo.getGearShiftIndicator().getId()));
		vehicle.setPassengerAirbag(configurationValueRepository.findOne(vo.getPassengerAirbag().getId()));
		vehicle.setAntiLockBrakingSystem(configurationValueRepository.findOne(vo.getAntiLockBrakingSystem().getId()));
		vehicle.setSeatBeltWarning(configurationValueRepository.findOne(vo.getSeatBeltWarning().getId()));
		vehicle.setSpeedAlert(configurationValueRepository.findOne(vo.getSpeedAlert().getId()));
		vehicle.setDriverAirbag(configurationValueRepository.findOne(vo.getDriverAirbag().getId()));
		vehicle.setDoorAjarWarning(configurationValueRepository.findOne(vo.getDoorAjarWarning().getId()));
		vehicle.setSpeedSensingDoor(configurationValueRepository.findOne(vo.getSpeedSensingDoor().getId()));
		vehicle.setChildSafetyLock(configurationValueRepository.findOne(vo.getChildSafetyLock().getId()));
		vehicle.setDayNightRearViewMirror(configurationValueRepository.findOne(vo.getDayNightRearViewMirror().getId()));
		vehicle.setEngineImmobilizer(configurationValueRepository.findOne(vo.getEngineImmobilizer().getId()));
		vehicle.setAntiTheftDevice(configurationValueRepository.findOne(vo.getAntiTheftDevice().getId()));
		vehicle.setAntiTheftAlarm(vo.getAntiTheftAlarm());
		vehicle.setNumberOfCylinder(vo.getNumberOfCylinder());
		vehicle.setPowerSteering(vo.getPowerSteering());
		vehicle.setPowerWindowsFront(vo.getPowerWindowsFront());
		vehicle.setPowerWindowsRear(vo.getPowerWindowsRear());
		vehicle.setAdditionalFeature(vo.getAdditionalFeature());
		vehicle.setAirConditioner(vo.getAirConditioner());
		vehicle.setNoOfAirbags(vo.getNoOfAirbags());
		vehicle.setCentralLocking(vo.getCentralLocking());
		vehicle.setAuditorName(vo.getAuditorName());
		vehicle.setEngineCc(vo.getEngineCc());
		vehicle.setGearBox(vo.getGearBox());
		vehicle.setFuelTypeVal(vo.getFuelTypeVal());
		vehicle.setMileageKmpl(vo.getMileageKmpl());
		vehicle.setFuelTankCapacity(vo.getFuelTankCapacity());
		vehicle.setOilCapacity(vo.getOilCapacity());
		vehicle.setInsuranceStartDate(vo.getInsuranceStartDate());
		vehicle.setInsuranceEndDate(vo.getInsuranceEndDate());
		vehicle.setPtStartDate(vo.getPtStartDate());
		vehicle.setPtEndDate(vo.getPtEndDate());
		vehicle.setServiceStartDate(vo.getServiceStartDate());
		vehicle.setServiceEndDate(vo.getServiceEndDate());
		vehicle.setPucStartDate(vo.getPucStartDate());
		vehicle.setPucEndDate(vo.getPucEndDate());
		vehicle.setCngStartDate(vo.getCngStartDate());
		vehicle.setCngEndDate(vo.getCngEndDate());
		vehicle.setRoadTaxStartDate(vo.getRoadTaxStartDate());
		vehicle.setRoadTaxEndDate(vo.getRoadTaxEndDate());
		vehicle.setPermitStartDate(vo.getPermitStartDate());
		vehicle.setPermitEndDate(vo.getPermitEndDate());
		vehicle.setFitnessStartDate(vo.getFitnessStartDate());
		vehicle.setFitnessEndDate(vo.getFitnessEndDate());
		vehicle.setSpeedGovernerStartDate(vo.getSpeedGovernerStartDate());
		vehicle.setSpeedGovernerEndDate(vo.getSpeedGovernerEndDate());
		vehicle.setReminderRequired(vo.getReminder());
		if (vo.getReminder().equals("YES"))
			vehicle.setReminderDate(vo.getReminderDate());
		else {
			vehicle.setReminderDate(null);
			vehicle.setComments(vo.getComments());
		}
		// Documents
		helperService.insertOrUpdateDocuments(vo, vehicle);
		if (null != vo.getAttachedPhotos() && vo.getAttachedPhotos().size() > 0) {
			List<String> fileNames = vo.getAttachedPhotos().stream().filter(x -> null == x.getId())
					.map(x -> x.getAttribute3()).collect(Collectors.toList());
			for (String fileName : fileNames) {
				try {
					byte[] fileBytes = helperService
							.convertBytes(props.getUploadedFilePath() + File.separator + fileName);
					String fileExtn = FilenameUtils.getExtension(fileName).toLowerCase();
					DocumentDetail documentDetail = new DocumentDetail();
					documentDetail.setDocumentExt(fileExtn);
					documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
					documentDetail.setCreatedDate(LocalDateTime.now());
					documentDetail.setFile(fileBytes);
					documentDetail.setFileName(fileName);
					documentDetail.setPath(props.getUploadedFilePath() + File.separator + fileName);
					documentDetail.setBuySellCarPhotos(vehicle);
					DocumentDetailRepo.save(documentDetail);
					vehicle.getPhotos().add(documentDetail);
				} catch (IOException e) {
					e.printStackTrace();
					LOGGER.info("IOException occurred: {}", e.getMessage(), e);
				}
			}
		}
		vehicle.setStatus(configurationValueRepository.findByConfigurationType_CodeAndCode("COMMON_STATUS", "ACTIVE"));
		vehicle = repository.saveAndFlush(vehicle);
		vo.setId(vehicle.getId());
		return vo;

	}

	@Override
	public void delete(IdentityDTO dto, boolean isDelete) {
		BuySellCar buySellCar = repository.findOne(dto.getId());
		buySellCar.setStatus(
				configurationValueRepository.findByConfigurationType_CodeAndCode("COMMON_STATUS", "INACTIVE"));
		buySellCar.setModifiedDate(LocalDateTime.now());
		buySellCar.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
		repository.save(buySellCar);
	}

	@Override
	public UsedCarVo mapEntityIntoDTO(Long id, boolean isDelete) {
		UsedCarVo buyCarVo = new UsedCarVo();
		BuySellCar buySellCar = repository.findOne(id);
		BeanUtils.copyProperties(buySellCar, buyCarVo);
		if (buySellCar.getVehicleType() != null) {
			buyCarVo.setVehicleType(new CodeAndDescriptionDTO(buySellCar.getVehicleType().getId()));
		}
		if (buySellCar.getVehicleManufacturer() != null) {
			buyCarVo.setVehicleManufacturer(new CodeAndDescriptionDTO(buySellCar.getVehicleManufacturer().getId()));
		}
		if (buySellCar.getBodyType() != null) {
			buyCarVo.setBodyType(new CodeAndDescriptionDTO(buySellCar.getBodyType().getId()));
		}
		if (buySellCar.getRegistrationType() != null) {
			buyCarVo.setRegistrationType(new CodeAndDescriptionDTO(buySellCar.getRegistrationType().getId()));
		}
		if (buySellCar.getOwnership() != null) {
			buyCarVo.setOwnership(new CodeAndDescriptionDTO(buySellCar.getOwnership().getId()));
		}
		if (buySellCar.getSeats() != null) {
			buyCarVo.setSeats(new CodeAndDescriptionDTO(buySellCar.getSeats().getId()));
		}
		if (buySellCar.getVehicleName() != null) {
			buyCarVo.setVehicleName(new CodeAndDescriptionDTO(buySellCar.getVehicleName().getId()));
		}
		if (buySellCar.getFuelType() != null) {
			buyCarVo.setFuelType(new CodeAndDescriptionDTO(buySellCar.getFuelType().getId()));
		}
		if (buySellCar.getSelfPartner() != null) {
			buyCarVo.setSelfPartner(new CodeAndDescriptionDTO(buySellCar.getSelfPartner().getId()));
		}
		if (buySellCar.getOnLoan() != null) {
			buyCarVo.setOnLoan(new CodeAndDescriptionDTO(buySellCar.getOnLoan().getId()));
		}
		if (buySellCar.getBankName() != null) {
			buyCarVo.setBankName(new CodeAndDescriptionDTO(buySellCar.getBankName().getId()));
		}
		if (buySellCar.getBuyingFor() != null) {
			buyCarVo.setBuyingFor(new CodeAndDescriptionDTO(buySellCar.getBuyingFor().getId()));
		}
		if (buySellCar.getNegotiable() != null) {
			buyCarVo.setNegotiable(new CodeAndDescriptionDTO(buySellCar.getNegotiable().getId()));
		}
		if (buySellCar.getOccupation() != null) {
			buyCarVo.setOccupation(new CodeAndDescriptionDTO(buySellCar.getOccupation().getId()));
		}
		if (buySellCar.getState() != null) {
			buyCarVo.setState(new CodeAndDescriptionDTO(buySellCar.getState().getId()));
		}
		if (buySellCar.getCustomerConsent() != null) {
			buyCarVo.setCustomerConsent(new CodeAndDescriptionDTO(buySellCar.getCustomerConsent().getId()));
		}
		if (buySellCar.getInsurance() != null) {
			buyCarVo.setInsurance(new CodeAndDescriptionDTO(buySellCar.getInsurance().getId()));
		}
		if (buySellCar.getRoadTax() != null) {
			buyCarVo.setRoadTax(new CodeAndDescriptionDTO(buySellCar.getRoadTax().getId()));
		}
		if (buySellCar.getPermit() != null) {
			buyCarVo.setPermit(new CodeAndDescriptionDTO(buySellCar.getPermit().getId()));
		}
		if (buySellCar.getFitness() != null) {
			buyCarVo.setFitness(new CodeAndDescriptionDTO(buySellCar.getFitness().getId()));
		}
		if (buySellCar.getChallan() != null) {
			buyCarVo.setChallan(new CodeAndDescriptionDTO(buySellCar.getChallan().getId()));
		}
		if (buySellCar.getCngPassing() != null) {
			buyCarVo.setCngPassing(new CodeAndDescriptionDTO(buySellCar.getCngPassing().getId()));
		}
		if (buySellCar.getPuc() != null) {
			buyCarVo.setPuc(new CodeAndDescriptionDTO(buySellCar.getPuc().getId()));
		}
		if (buySellCar.getServiceStatus() != null) {
			buyCarVo.setServiceStatus(new CodeAndDescriptionDTO(buySellCar.getServiceStatus().getId()));
		}
		if (buySellCar.getTransmissionType() != null) {
			buyCarVo.setTransmissionType(new CodeAndDescriptionDTO(buySellCar.getTransmissionType().getId()));
		}
		if (buySellCar.getHeater() != null) {
			buyCarVo.setHeater(new CodeAndDescriptionDTO(buySellCar.getHeater().getId()));
		}
		if (buySellCar.getParkingSensor() != null) {
			buyCarVo.setParkingSensor(new CodeAndDescriptionDTO(buySellCar.getParkingSensor().getId()));
		}
		if (buySellCar.getLuggageHook() != null) {
			buyCarVo.setLuggageHook(new CodeAndDescriptionDTO(buySellCar.getLuggageHook().getId()));
		}
		if (buySellCar.getAdjustableSteering() != null) {
			buyCarVo.setAdjustableSteering(new CodeAndDescriptionDTO(buySellCar.getAdjustableSteering().getId()));
		}
		if (buySellCar.getFoldableRearSeat() != null) {
			buyCarVo.setFoldableRearSeat(new CodeAndDescriptionDTO(buySellCar.getFoldableRearSeat().getId()));
		}
		if (buySellCar.getIdleTime() != null) {
			buyCarVo.setIdleTime(new CodeAndDescriptionDTO(buySellCar.getIdleTime().getId()));
		}
		if (buySellCar.getAccessoryPowerOutlet() != null) {
			buyCarVo.setAccessoryPowerOutlet(new CodeAndDescriptionDTO(buySellCar.getAccessoryPowerOutlet().getId()));
		}
		if (buySellCar.getKeylessEntry() != null) {
			buyCarVo.setKeylessEntry(new CodeAndDescriptionDTO(buySellCar.getKeylessEntry().getId()));
		}
		if (buySellCar.getVanityMirror() != null) {
			buyCarVo.setVanityMirror(new CodeAndDescriptionDTO(buySellCar.getVanityMirror().getId()));
		}
		if (buySellCar.getGearShiftIndicator() != null) {
			buyCarVo.setGearShiftIndicator(new CodeAndDescriptionDTO(buySellCar.getGearShiftIndicator().getId()));
		}
		if (buySellCar.getPassengerAirbag() != null) {
			buyCarVo.setPassengerAirbag(new CodeAndDescriptionDTO(buySellCar.getPassengerAirbag().getId()));
		}
		if (buySellCar.getAntiLockBrakingSystem() != null) {
			buyCarVo.setAntiLockBrakingSystem(new CodeAndDescriptionDTO(buySellCar.getAntiLockBrakingSystem().getId()));
		}
		if (buySellCar.getSeatBeltWarning() != null) {
			buyCarVo.setSeatBeltWarning(new CodeAndDescriptionDTO(buySellCar.getSeatBeltWarning().getId()));
		}
		if (buySellCar.getSpeedAlert() != null) {
			buyCarVo.setSpeedAlert(new CodeAndDescriptionDTO(buySellCar.getSpeedAlert().getId()));
		}
		if (buySellCar.getDriverAirbag() != null) {
			buyCarVo.setDriverAirbag(new CodeAndDescriptionDTO(buySellCar.getDriverAirbag().getId()));
		}
		if (buySellCar.getDoorAjarWarning() != null) {
			buyCarVo.setDoorAjarWarning(new CodeAndDescriptionDTO(buySellCar.getDoorAjarWarning().getId()));
		}
		if (buySellCar.getSpeedSensingDoor() != null) {
			buyCarVo.setSpeedSensingDoor(new CodeAndDescriptionDTO(buySellCar.getSpeedSensingDoor().getId()));
		}
		if (buySellCar.getChildSafetyLock() != null) {
			buyCarVo.setChildSafetyLock(new CodeAndDescriptionDTO(buySellCar.getChildSafetyLock().getId()));
		}
		if (buySellCar.getDayNightRearViewMirror() != null) {
			buyCarVo.setDayNightRearViewMirror(
					new CodeAndDescriptionDTO(buySellCar.getDayNightRearViewMirror().getId()));
		}
		if (buySellCar.getEngineImmobilizer() != null) {
			buyCarVo.setEngineImmobilizer(new CodeAndDescriptionDTO(buySellCar.getEngineImmobilizer().getId()));
		}
		if (buySellCar.getAntiTheftDevice() != null) {
			buyCarVo.setAntiTheftDevice(new CodeAndDescriptionDTO(buySellCar.getAntiTheftDevice().getId()));
		}

		if (buySellCar.getReminderRequired() != null) {
			buyCarVo.setReminder(buySellCar.getReminderRequired());
		}
		helperService.setDocuments(buySellCar, buyCarVo);
		return buyCarVo;
	}

	@Override
	public PageWrapperDTO<UsedCarVo> filter(SearchCriteria searchCriteria, Pageable pageable) {
		PageHelper.startPage(pageable.getPageNumber() + 1, pageable.getPageSize());
		searchCriteria.setReportName("BUY_CAR");
		List<UsedCarVo> usage = reportMapper.getUsedCarRegisterReport(searchCriteria);
		Page<?> page = (Page<?>) usage;
		org.springframework.data.domain.Page<UsedCarVo> pageDto = new PageImpl(page.getResult(), pageable,
				page.getTotal());
		PageWrapperDTO<UsedCarVo> pageWrapperDTO = new PageWrapperDTO<UsedCarVo>(pageDto);
		return pageWrapperDTO;
	}

	@Override
	public List<FieldErrorVM> isDuplicateRecordExists(UsedCarVo Entry) {
		List<FieldErrorVM> errors = new ArrayList<FieldErrorVM>();
		QBuySellCar qVehicle = QBuySellCar.buySellCar;
		BooleanExpression statusExpr = qVehicle.status.code.in("COMMON_STATUS", "ACTIVE");
		BooleanExpression typeExpr = qVehicle.registerType.eq("BUY_CAR");
		BooleanExpression userIdExpr = qVehicle.vehicleNumber.equalsIgnoreCase(Entry.getVehicleNumber().toLowerCase());
		Long count = repository.count(userIdExpr.and(statusExpr).and(typeExpr));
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
		searchCriteria.setReportName("BUY_CAR");
		list = reportMapper.getUsedCarReportDownload(searchCriteria);
		List<String> headers = Arrays.asList("Full Name", "Vehicle Type", "Registration Number", "Vehicle Manufacturer",
				"Body Type", "Email", "Mobile Number", "Number of Seats", "Vehicle Name", "Color",
				"Month Year of Manufaturer", "Fuel Type", "Registration Type", "KM Driven", "Purchased Date",
				"Vehicle Price", "Asking Price", "Final Buy Price", "Full Address", "State", "City", "Insurance",
				"Road Tax", "Permit", "Fitness", "Challan", "Service Status", "Vehicle Number", "Model Number",
				"Chesis Number", "Registration Date", "Ownsership", "Insurance Validity", "PUC Validity",
				"Road Tax Validity", "Fitness Validity", "PT Validity", "Permit Validity", "Service Validity",
				"Reminder Flag", "Reminder Date", "Status", "Last Approver Comments", "Created Date", "Created By");
		searchCriteria.setReportName(Tour_Services_Constants.BUY_USED_CAR);
		try {
			fileName = reportsExcelGenerator.generateReport(list, headers, "Buy Used Car Report", searchCriteria);
		} catch (Exception e) {
			LOGGER.info("GOT ERROR : ", e);
		}
		return fileName;
	}

}
