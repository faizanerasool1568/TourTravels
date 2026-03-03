package com.project.tour.travels.TourTravels.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;
import org.springframework.web.multipart.MultipartFile;

public class SellCarVo extends AbstractDTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8694186944446538174L;
	private CodeAndDescriptionDTO vehicleType;
	private String vehicleTypeValue;
	private String vehicleNumber;
	private CodeAndDescriptionDTO bodyType;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate registrationDate;
	private BigDecimal kmDriven;
	private String registrationNumber;
	private CodeAndDescriptionDTO vehicleManufacturer;
	private String monthYearOfManufacture;
	private String chesisNumber;
	private CodeAndDescriptionDTO vehicleName;
	private String rtoLocation;
	private CodeAndDescriptionDTO registrationType;
	private CodeAndDescriptionDTO fuelType;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate purchasedDate;
	private CodeAndDescriptionDTO ownership;
	private CodeAndDescriptionDTO seats;
	private String color;
	private String modelNumber;
	private BigDecimal vehiclePrice;
	private String transmission;
	private CodeAndDescriptionDTO selfPartner;
	private String partnerName;
	private String companyName;

	private String firstName;
	private String email;
	private String fullAddress;
	private String lastName;
	private CodeAndDescriptionDTO occupation;
	private String areaLocation;
	private String mobileNumber;
	private String mobileNumber2;
	private CodeAndDescriptionDTO state;
	private String pinCode;
	private String city;
	private CodeAndDescriptionDTO customerConsent;

	private BigDecimal finalSellPrice;
	private BigDecimal pendingLoanAmount;
	private CodeAndDescriptionDTO tokenReceived;

	private CodeAndDescriptionDTO onLoan;
	private BigDecimal onlineAmount;
	private CodeAndDescriptionDTO bankName;
	private BigDecimal cashAmount;

	private CodeAndDescriptionDTO insurance;
	private CodeAndDescriptionDTO roadTax;

	private CodeAndDescriptionDTO permit;
	private CodeAndDescriptionDTO fitness;
	private CodeAndDescriptionDTO challan;
	private CodeAndDescriptionDTO cngPassing;
	private CodeAndDescriptionDTO puc;
	private CodeAndDescriptionDTO serviceStatus;
	private String auditorName;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate insuranceStartDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate insuranceEndDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate pucStartDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate pucEndDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate ptStartDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate ptEndDate;

	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate cngStartDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate cngEndDate;

	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate serviceStartDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate serviceEndDate;

	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate roadTaxStartDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate roadTaxEndDate;

	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate fitnessStartDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate fitnessEndDate;

	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate speedGovernerStartDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate speedGovernerEndDate;

	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate permitStartDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate permitEndDate;
	private String engineCc;
	private CodeAndDescriptionDTO transmissionType;
	private String gearBox;
	private BigDecimal numberOfCylinder;
	private String fuelTypeVal;
	private String mileageKmpl;
	private String fuelTankCapacity;
	private BigDecimal oilCapacity;
	private String powerSteering;
	private CodeAndDescriptionDTO heater;
	private CodeAndDescriptionDTO parkingSensor;
	private CodeAndDescriptionDTO luggageHook;
	private String powerWindowsRear;
	private String powerWindowsFront;
	private CodeAndDescriptionDTO adjustableSteering;
	private CodeAndDescriptionDTO foldableRearSeat;
	private CodeAndDescriptionDTO idleTime;

	private CodeAndDescriptionDTO accessoryPowerOutlet;
	private CodeAndDescriptionDTO keylessEntry;
	private String additionalFeature;
	private BigDecimal airConditioner;

	private CodeAndDescriptionDTO vanityMirror;
	private CodeAndDescriptionDTO gearShiftIndicator;
	private CodeAndDescriptionDTO passengerAirbag;

	private CodeAndDescriptionDTO antiLockBrakingSystem;
	private BigDecimal noOfAirbags;

	private CodeAndDescriptionDTO seatBeltWarning;
	private CodeAndDescriptionDTO speedAlert;
	private String centralLocking;

	private CodeAndDescriptionDTO driverAirbag;
	private CodeAndDescriptionDTO doorAjarWarning;
	private CodeAndDescriptionDTO speedSensingDoor;

	private CodeAndDescriptionDTO childSafetyLock;
	private CodeAndDescriptionDTO engineImmobilizer;

	private CodeAndDescriptionDTO dayNightRearViewMirror;
	private CodeAndDescriptionDTO antiTheftDevice;
	private String antiTheftAlarm;

	private String rcFileName;
	private MultipartFile rcUploadFile;
	private Long rcDocumentId;

	private String insuranceFileName;
	private MultipartFile insuranceUploadFile;
	private Long insuranceDocumentId;

	private String pucFileName;
	private MultipartFile pucUploadFile;
	private Long pucDocumentId;

	private String speedGovernerFileName;
	private MultipartFile speedGovernerUploadFile;
	private Long speedGovernerDocumentId;

	private String ptFileName;
	private MultipartFile ptUploadFile;
	private Long ptDocumentId;

	private String roadTaxFileName;
	private MultipartFile roadTaxUploadFile;
	private Long roadTaxDocumentId;

	private String fitnessFileName;
	private MultipartFile fitnessUploadFile;
	private Long fitnessDocumentId;

	private String permitFileName;
	private MultipartFile permitUploadFile;
	private Long permitDocumentId;

	private String comments;
	private String status;

	private String customerConsentFileName;
	private MultipartFile customerConsentUploadFile;
	private Long customerConsentDocumentId;

	private String customerPhotoFileName;
	private MultipartFile customerPhotoUploadFile;
	private Long customerPhotoDocumentId;

	private String mainPhotoFileName;
	private MultipartFile mainPhotoUploadFile;
	private Long mainPhotoDocumentId;

	private String mainVideoFileName;
	private MultipartFile mainVideoUploadFile;
	private Long mainVideoDocumentId;

	private String transferFileName;
	private MultipartFile transferUploadFile;
	private Long transferDocumentId;

	private String nocFileName;
	private MultipartFile nocUploadFile;
	private Long nocDocumentId;
	

	private List<CommonDTO> attachedPhotos = new ArrayList<>();

	public List<CommonDTO> getAttachedPhotos() {
		return attachedPhotos;
	}

	public void setAttachedPhotos(List<CommonDTO> attachedPhotos) {
		this.attachedPhotos = attachedPhotos;
	}


	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public CodeAndDescriptionDTO getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(CodeAndDescriptionDTO vehicleType) {
		this.vehicleType = vehicleType;
	}

	public String getVehicleNumber() {
		return vehicleNumber;
	}

	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}

	public LocalDate getRegistrationDate() {
		return registrationDate;
	}

	public void setRegistrationDate(LocalDate registrationDate) {
		this.registrationDate = registrationDate;
	}

	public String getModelNumber() {
		return modelNumber;
	}

	public void setModelNumber(String modelNumber) {
		this.modelNumber = modelNumber;
	}

	public String getChesisNumber() {
		return chesisNumber;
	}

	public void setChesisNumber(String chesisNumber) {
		this.chesisNumber = chesisNumber;
	}

	public CodeAndDescriptionDTO getOwnership() {
		return ownership;
	}

	public void setOwnership(CodeAndDescriptionDTO ownership) {
		this.ownership = ownership;
	}

	public LocalDate getInsuranceStartDate() {
		return insuranceStartDate;
	}

	public void setInsuranceStartDate(LocalDate insuranceStartDate) {
		this.insuranceStartDate = insuranceStartDate;
	}

	public LocalDate getInsuranceEndDate() {
		return insuranceEndDate;
	}

	public void setInsuranceEndDate(LocalDate insuranceEndDate) {
		this.insuranceEndDate = insuranceEndDate;
	}

	public LocalDate getPucStartDate() {
		return pucStartDate;
	}

	public void setPucStartDate(LocalDate pucStartDate) {
		this.pucStartDate = pucStartDate;
	}

	public LocalDate getPucEndDate() {
		return pucEndDate;
	}

	public void setPucEndDate(LocalDate pucEndDate) {
		this.pucEndDate = pucEndDate;
	}

	public LocalDate getRoadTaxStartDate() {
		return roadTaxStartDate;
	}

	public void setRoadTaxStartDate(LocalDate roadTaxStartDate) {
		this.roadTaxStartDate = roadTaxStartDate;
	}

	public LocalDate getRoadTaxEndDate() {
		return roadTaxEndDate;
	}

	public void setRoadTaxEndDate(LocalDate roadTaxEndDate) {
		this.roadTaxEndDate = roadTaxEndDate;
	}

	public LocalDate getFitnessStartDate() {
		return fitnessStartDate;
	}

	public void setFitnessStartDate(LocalDate fitnessStartDate) {
		this.fitnessStartDate = fitnessStartDate;
	}

	public LocalDate getFitnessEndDate() {
		return fitnessEndDate;
	}

	public void setFitnessEndDate(LocalDate fitnessEndDate) {
		this.fitnessEndDate = fitnessEndDate;
	}

	public LocalDate getPermitStartDate() {
		return permitStartDate;
	}

	public void setPermitStartDate(LocalDate permitStartDate) {
		this.permitStartDate = permitStartDate;
	}

	public LocalDate getPermitEndDate() {
		return permitEndDate;
	}

	public void setPermitEndDate(LocalDate permitEndDate) {
		this.permitEndDate = permitEndDate;
	}

	public String getInsuranceFileName() {
		return insuranceFileName;
	}

	public void setInsuranceFileName(String insuranceFileName) {
		this.insuranceFileName = insuranceFileName;
	}

	public MultipartFile getInsuranceUploadFile() {
		return insuranceUploadFile;
	}

	public void setInsuranceUploadFile(MultipartFile insuranceUploadFile) {
		this.insuranceUploadFile = insuranceUploadFile;
	}

	public Long getInsuranceDocumentId() {
		return insuranceDocumentId;
	}

	public void setInsuranceDocumentId(Long insuranceDocumentId) {
		this.insuranceDocumentId = insuranceDocumentId;
	}

	public String getPucFileName() {
		return pucFileName;
	}

	public void setPucFileName(String pucFileName) {
		this.pucFileName = pucFileName;
	}

	public MultipartFile getPucUploadFile() {
		return pucUploadFile;
	}

	public void setPucUploadFile(MultipartFile pucUploadFile) {
		this.pucUploadFile = pucUploadFile;
	}

	public Long getPucDocumentId() {
		return pucDocumentId;
	}

	public void setPucDocumentId(Long pucDocumentId) {
		this.pucDocumentId = pucDocumentId;
	}

	public String getRoadTaxFileName() {
		return roadTaxFileName;
	}

	public void setRoadTaxFileName(String roadTaxFileName) {
		this.roadTaxFileName = roadTaxFileName;
	}

	public MultipartFile getRoadTaxUploadFile() {
		return roadTaxUploadFile;
	}

	public void setRoadTaxUploadFile(MultipartFile roadTaxUploadFile) {
		this.roadTaxUploadFile = roadTaxUploadFile;
	}

	public Long getRoadTaxDocumentId() {
		return roadTaxDocumentId;
	}

	public void setRoadTaxDocumentId(Long roadTaxDocumentId) {
		this.roadTaxDocumentId = roadTaxDocumentId;
	}

	public String getFitnessFileName() {
		return fitnessFileName;
	}

	public void setFitnessFileName(String fitnessFileName) {
		this.fitnessFileName = fitnessFileName;
	}

	public MultipartFile getFitnessUploadFile() {
		return fitnessUploadFile;
	}

	public void setFitnessUploadFile(MultipartFile fitnessUploadFile) {
		this.fitnessUploadFile = fitnessUploadFile;
	}

	public Long getFitnessDocumentId() {
		return fitnessDocumentId;
	}

	public void setFitnessDocumentId(Long fitnessDocumentId) {
		this.fitnessDocumentId = fitnessDocumentId;
	}

	public String getPermitFileName() {
		return permitFileName;
	}

	public void setPermitFileName(String permitFileName) {
		this.permitFileName = permitFileName;
	}

	public MultipartFile getPermitUploadFile() {
		return permitUploadFile;
	}

	public void setPermitUploadFile(MultipartFile permitUploadFile) {
		this.permitUploadFile = permitUploadFile;
	}

	public Long getPermitDocumentId() {
		return permitDocumentId;
	}

	public void setPermitDocumentId(Long permitDocumentId) {
		this.permitDocumentId = permitDocumentId;
	}

	public String getRegistrationNumber() {
		return registrationNumber;
	}

	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}

	public CodeAndDescriptionDTO getVehicleManufacturer() {
		return vehicleManufacturer;
	}

	public void setVehicleManufacturer(CodeAndDescriptionDTO vehicleManufacturer) {
		this.vehicleManufacturer = vehicleManufacturer;
	}

	public CodeAndDescriptionDTO getBodyType() {
		return bodyType;
	}

	public void setBodyType(CodeAndDescriptionDTO bodyType) {
		this.bodyType = bodyType;
	}

	public CodeAndDescriptionDTO getSeats() {
		return seats;
	}

	public void setSeats(CodeAndDescriptionDTO seats) {
		this.seats = seats;
	}

	public CodeAndDescriptionDTO getVehicleName() {
		return vehicleName;
	}

	public void setVehicleName(CodeAndDescriptionDTO vehicleName) {
		this.vehicleName = vehicleName;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getMonthYearOfManufacture() {
		return monthYearOfManufacture;
	}

	public void setMonthYearOfManufacture(String monthYearOfManufacture) {
		this.monthYearOfManufacture = monthYearOfManufacture;
	}

	public CodeAndDescriptionDTO getFuelType() {
		return fuelType;
	}

	public void setFuelType(CodeAndDescriptionDTO fuelType) {
		this.fuelType = fuelType;
	}

	public String getTransmission() {
		return transmission;
	}

	public void setTransmission(String transmission) {
		this.transmission = transmission;
	}

	public CodeAndDescriptionDTO getRegistrationType() {
		return registrationType;
	}

	public void setRegistrationType(CodeAndDescriptionDTO registrationType) {
		this.registrationType = registrationType;
	}

	public BigDecimal getKmDriven() {
		return kmDriven;
	}

	public void setKmDriven(BigDecimal kmDriven) {
		this.kmDriven = kmDriven;
	}

	public String getRtoLocation() {
		return rtoLocation;
	}

	public void setRtoLocation(String rtoLocation) {
		this.rtoLocation = rtoLocation;
	}

	public String getPartnerName() {
		return partnerName;
	}

	public void setPartnerName(String partnerName) {
		this.partnerName = partnerName;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public CodeAndDescriptionDTO getSelfPartner() {
		return selfPartner;
	}

	public void setSelfPartner(CodeAndDescriptionDTO selfPartner) {
		this.selfPartner = selfPartner;
	}

	public LocalDate getPurchasedDate() {
		return purchasedDate;
	}

	public void setPurchasedDate(LocalDate purchasedDate) {
		this.purchasedDate = purchasedDate;
	}

	public CodeAndDescriptionDTO getOnLoan() {
		return onLoan;
	}

	public void setOnLoan(CodeAndDescriptionDTO onLoan) {
		this.onLoan = onLoan;
	}

	public BigDecimal getOnlineAmount() {
		return onlineAmount;
	}

	public void setOnlineAmount(BigDecimal onlineAmount) {
		this.onlineAmount = onlineAmount;
	}

	public BigDecimal getVehiclePrice() {
		return vehiclePrice;
	}

	public void setVehiclePrice(BigDecimal vehiclePrice) {
		this.vehiclePrice = vehiclePrice;
	}

	public BigDecimal getCashAmount() {
		return cashAmount;
	}

	public void setCashAmount(BigDecimal cashAmount) {
		this.cashAmount = cashAmount;
	}

	public BigDecimal getPendingLoanAmount() {
		return pendingLoanAmount;
	}

	public void setPendingLoanAmount(BigDecimal pendingLoanAmount) {
		this.pendingLoanAmount = pendingLoanAmount;
	}

	public CodeAndDescriptionDTO getBankName() {
		return bankName;
	}

	public void setBankName(CodeAndDescriptionDTO bankName) {
		this.bankName = bankName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFullAddress() {
		return fullAddress;
	}

	public void setFullAddress(String fullAddress) {
		this.fullAddress = fullAddress;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getAreaLocation() {
		return areaLocation;
	}

	public void setAreaLocation(String areaLocation) {
		this.areaLocation = areaLocation;
	}

	public String getPinCode() {
		return pinCode;
	}

	public void setPinCode(String pinCode) {
		this.pinCode = pinCode;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public CodeAndDescriptionDTO getOccupation() {
		return occupation;
	}

	public void setOccupation(CodeAndDescriptionDTO occupation) {
		this.occupation = occupation;
	}

	public CodeAndDescriptionDTO getState() {
		return state;
	}

	public void setState(CodeAndDescriptionDTO state) {
		this.state = state;
	}

	public CodeAndDescriptionDTO getCustomerConsent() {
		return customerConsent;
	}

	public void setCustomerConsent(CodeAndDescriptionDTO customerConsent) {
		this.customerConsent = customerConsent;
	}

	public String getMobileNumber2() {
		return mobileNumber2;
	}

	public void setMobileNumber2(String mobileNumber2) {
		this.mobileNumber2 = mobileNumber2;
	}

	public CodeAndDescriptionDTO getInsurance() {
		return insurance;
	}

	public void setInsurance(CodeAndDescriptionDTO insurance) {
		this.insurance = insurance;
	}

	public CodeAndDescriptionDTO getRoadTax() {
		return roadTax;
	}

	public void setRoadTax(CodeAndDescriptionDTO roadTax) {
		this.roadTax = roadTax;
	}

	public CodeAndDescriptionDTO getPermit() {
		return permit;
	}

	public void setPermit(CodeAndDescriptionDTO permit) {
		this.permit = permit;
	}

	public CodeAndDescriptionDTO getFitness() {
		return fitness;
	}

	public void setFitness(CodeAndDescriptionDTO fitness) {
		this.fitness = fitness;
	}

	public CodeAndDescriptionDTO getChallan() {
		return challan;
	}

	public void setChallan(CodeAndDescriptionDTO challan) {
		this.challan = challan;
	}

	public CodeAndDescriptionDTO getCngPassing() {
		return cngPassing;
	}

	public void setCngPassing(CodeAndDescriptionDTO cngPassing) {
		this.cngPassing = cngPassing;
	}

	public CodeAndDescriptionDTO getPuc() {
		return puc;
	}

	public void setPuc(CodeAndDescriptionDTO puc) {
		this.puc = puc;
	}

	public CodeAndDescriptionDTO getServiceStatus() {
		return serviceStatus;
	}

	public void setServiceStatus(CodeAndDescriptionDTO serviceStatus) {
		this.serviceStatus = serviceStatus;
	}

	public CodeAndDescriptionDTO getTransmissionType() {
		return transmissionType;
	}

	public void setTransmissionType(CodeAndDescriptionDTO transmissionType) {
		this.transmissionType = transmissionType;
	}

	public CodeAndDescriptionDTO getHeater() {
		return heater;
	}

	public void setHeater(CodeAndDescriptionDTO heater) {
		this.heater = heater;
	}

	public CodeAndDescriptionDTO getParkingSensor() {
		return parkingSensor;
	}

	public void setParkingSensor(CodeAndDescriptionDTO parkingSensor) {
		this.parkingSensor = parkingSensor;
	}

	public CodeAndDescriptionDTO getLuggageHook() {
		return luggageHook;
	}

	public void setLuggageHook(CodeAndDescriptionDTO luggageHook) {
		this.luggageHook = luggageHook;
	}

	public CodeAndDescriptionDTO getAdjustableSteering() {
		return adjustableSteering;
	}

	public void setAdjustableSteering(CodeAndDescriptionDTO adjustableSteering) {
		this.adjustableSteering = adjustableSteering;
	}

	public CodeAndDescriptionDTO getFoldableRearSeat() {
		return foldableRearSeat;
	}

	public void setFoldableRearSeat(CodeAndDescriptionDTO foldableRearSeat) {
		this.foldableRearSeat = foldableRearSeat;
	}

	public CodeAndDescriptionDTO getIdleTime() {
		return idleTime;
	}

	public void setIdleTime(CodeAndDescriptionDTO idleTime) {
		this.idleTime = idleTime;
	}

	public CodeAndDescriptionDTO getAccessoryPowerOutlet() {
		return accessoryPowerOutlet;
	}

	public void setAccessoryPowerOutlet(CodeAndDescriptionDTO accessoryPowerOutlet) {
		this.accessoryPowerOutlet = accessoryPowerOutlet;
	}

	public CodeAndDescriptionDTO getKeylessEntry() {
		return keylessEntry;
	}

	public void setKeylessEntry(CodeAndDescriptionDTO keylessEntry) {
		this.keylessEntry = keylessEntry;
	}

	public CodeAndDescriptionDTO getVanityMirror() {
		return vanityMirror;
	}

	public void setVanityMirror(CodeAndDescriptionDTO vanityMirror) {
		this.vanityMirror = vanityMirror;
	}

	public CodeAndDescriptionDTO getGearShiftIndicator() {
		return gearShiftIndicator;
	}

	public void setGearShiftIndicator(CodeAndDescriptionDTO gearShiftIndicator) {
		this.gearShiftIndicator = gearShiftIndicator;
	}

	public CodeAndDescriptionDTO getPassengerAirbag() {
		return passengerAirbag;
	}

	public void setPassengerAirbag(CodeAndDescriptionDTO passengerAirbag) {
		this.passengerAirbag = passengerAirbag;
	}

	public CodeAndDescriptionDTO getAntiLockBrakingSystem() {
		return antiLockBrakingSystem;
	}

	public void setAntiLockBrakingSystem(CodeAndDescriptionDTO antiLockBrakingSystem) {
		this.antiLockBrakingSystem = antiLockBrakingSystem;
	}

	public CodeAndDescriptionDTO getSeatBeltWarning() {
		return seatBeltWarning;
	}

	public void setSeatBeltWarning(CodeAndDescriptionDTO seatBeltWarning) {
		this.seatBeltWarning = seatBeltWarning;
	}

	public CodeAndDescriptionDTO getSpeedAlert() {
		return speedAlert;
	}

	public void setSpeedAlert(CodeAndDescriptionDTO speedAlert) {
		this.speedAlert = speedAlert;
	}

	public CodeAndDescriptionDTO getDriverAirbag() {
		return driverAirbag;
	}

	public void setDriverAirbag(CodeAndDescriptionDTO driverAirbag) {
		this.driverAirbag = driverAirbag;
	}

	public CodeAndDescriptionDTO getDoorAjarWarning() {
		return doorAjarWarning;
	}

	public void setDoorAjarWarning(CodeAndDescriptionDTO doorAjarWarning) {
		this.doorAjarWarning = doorAjarWarning;
	}

	public CodeAndDescriptionDTO getSpeedSensingDoor() {
		return speedSensingDoor;
	}

	public void setSpeedSensingDoor(CodeAndDescriptionDTO speedSensingDoor) {
		this.speedSensingDoor = speedSensingDoor;
	}

	public CodeAndDescriptionDTO getChildSafetyLock() {
		return childSafetyLock;
	}

	public void setChildSafetyLock(CodeAndDescriptionDTO childSafetyLock) {
		this.childSafetyLock = childSafetyLock;
	}

	public CodeAndDescriptionDTO getDayNightRearViewMirror() {
		return dayNightRearViewMirror;
	}

	public void setDayNightRearViewMirror(CodeAndDescriptionDTO dayNightRearViewMirror) {
		this.dayNightRearViewMirror = dayNightRearViewMirror;
	}

	public CodeAndDescriptionDTO getEngineImmobilizer() {
		return engineImmobilizer;
	}

	public void setEngineImmobilizer(CodeAndDescriptionDTO engineImmobilizer) {
		this.engineImmobilizer = engineImmobilizer;
	}

	public CodeAndDescriptionDTO getAntiTheftDevice() {
		return antiTheftDevice;
	}

	public void setAntiTheftDevice(CodeAndDescriptionDTO antiTheftDevice) {
		this.antiTheftDevice = antiTheftDevice;
	}

	public String getAntiTheftAlarm() {
		return antiTheftAlarm;
	}

	public void setAntiTheftAlarm(String antiTheftAlarm) {
		this.antiTheftAlarm = antiTheftAlarm;
	}

	public BigDecimal getNumberOfCylinder() {
		return numberOfCylinder;
	}

	public void setNumberOfCylinder(BigDecimal numberOfCylinder) {
		this.numberOfCylinder = numberOfCylinder;
	}

	public String getPowerSteering() {
		return powerSteering;
	}

	public void setPowerSteering(String powerSteering) {
		this.powerSteering = powerSteering;
	}

	public String getPowerWindowsRear() {
		return powerWindowsRear;
	}

	public void setPowerWindowsRear(String powerWindowsRear) {
		this.powerWindowsRear = powerWindowsRear;
	}

	public String getPowerWindowsFront() {
		return powerWindowsFront;
	}

	public void setPowerWindowsFront(String powerWindowsFront) {
		this.powerWindowsFront = powerWindowsFront;
	}

	public String getAdditionalFeature() {
		return additionalFeature;
	}

	public void setAdditionalFeature(String additionalFeature) {
		this.additionalFeature = additionalFeature;
	}

	public BigDecimal getAirConditioner() {
		return airConditioner;
	}

	public void setAirConditioner(BigDecimal airConditioner) {
		this.airConditioner = airConditioner;
	}

	public BigDecimal getNoOfAirbags() {
		return noOfAirbags;
	}

	public void setNoOfAirbags(BigDecimal noOfAirbags) {
		this.noOfAirbags = noOfAirbags;
	}

	public String getCentralLocking() {
		return centralLocking;
	}

	public void setCentralLocking(String centralLocking) {
		this.centralLocking = centralLocking;
	}

	public String getAuditorName() {
		return auditorName;
	}

	public void setAuditorName(String auditorName) {
		this.auditorName = auditorName;
	}

	public String getEngineCc() {
		return engineCc;
	}

	public void setEngineCc(String engineCc) {
		this.engineCc = engineCc;
	}

	public String getGearBox() {
		return gearBox;
	}

	public void setGearBox(String gearBox) {
		this.gearBox = gearBox;
	}

	public String getFuelTypeVal() {
		return fuelTypeVal;
	}

	public void setFuelTypeVal(String fuelTypeVal) {
		this.fuelTypeVal = fuelTypeVal;
	}

	public String getMileageKmpl() {
		return mileageKmpl;
	}

	public void setMileageKmpl(String mileageKmpl) {
		this.mileageKmpl = mileageKmpl;
	}

	public String getFuelTankCapacity() {
		return fuelTankCapacity;
	}

	public void setFuelTankCapacity(String fuelTankCapacity) {
		this.fuelTankCapacity = fuelTankCapacity;
	}

	public BigDecimal getOilCapacity() {
		return oilCapacity;
	}

	public void setOilCapacity(BigDecimal oilCapacity) {
		this.oilCapacity = oilCapacity;
	}

	public LocalDate getPtStartDate() {
		return ptStartDate;
	}

	public void setPtStartDate(LocalDate ptStartDate) {
		this.ptStartDate = ptStartDate;
	}

	public LocalDate getPtEndDate() {
		return ptEndDate;
	}

	public void setPtEndDate(LocalDate ptEndDate) {
		this.ptEndDate = ptEndDate;
	}

	public LocalDate getServiceStartDate() {
		return serviceStartDate;
	}

	public void setServiceStartDate(LocalDate serviceStartDate) {
		this.serviceStartDate = serviceStartDate;
	}

	public LocalDate getServiceEndDate() {
		return serviceEndDate;
	}

	public void setServiceEndDate(LocalDate serviceEndDate) {
		this.serviceEndDate = serviceEndDate;
	}

	public LocalDate getCngStartDate() {
		return cngStartDate;
	}

	public void setCngStartDate(LocalDate cngStartDate) {
		this.cngStartDate = cngStartDate;
	}

	public LocalDate getCngEndDate() {
		return cngEndDate;
	}

	public void setCngEndDate(LocalDate cngEndDate) {
		this.cngEndDate = cngEndDate;
	}

	public LocalDate getSpeedGovernerStartDate() {
		return speedGovernerStartDate;
	}

	public void setSpeedGovernerStartDate(LocalDate speedGovernerStartDate) {
		this.speedGovernerStartDate = speedGovernerStartDate;
	}

	public LocalDate getSpeedGovernerEndDate() {
		return speedGovernerEndDate;
	}

	public void setSpeedGovernerEndDate(LocalDate speedGovernerEndDate) {
		this.speedGovernerEndDate = speedGovernerEndDate;
	}

	public String getRcFileName() {
		return rcFileName;
	}

	public void setRcFileName(String rcFileName) {
		this.rcFileName = rcFileName;
	}

	public MultipartFile getRcUploadFile() {
		return rcUploadFile;
	}

	public void setRcUploadFile(MultipartFile rcUploadFile) {
		this.rcUploadFile = rcUploadFile;
	}

	public Long getRcDocumentId() {
		return rcDocumentId;
	}

	public void setRcDocumentId(Long rcDocumentId) {
		this.rcDocumentId = rcDocumentId;
	}

	public String getSpeedGovernerFileName() {
		return speedGovernerFileName;
	}

	public void setSpeedGovernerFileName(String speedGovernerFileName) {
		this.speedGovernerFileName = speedGovernerFileName;
	}

	public MultipartFile getSpeedGovernerUploadFile() {
		return speedGovernerUploadFile;
	}

	public void setSpeedGovernerUploadFile(MultipartFile speedGovernerUploadFile) {
		this.speedGovernerUploadFile = speedGovernerUploadFile;
	}

	public Long getSpeedGovernerDocumentId() {
		return speedGovernerDocumentId;
	}

	public void setSpeedGovernerDocumentId(Long speedGovernerDocumentId) {
		this.speedGovernerDocumentId = speedGovernerDocumentId;
	}

	public String getPtFileName() {
		return ptFileName;
	}

	public void setPtFileName(String ptFileName) {
		this.ptFileName = ptFileName;
	}

	public MultipartFile getPtUploadFile() {
		return ptUploadFile;
	}

	public void setPtUploadFile(MultipartFile ptUploadFile) {
		this.ptUploadFile = ptUploadFile;
	}

	public Long getPtDocumentId() {
		return ptDocumentId;
	}

	public void setPtDocumentId(Long ptDocumentId) {
		this.ptDocumentId = ptDocumentId;
	}

	public String getCustomerConsentFileName() {
		return customerConsentFileName;
	}

	public void setCustomerConsentFileName(String customerConsentFileName) {
		this.customerConsentFileName = customerConsentFileName;
	}

	public MultipartFile getCustomerConsentUploadFile() {
		return customerConsentUploadFile;
	}

	public void setCustomerConsentUploadFile(MultipartFile customerConsentUploadFile) {
		this.customerConsentUploadFile = customerConsentUploadFile;
	}

	public Long getCustomerConsentDocumentId() {
		return customerConsentDocumentId;
	}

	public void setCustomerConsentDocumentId(Long customerConsentDocumentId) {
		this.customerConsentDocumentId = customerConsentDocumentId;
	}

	public String getCustomerPhotoFileName() {
		return customerPhotoFileName;
	}

	public void setCustomerPhotoFileName(String customerPhotoFileName) {
		this.customerPhotoFileName = customerPhotoFileName;
	}

	public MultipartFile getCustomerPhotoUploadFile() {
		return customerPhotoUploadFile;
	}

	public void setCustomerPhotoUploadFile(MultipartFile customerPhotoUploadFile) {
		this.customerPhotoUploadFile = customerPhotoUploadFile;
	}

	public Long getCustomerPhotoDocumentId() {
		return customerPhotoDocumentId;
	}

	public void setCustomerPhotoDocumentId(Long customerPhotoDocumentId) {
		this.customerPhotoDocumentId = customerPhotoDocumentId;
	}

	public String getMainPhotoFileName() {
		return mainPhotoFileName;
	}

	public void setMainPhotoFileName(String mainPhotoFileName) {
		this.mainPhotoFileName = mainPhotoFileName;
	}

	public MultipartFile getMainPhotoUploadFile() {
		return mainPhotoUploadFile;
	}

	public void setMainPhotoUploadFile(MultipartFile mainPhotoUploadFile) {
		this.mainPhotoUploadFile = mainPhotoUploadFile;
	}

	public Long getMainPhotoDocumentId() {
		return mainPhotoDocumentId;
	}

	public void setMainPhotoDocumentId(Long mainPhotoDocumentId) {
		this.mainPhotoDocumentId = mainPhotoDocumentId;
	}

	public String getMainVideoFileName() {
		return mainVideoFileName;
	}

	public void setMainVideoFileName(String mainVideoFileName) {
		this.mainVideoFileName = mainVideoFileName;
	}

	public MultipartFile getMainVideoUploadFile() {
		return mainVideoUploadFile;
	}

	public void setMainVideoUploadFile(MultipartFile mainVideoUploadFile) {
		this.mainVideoUploadFile = mainVideoUploadFile;
	}

	public Long getMainVideoDocumentId() {
		return mainVideoDocumentId;
	}

	public void setMainVideoDocumentId(Long mainVideoDocumentId) {
		this.mainVideoDocumentId = mainVideoDocumentId;
	}

	public String getVehicleTypeValue() {
		return vehicleTypeValue;
	}

	public void setVehicleTypeValue(String vehicleTypeValue) {
		this.vehicleTypeValue = vehicleTypeValue;
	}

	public BigDecimal getFinalSellPrice() {
		return finalSellPrice;
	}

	public void setFinalSellPrice(BigDecimal finalSellPrice) {
		this.finalSellPrice = finalSellPrice;
	}

	public CodeAndDescriptionDTO getTokenReceived() {
		return tokenReceived;
	}

	public void setTokenReceived(CodeAndDescriptionDTO tokenReceived) {
		this.tokenReceived = tokenReceived;
	}

	public String getTransferFileName() {
		return transferFileName;
	}

	public void setTransferFileName(String transferFileName) {
		this.transferFileName = transferFileName;
	}

	public MultipartFile getTransferUploadFile() {
		return transferUploadFile;
	}

	public void setTransferUploadFile(MultipartFile transferUploadFile) {
		this.transferUploadFile = transferUploadFile;
	}

	public Long getTransferDocumentId() {
		return transferDocumentId;
	}

	public void setTransferDocumentId(Long transferDocumentId) {
		this.transferDocumentId = transferDocumentId;
	}

	public String getNocFileName() {
		return nocFileName;
	}

	public void setNocFileName(String nocFileName) {
		this.nocFileName = nocFileName;
	}

	public MultipartFile getNocUploadFile() {
		return nocUploadFile;
	}

	public void setNocUploadFile(MultipartFile nocUploadFile) {
		this.nocUploadFile = nocUploadFile;
	}

	public Long getNocDocumentId() {
		return nocDocumentId;
	}

	public void setNocDocumentId(Long nocDocumentId) {
		this.nocDocumentId = nocDocumentId;
	}

	@Override
	public String toString() {
		return "SellCarVo [vehicleType=" + vehicleType + ", vehicleTypeValue=" + vehicleTypeValue + ", vehicleNumber="
				+ vehicleNumber + ", bodyType=" + bodyType + ", registrationDate=" + registrationDate + ", kmDriven="
				+ kmDriven + ", registrationNumber=" + registrationNumber + ", vehicleManufacturer="
				+ vehicleManufacturer + ", monthYearOfManufacture=" + monthYearOfManufacture + ", chesisNumber="
				+ chesisNumber + ", vehicleName=" + vehicleName + ", rtoLocation=" + rtoLocation + ", registrationType="
				+ registrationType + ", fuelType=" + fuelType + ", purchasedDate=" + purchasedDate + ", ownership="
				+ ownership + ", seats=" + seats + ", color=" + color + ", modelNumber=" + modelNumber
				+ ", vehiclePrice=" + vehiclePrice + ", transmission=" + transmission + ", selfPartner=" + selfPartner
				+ ", partnerName=" + partnerName + ", companyName=" + companyName + ", firstName=" + firstName
				+ ", email=" + email + ", fullAddress=" + fullAddress + ", lastName=" + lastName + ", occupation="
				+ occupation + ", areaLocation=" + areaLocation + ", mobileNumber=" + mobileNumber + ", mobileNumber2="
				+ mobileNumber2 + ", state=" + state + ", pinCode=" + pinCode + ", city=" + city + ", customerConsent="
				+ customerConsent + ", finalSellPrice=" + finalSellPrice + ", pendingLoanAmount=" + pendingLoanAmount
				+ ", tokenReceived=" + tokenReceived + ", onLoan=" + onLoan + ", onlineAmount=" + onlineAmount
				+ ", bankName=" + bankName + ", cashAmount=" + cashAmount + ", insurance=" + insurance + ", roadTax="
				+ roadTax + ", permit=" + permit + ", fitness=" + fitness + ", challan=" + challan + ", cngPassing="
				+ cngPassing + ", puc=" + puc + ", serviceStatus=" + serviceStatus + ", auditorName=" + auditorName
				+ ", insuranceStartDate=" + insuranceStartDate + ", insuranceEndDate=" + insuranceEndDate
				+ ", pucStartDate=" + pucStartDate + ", pucEndDate=" + pucEndDate + ", ptStartDate=" + ptStartDate
				+ ", ptEndDate=" + ptEndDate + ", cngStartDate=" + cngStartDate + ", cngEndDate=" + cngEndDate
				+ ", serviceStartDate=" + serviceStartDate + ", serviceEndDate=" + serviceEndDate
				+ ", roadTaxStartDate=" + roadTaxStartDate + ", roadTaxEndDate=" + roadTaxEndDate
				+ ", fitnessStartDate=" + fitnessStartDate + ", fitnessEndDate=" + fitnessEndDate
				+ ", speedGovernerStartDate=" + speedGovernerStartDate + ", speedGovernerEndDate="
				+ speedGovernerEndDate + ", permitStartDate=" + permitStartDate + ", permitEndDate=" + permitEndDate
				+ ", engineCc=" + engineCc + ", transmissionType=" + transmissionType + ", gearBox=" + gearBox
				+ ", numberOfCylinder=" + numberOfCylinder + ", fuelTypeVal=" + fuelTypeVal + ", mileageKmpl="
				+ mileageKmpl + ", fuelTankCapacity=" + fuelTankCapacity + ", oilCapacity=" + oilCapacity
				+ ", powerSteering=" + powerSteering + ", heater=" + heater + ", parkingSensor=" + parkingSensor
				+ ", luggageHook=" + luggageHook + ", powerWindowsRear=" + powerWindowsRear + ", powerWindowsFront="
				+ powerWindowsFront + ", adjustableSteering=" + adjustableSteering + ", foldableRearSeat="
				+ foldableRearSeat + ", idleTime=" + idleTime + ", accessoryPowerOutlet=" + accessoryPowerOutlet
				+ ", keylessEntry=" + keylessEntry + ", additionalFeature=" + additionalFeature + ", airConditioner="
				+ airConditioner + ", vanityMirror=" + vanityMirror + ", gearShiftIndicator=" + gearShiftIndicator
				+ ", passengerAirbag=" + passengerAirbag + ", antiLockBrakingSystem=" + antiLockBrakingSystem
				+ ", noOfAirbags=" + noOfAirbags + ", seatBeltWarning=" + seatBeltWarning + ", speedAlert=" + speedAlert
				+ ", centralLocking=" + centralLocking + ", driverAirbag=" + driverAirbag + ", doorAjarWarning="
				+ doorAjarWarning + ", speedSensingDoor=" + speedSensingDoor + ", childSafetyLock=" + childSafetyLock
				+ ", engineImmobilizer=" + engineImmobilizer + ", dayNightRearViewMirror=" + dayNightRearViewMirror
				+ ", antiTheftDevice=" + antiTheftDevice + ", antiTheftAlarm=" + antiTheftAlarm + ", rcFileName="
				+ rcFileName + ", rcUploadFile=" + rcUploadFile + ", rcDocumentId=" + rcDocumentId
				+ ", insuranceFileName=" + insuranceFileName + ", insuranceUploadFile=" + insuranceUploadFile
				+ ", insuranceDocumentId=" + insuranceDocumentId + ", pucFileName=" + pucFileName + ", pucUploadFile="
				+ pucUploadFile + ", pucDocumentId=" + pucDocumentId + ", speedGovernerFileName="
				+ speedGovernerFileName + ", speedGovernerUploadFile=" + speedGovernerUploadFile
				+ ", speedGovernerDocumentId=" + speedGovernerDocumentId + ", ptFileName=" + ptFileName
				+ ", ptUploadFile=" + ptUploadFile + ", ptDocumentId=" + ptDocumentId + ", roadTaxFileName="
				+ roadTaxFileName + ", roadTaxUploadFile=" + roadTaxUploadFile + ", roadTaxDocumentId="
				+ roadTaxDocumentId + ", fitnessFileName=" + fitnessFileName + ", fitnessUploadFile="
				+ fitnessUploadFile + ", fitnessDocumentId=" + fitnessDocumentId + ", permitFileName=" + permitFileName
				+ ", permitUploadFile=" + permitUploadFile + ", permitDocumentId=" + permitDocumentId + ", comments="
				+ comments + ", status=" + status + ", customerConsentFileName=" + customerConsentFileName
				+ ", customerConsentUploadFile=" + customerConsentUploadFile + ", customerConsentDocumentId="
				+ customerConsentDocumentId + ", customerPhotoFileName=" + customerPhotoFileName
				+ ", customerPhotoUploadFile=" + customerPhotoUploadFile + ", customerPhotoDocumentId="
				+ customerPhotoDocumentId + ", mainPhotoFileName=" + mainPhotoFileName + ", mainPhotoUploadFile="
				+ mainPhotoUploadFile + ", mainPhotoDocumentId=" + mainPhotoDocumentId + ", mainVideoFileName="
				+ mainVideoFileName + ", mainVideoUploadFile=" + mainVideoUploadFile + ", mainVideoDocumentId="
				+ mainVideoDocumentId + ", transferFileName=" + transferFileName + ", transferUploadFile="
				+ transferUploadFile + ", transferDocumentId=" + transferDocumentId + ", nocFileName=" + nocFileName
				+ ", nocUploadFile=" + nocUploadFile + ", nocDocumentId=" + nocDocumentId + ", getMobileNumber()="
				+ getMobileNumber() + ", getComments()=" + getComments() + ", getStatus()=" + getStatus()
				+ ", getVehicleType()=" + getVehicleType() + ", getVehicleNumber()=" + getVehicleNumber()
				+ ", getRegistrationDate()=" + getRegistrationDate() + ", getModelNumber()=" + getModelNumber()
				+ ", getChesisNumber()=" + getChesisNumber() + ", getOwnership()=" + getOwnership()
				+ ", getInsuranceStartDate()=" + getInsuranceStartDate() + ", getInsuranceEndDate()="
				+ getInsuranceEndDate() + ", getPucStartDate()=" + getPucStartDate() + ", getPucEndDate()="
				+ getPucEndDate() + ", getRoadTaxStartDate()=" + getRoadTaxStartDate() + ", getRoadTaxEndDate()="
				+ getRoadTaxEndDate() + ", getFitnessStartDate()=" + getFitnessStartDate() + ", getFitnessEndDate()="
				+ getFitnessEndDate() + ", getPermitStartDate()=" + getPermitStartDate() + ", getPermitEndDate()="
				+ getPermitEndDate() + ", getInsuranceFileName()=" + getInsuranceFileName()
				+ ", getInsuranceUploadFile()=" + getInsuranceUploadFile() + ", getInsuranceDocumentId()="
				+ getInsuranceDocumentId() + ", getPucFileName()=" + getPucFileName() + ", getPucUploadFile()="
				+ getPucUploadFile() + ", getPucDocumentId()=" + getPucDocumentId() + ", getRoadTaxFileName()="
				+ getRoadTaxFileName() + ", getRoadTaxUploadFile()=" + getRoadTaxUploadFile()
				+ ", getRoadTaxDocumentId()=" + getRoadTaxDocumentId() + ", getFitnessFileName()="
				+ getFitnessFileName() + ", getFitnessUploadFile()=" + getFitnessUploadFile()
				+ ", getFitnessDocumentId()=" + getFitnessDocumentId() + ", getPermitFileName()=" + getPermitFileName()
				+ ", getPermitUploadFile()=" + getPermitUploadFile() + ", getPermitDocumentId()="
				+ getPermitDocumentId() + ", getRegistrationNumber()=" + getRegistrationNumber()
				+ ", getVehicleManufacturer()=" + getVehicleManufacturer() + ", getBodyType()=" + getBodyType()
				+ ", getSeats()=" + getSeats() + ", getVehicleName()=" + getVehicleName() + ", getColor()=" + getColor()
				+ ", getMonthYearOfManufacture()=" + getMonthYearOfManufacture() + ", getFuelType()=" + getFuelType()
				+ ", getTransmission()=" + getTransmission() + ", getRegistrationType()=" + getRegistrationType()
				+ ", getKmDriven()=" + getKmDriven() + ", getRtoLocation()=" + getRtoLocation() + ", getPartnerName()="
				+ getPartnerName() + ", getCompanyName()=" + getCompanyName() + ", getSelfPartner()=" + getSelfPartner()
				+ ", getPurchasedDate()=" + getPurchasedDate() + ", getOnLoan()=" + getOnLoan() + ", getOnlineAmount()="
				+ getOnlineAmount() + ", getVehiclePrice()=" + getVehiclePrice() + ", getCashAmount()="
				+ getCashAmount() + ", getPendingLoanAmount()=" + getPendingLoanAmount() + ", getBankName()="
				+ getBankName() + ", getFirstName()=" + getFirstName() + ", getEmail()=" + getEmail()
				+ ", getFullAddress()=" + getFullAddress() + ", getLastName()=" + getLastName() + ", getAreaLocation()="
				+ getAreaLocation() + ", getPinCode()=" + getPinCode() + ", getCity()=" + getCity()
				+ ", getOccupation()=" + getOccupation() + ", getState()=" + getState() + ", getCustomerConsent()="
				+ getCustomerConsent() + ", getMobileNumber2()=" + getMobileNumber2() + ", getInsurance()="
				+ getInsurance() + ", getRoadTax()=" + getRoadTax() + ", getPermit()=" + getPermit() + ", getFitness()="
				+ getFitness() + ", getChallan()=" + getChallan() + ", getCngPassing()=" + getCngPassing()
				+ ", getPuc()=" + getPuc() + ", getServiceStatus()=" + getServiceStatus() + ", getTransmissionType()="
				+ getTransmissionType() + ", getHeater()=" + getHeater() + ", getParkingSensor()=" + getParkingSensor()
				+ ", getLuggageHook()=" + getLuggageHook() + ", getAdjustableSteering()=" + getAdjustableSteering()
				+ ", getFoldableRearSeat()=" + getFoldableRearSeat() + ", getIdleTime()=" + getIdleTime()
				+ ", getAccessoryPowerOutlet()=" + getAccessoryPowerOutlet() + ", getKeylessEntry()="
				+ getKeylessEntry() + ", getVanityMirror()=" + getVanityMirror() + ", getGearShiftIndicator()="
				+ getGearShiftIndicator() + ", getPassengerAirbag()=" + getPassengerAirbag()
				+ ", getAntiLockBrakingSystem()=" + getAntiLockBrakingSystem() + ", getSeatBeltWarning()="
				+ getSeatBeltWarning() + ", getSpeedAlert()=" + getSpeedAlert() + ", getDriverAirbag()="
				+ getDriverAirbag() + ", getDoorAjarWarning()=" + getDoorAjarWarning() + ", getSpeedSensingDoor()="
				+ getSpeedSensingDoor() + ", getChildSafetyLock()=" + getChildSafetyLock()
				+ ", getDayNightRearViewMirror()=" + getDayNightRearViewMirror() + ", getEngineImmobilizer()="
				+ getEngineImmobilizer() + ", getAntiTheftDevice()=" + getAntiTheftDevice() + ", getAntiTheftAlarm()="
				+ getAntiTheftAlarm() + ", getNumberOfCylinder()=" + getNumberOfCylinder() + ", getPowerSteering()="
				+ getPowerSteering() + ", getPowerWindowsRear()=" + getPowerWindowsRear() + ", getPowerWindowsFront()="
				+ getPowerWindowsFront() + ", getAdditionalFeature()=" + getAdditionalFeature()
				+ ", getAirConditioner()=" + getAirConditioner() + ", getNoOfAirbags()=" + getNoOfAirbags()
				+ ", getCentralLocking()=" + getCentralLocking() + ", getAuditorName()=" + getAuditorName()
				+ ", getEngineCc()=" + getEngineCc() + ", getGearBox()=" + getGearBox() + ", getFuelTypeVal()="
				+ getFuelTypeVal() + ", getMileageKmpl()=" + getMileageKmpl() + ", getFuelTankCapacity()="
				+ getFuelTankCapacity() + ", getOilCapacity()=" + getOilCapacity() + ", getPtStartDate()="
				+ getPtStartDate() + ", getPtEndDate()=" + getPtEndDate() + ", getServiceStartDate()="
				+ getServiceStartDate() + ", getServiceEndDate()=" + getServiceEndDate() + ", getCngStartDate()="
				+ getCngStartDate() + ", getCngEndDate()=" + getCngEndDate() + ", getSpeedGovernerStartDate()="
				+ getSpeedGovernerStartDate() + ", getSpeedGovernerEndDate()=" + getSpeedGovernerEndDate()
				+ ", getRcFileName()=" + getRcFileName() + ", getRcUploadFile()=" + getRcUploadFile()
				+ ", getRcDocumentId()=" + getRcDocumentId() + ", getSpeedGovernerFileName()="
				+ getSpeedGovernerFileName() + ", getSpeedGovernerUploadFile()=" + getSpeedGovernerUploadFile()
				+ ", getSpeedGovernerDocumentId()=" + getSpeedGovernerDocumentId() + ", getPtFileName()="
				+ getPtFileName() + ", getPtUploadFile()=" + getPtUploadFile() + ", getPtDocumentId()="
				+ getPtDocumentId() + ", getCustomerConsentFileName()=" + getCustomerConsentFileName()
				+ ", getCustomerConsentUploadFile()=" + getCustomerConsentUploadFile()
				+ ", getCustomerConsentDocumentId()=" + getCustomerConsentDocumentId() + ", getCustomerPhotoFileName()="
				+ getCustomerPhotoFileName() + ", getCustomerPhotoUploadFile()=" + getCustomerPhotoUploadFile()
				+ ", getCustomerPhotoDocumentId()=" + getCustomerPhotoDocumentId() + ", getMainPhotoFileName()="
				+ getMainPhotoFileName() + ", getMainPhotoUploadFile()=" + getMainPhotoUploadFile()
				+ ", getMainPhotoDocumentId()=" + getMainPhotoDocumentId() + ", getMainVideoFileName()="
				+ getMainVideoFileName() + ", getMainVideoUploadFile()=" + getMainVideoUploadFile()
				+ ", getMainVideoDocumentId()=" + getMainVideoDocumentId() + ", getVehicleTypeValue()="
				+ getVehicleTypeValue() + ", getFinalSellPrice()=" + getFinalSellPrice() + ", getTokenReceived()="
				+ getTokenReceived() + ", getTransferFileName()=" + getTransferFileName() + ", getTransferUploadFile()="
				+ getTransferUploadFile() + ", getTransferDocumentId()=" + getTransferDocumentId()
				+ ", getNocFileName()=" + getNocFileName() + ", getNocUploadFile()=" + getNocUploadFile()
				+ ", getNocDocumentId()=" + getNocDocumentId() + ", getExtras()=" + getExtras()
				+ ", getAadharFileName()=" + getAadharFileName() + ", getAadharUploadFile()=" + getAadharUploadFile()
				+ ", getAadharDocumentId()=" + getAadharDocumentId() + ", getPanFileName()=" + getPanFileName()
				+ ", getPanUploadFile()=" + getPanUploadFile() + ", getPanDocumentId()=" + getPanDocumentId()
				+ ", getDlFileName()=" + getDlFileName() + ", getDlUploadFile()=" + getDlUploadFile()
				+ ", getDlDocumentId()=" + getDlDocumentId() + ", getBillFileName()=" + getBillFileName()
				+ ", getBillUploadFile()=" + getBillUploadFile() + ", getBillDocumentId()=" + getBillDocumentId()
				+ ", getOtherFileName()=" + getOtherFileName() + ", getOtherUploadFile()=" + getOtherUploadFile()
				+ ", getOtherDocumentId()=" + getOtherDocumentId() + ", getGhumastaFileName()=" + getGhumastaFileName()
				+ ", getGhumastaUploadFile()=" + getGhumastaUploadFile() + ", getGhumastaDocumentId()="
				+ getGhumastaDocumentId() + ", getAdvPayRecpFileName()=" + getAdvPayRecpFileName()
				+ ", getAdvPayRecpUploadFile()=" + getAdvPayRecpUploadFile() + ", getAdvPayRecpDocumentId()="
				+ getAdvPayRecpDocumentId() + ", getFullPayRecpFileName()=" + getFullPayRecpFileName()
				+ ", getFullPayRecpUploadFile()=" + getFullPayRecpUploadFile() + ", getFullPayRecpDocumentId()="
				+ getFullPayRecpDocumentId() + ", getId()=" + getId() + ", getReminder()=" + getReminder()
				+ ", getReminderDate()=" + getReminderDate() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}

}
