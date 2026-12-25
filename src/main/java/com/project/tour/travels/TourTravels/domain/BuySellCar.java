package com.project.tour.travels.TourTravels.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Version;

@Entity
@Table(name = "INF_BUY_SELL_CAR")
//@SequenceGenerator(initialValue = 1, allocationSize = 1, name = "buysellgen", sequenceName = "INF_BUY_SELL_CAR_SEQ")
//@Cache(region = "baseDomainCache", usage = CacheConcurrencyStrategy.READ_ONLY)
public class BuySellCar extends AbstractEntity {

	private static final long serialVersionUID = -2600136362917470259L;

	@Version
	@Column(name = "VERSION", nullable = false)
	private Long version;

	@Column(name = "REGISTER_TYPE", nullable = false)
	private String registerType;

	@OneToOne
	@JoinColumn(name = "VEHICLE_TYPE_ID", nullable = false)
	private ConfigurationValue vehicleType;

	@Column(name = "REGISTRATION_NUMBER")
	private String registrationNumber;

	@OneToOne
	@JoinColumn(name = "VEHICLE_MANUFACTURER_ID")
	private ConfigurationValue vehicleManufacturer;
	@OneToOne
	@JoinColumn(name = "BODY_TYPE_ID")
	private ConfigurationValue bodyType;
	@OneToOne
	@JoinColumn(name = "SEATS_ID")
	private ConfigurationValue seats;
	@OneToOne
	@JoinColumn(name = "VEHICLE_NAME_ID")
	private ConfigurationValue vehicleName;

	@Column(name = "COLOR")
	private String color;

	@Column(name = "MONTH_YEAR_MANUFACTURED")
	private String monthYearOfManufacture;

	@OneToOne
	@JoinColumn(name = "FUEL_TYPE_ID")
	private ConfigurationValue fuelType;

	@Column(name = "TRANSMISSION")
	private String transmission;

	@OneToOne
	@JoinColumn(name = "REGISTRATION_TYPE_ID")
	private ConfigurationValue registrationType;

	@Column(name = "KM_DRIVEN")
	private BigDecimal kmDriven;

	@Column(name = "RTO_LOCATION")
	private String rtoLocation;

	@Column(name = "PARTNER_NAME")
	private String partnerName;

	@Column(name = "COMPANY_NAME")
	private String companyName;

	@OneToOne
	@JoinColumn(name = "SELF_PARTNER_ID")
	private ConfigurationValue selfPartner;

	@Column(name = "PURCHASED_DATE")
	private LocalDate purchasedDate;

	@OneToOne
	@JoinColumn(name = "ON_LOAN_ID")
	private ConfigurationValue onLoan;

	@Column(name = "ONLINE_AMOUNT")
	private BigDecimal onlineAmount;

	@Column(name = "VEHICLE_PRICE")
	private BigDecimal vehiclePrice;

	@Column(name = "CASH_AMOUNT")
	private BigDecimal cashAmount;

	@Column(name = "ASKING_PRICE")
	private BigDecimal askingPrice;

	@Column(name = "FINAL_SELL_PRICE")
	private BigDecimal finalSellPrice;

	@Column(name = "PENDING_LOAN_AMOUNT")
	private BigDecimal pendingLoanAmount;

	@Column(name = "FINAL_BUY_PRICE")
	private BigDecimal finalBuyPrice;

	@OneToOne
	@JoinColumn(name = "TOKEN_RECEIVED_ID")
	private ConfigurationValue tokenReceived;
	@OneToOne
	@JoinColumn(name = "BANK_NAME_ID")
	private ConfigurationValue bankName;

	@OneToOne
	@JoinColumn(name = "BUYING_FOR_ID")
	private ConfigurationValue buyingFor;

	@OneToOne
	@JoinColumn(name = "NEGOTIABLE_ID")
	private ConfigurationValue negotiable;

	@Column(name = "FIRST_NAME")
	private String firstName;

	@Column(name = "EMAIL")
	private String email;

	@Column(name = "FULL_ADDRESS")
	private String fullAddress;

	@Column(name = "LAST_NAME")
	private String lastName;

	@Column(name = "AREA_LOCATION")
	private String areaLocation;

	@Column(name = "PIN_CODE")
	private String pinCode;

	@Column(name = "CITY")
	private String city;

	@OneToOne
	@JoinColumn(name = "OCCUPATION_ID")
	private ConfigurationValue occupation;

	@OneToOne
	@JoinColumn(name = "STATE_ID")
	private ConfigurationValue state;

	@OneToOne
	@JoinColumn(name = "CUSTOMER_CONSENT_ID")
	private ConfigurationValue customerConsent;

	@Column(name = "MOBILE_NUMBER2")
	private String mobileNumber2;

	@OneToOne
	@JoinColumn(name = "INSURANCE_ID")
	private ConfigurationValue insurance;

	@OneToOne
	@JoinColumn(name = "ROAD_TAX_ID")
	private ConfigurationValue roadTax;

	@OneToOne
	@JoinColumn(name = "PERMIT_ID")
	private ConfigurationValue permit;

	@OneToOne
	@JoinColumn(name = "FITNESS_ID")
	private ConfigurationValue fitness;

	@OneToOne
	@JoinColumn(name = "CHALLAN_ID")
	private ConfigurationValue challan;

	@OneToOne
	@JoinColumn(name = "CNG_PASSING_ID")
	private ConfigurationValue cngPassing;

	@OneToOne
	@JoinColumn(name = "PUC_ID")
	private ConfigurationValue puc;

	@OneToOne
	@JoinColumn(name = "SERVICE_STATUS_ID")
	private ConfigurationValue serviceStatus;

	@OneToOne
	@JoinColumn(name = "TRANSMISSION_TYPE_ID")
	private ConfigurationValue transmissionType;

	@OneToOne
	@JoinColumn(name = "HEATER_ID")
	private ConfigurationValue heater;

	@OneToOne
	@JoinColumn(name = "PARKING_SENSOR_ID")
	private ConfigurationValue parkingSensor;

	@OneToOne
	@JoinColumn(name = "LUGGAGE_HOOK_ID")
	private ConfigurationValue luggageHook;

	@OneToOne
	@JoinColumn(name = "ADJUST_STEER_ID")
	private ConfigurationValue adjustableSteering;

	@OneToOne
	@JoinColumn(name = "FOLD_REAR_SEAT_ID")
	private ConfigurationValue foldableRearSeat;

	@OneToOne
	@JoinColumn(name = "IDLE_TIME_ID")
	private ConfigurationValue idleTime;

	@OneToOne
	@JoinColumn(name = "ACCESORY_POWER_OUTLET_ID")
	private ConfigurationValue accessoryPowerOutlet;

	@OneToOne
	@JoinColumn(name = "KEYLESS_ENTRY_ID")
	private ConfigurationValue keylessEntry;

	@OneToOne
	@JoinColumn(name = "VANITY_MIRROR_ID")
	private ConfigurationValue vanityMirror;

	@OneToOne
	@JoinColumn(name = "GEAR_SHIFT_ID")
	private ConfigurationValue gearShiftIndicator;

	@OneToOne
	@JoinColumn(name = "AIRBAG_ID")
	private ConfigurationValue passengerAirbag;

	@OneToOne
	@JoinColumn(name = "ANTILOCK_BREAK_ID")
	private ConfigurationValue antiLockBrakingSystem;

	@OneToOne
	@JoinColumn(name = "SEATBELT_WARNING_ID")
	private ConfigurationValue seatBeltWarning;

	@OneToOne
	@JoinColumn(name = "SPEED_ALERT_ID")
	private ConfigurationValue speedAlert;

	@OneToOne
	@JoinColumn(name = "DRIVEN_AIRBAG_ID")
	private ConfigurationValue driverAirbag;

	@OneToOne
	@JoinColumn(name = "DOOR_AJAR_WARNING_ID")
	private ConfigurationValue doorAjarWarning;

	@OneToOne
	@JoinColumn(name = "SPEED_SENSING_DOOR_ID")
	private ConfigurationValue speedSensingDoor;

	@OneToOne
	@JoinColumn(name = "CHILD_SAFETY_LOCK_ID")
	private ConfigurationValue childSafetyLock;

	@OneToOne
	@JoinColumn(name = "DAYNIGHT_REARVIEW_MIRROR_ID")
	private ConfigurationValue dayNightRearViewMirror;

	@OneToOne
	@JoinColumn(name = "ENGINE_IMMOBILIZER_ID")
	private ConfigurationValue engineImmobilizer;

	@OneToOne
	@JoinColumn(name = "ANTITHEFT_DEVICE_ID")
	private ConfigurationValue antiTheftDevice;

	@Column(name = "ANTI_THEFT_ALARM")
	private String antiTheftAlarm;

	@Column(name = "NO_OF_CYLINDER")
	private BigDecimal numberOfCylinder;

	@Column(name = "POWER_STEERING")
	private String powerSteering;

	@Column(name = "POWER_WINDOWS_REAR")
	private String powerWindowsRear;

	@Column(name = "POWER_WINDOWS_FRONT")
	private String powerWindowsFront;

	@Column(name = "ADDITIONAL_FEATURE")
	private String additionalFeature;

	@Column(name = "NO_OF_AC")
	private BigDecimal airConditioner;

	@Column(name = "NO_OF_AIRBAG")
	private BigDecimal noOfAirbags;

	@Column(name = "CENTRAL_LOCKING")
	private String centralLocking;

	@Column(name = "AUDITOR_NAME")
	private String auditorName;

	@Column(name = "ENGINE_CC")
	private String engineCc;

	@Column(name = "GEAR_BOX")
	private String gearBox;

	@Column(name = "FUEL_TYPE_VAL")
	private String fuelTypeVal;

	@Column(name = "MILEAGE_KMPL")
	private String mileageKmpl;

	@Column(name = "FUEL_TANK_CAPACITY")
	private String fuelTankCapacity;

	@Column(name = "OIL_CAPACITY")
	private BigDecimal oilCapacity;

	@Column(name = "PT_START_DATE")
	private LocalDate ptStartDate;

	@Column(name = "PT_END_DATE")
	private LocalDate ptEndDate;

	@Column(name = "SERVICE_START_DATE")
	private LocalDate serviceStartDate;

	@Column(name = "SERVICE_END_DATE")
	private LocalDate serviceEndDate;

	@Column(name = "CNG_START_DATE")
	private LocalDate cngStartDate;

	@Column(name = "CNG_END_DATE")
	private LocalDate cngEndDate;

	@Column(name = "SPEED_GOVERN_START_DATE")
	private LocalDate speedGovernerStartDate;

	@Column(name = "SPEED_GOVERN_END_DATE")
	private LocalDate speedGovernerEndDate;

	@OneToOne
	@JoinColumn(name = "RC_ID")
	private DocumentDetail rcDocumentId;

	@OneToOne
	@JoinColumn(name = "SPEED_GOVERNER_ID")
	private DocumentDetail speedGovernerDocumentId;

	@OneToOne
	@JoinColumn(name = "PT_ID")
	private DocumentDetail ptDocumentId;

	@OneToOne
	@JoinColumn(name = "CUSTOMER_CONSENT_DOC_ID")
	private DocumentDetail customerConsentDocumentId;

	@OneToOne
	@JoinColumn(name = "CUSTOMER_PHOTO_ID")
	private DocumentDetail customerPhotoDocumentId;

	@OneToOne
	@JoinColumn(name = "MAIN_PHOTO_ID")
	private DocumentDetail mainPhotoDocumentId;

	@OneToOne
	@JoinColumn(name = "MAIN_VIDEO_ID")
	private DocumentDetail mainVideoDocumentId;

	@Column(name = "MOBILE_NUMBER", nullable = false)
	private String mobileNumber;

	@Column(name = "VEHICLE_NUMBER", nullable = false)
	private String vehicleNumber;

	@Column(name = "REGISTRATION_DATE")
	private LocalDate registrationDate;

	@Column(name = "CREATED_DATE")
	private LocalDateTime createdDate = LocalDateTime.now();

	@Column(name = "MODIFIED_DATE")
	private LocalDateTime modifiedDate;

	@Column(name = "CREATED_BY", nullable = false)
	private Long createdBy;

	@Column(name = "MODIFIED_BY")
	private Long modifiedBy;

	@OneToOne
	@JoinColumn(name = "STATUS_ID", nullable = false)
	private ConfigurationValue status;

	@Column(name = "MODEL_NUMBER")
	private String modelNumber;

	@Column(name = "CHESIS_NUMBER")
	private String chesisNumber;

	@OneToOne
	@JoinColumn(name = "OWNERSHIP_ID")
	private ConfigurationValue ownership;

	@Column(name = "INSURANCE_START_DATE")
	private LocalDate insuranceStartDate;

	@Column(name = "INSURANCE_END_DATE")
	private LocalDate insuranceEndDate;

	@Column(name = "PUC_START_DATE")
	private LocalDate pucStartDate;

	@Column(name = "PUC_END_DATE")
	private LocalDate pucEndDate;

	@Column(name = "ROAD_TAX_START_DATE")
	private LocalDate roadTaxStartDate;

	@Column(name = "ROAD_TAX_END_DATE")
	private LocalDate roadTaxEndDate;

	@Column(name = "FITNESS_START_DATE")
	private LocalDate fitnessStartDate;

	@Column(name = "FITNESS_END_DATE")
	private LocalDate fitnessEndDate;

	@Column(name = "PERMIT_START_DATE")
	private LocalDate permitStartDate;

	@Column(name = "PERMIT_END_DATE")
	private LocalDate permitEndDate;

	@OneToOne
	@JoinColumn(name = "INSURANCE_DOCUMENT_ID")
	private DocumentDetail insuranceDocumentId;

	@OneToOne
	@JoinColumn(name = "PUC_DOCUMENT_ID")
	private DocumentDetail pucDocumentId;

	@OneToOne
	@JoinColumn(name = "ROAD_TAX_DOCUMENT_ID")
	private DocumentDetail roadTaxDocumentId;

	@OneToOne
	@JoinColumn(name = "FITNESS_DOCUMENT_ID")
	private DocumentDetail fitnessDocumentId;

	@OneToOne
	@JoinColumn(name = "AADHAR_ID")
	private DocumentDetail aadharDocumentId;

	@OneToOne
	@JoinColumn(name = "PAN_ID")
	private DocumentDetail panDocumentId;

	@Column(name = "COMMENTS")
	private String comments;

	@OneToOne
	@JoinColumn(name = "PERMIT_DOCUMENT_ID")
	private DocumentDetail permitDocumentId;

	@Column(name = "REMINDER_REQUIRED")
	private String reminderRequired;

	@Column(name = "REMINDER_DATE")
	private LocalDate reminderDate;

	@OneToOne
	@JoinColumn(name = "OTHER_DOCUMENT_ID")
	private DocumentDetail otherDocumentId;

	@OneToOne
	@JoinColumn(name = "NOC_ID")
	private DocumentDetail nocDocumentId;

	@OneToOne
	@JoinColumn(name = "TRANSFER_DOCUMENT_ID")
	private DocumentDetail transferDocumentId;

	@OneToMany(mappedBy = "buySellCarPhotos", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<DocumentDetail> photos = new ArrayList<>();

	public List<DocumentDetail> getPhotos() {
		return photos;
	}

	public void setPhotos(List<DocumentDetail> photos) {
		this.photos = photos;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

	public Long getVersion() {
		return version;
	}

	public void setVersion(Long version) {
		this.version = version;
	}

	public LocalDateTime getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(LocalDateTime modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public Long getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}

	public Long getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(Long modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public ConfigurationValue getStatus() {
		return status;
	}

	public void setStatus(ConfigurationValue status) {
		this.status = status;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public ConfigurationValue getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(ConfigurationValue vehicleType) {
		this.vehicleType = vehicleType;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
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

	public ConfigurationValue getOwnership() {
		return ownership;
	}

	public void setOwnership(ConfigurationValue ownership) {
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

	public DocumentDetail getInsuranceDocumentId() {
		return insuranceDocumentId;
	}

	public void setInsuranceDocumentId(DocumentDetail insuranceDocumentId) {
		this.insuranceDocumentId = insuranceDocumentId;
	}

	public DocumentDetail getPucDocumentId() {
		return pucDocumentId;
	}

	public void setPucDocumentId(DocumentDetail pucDocumentId) {
		this.pucDocumentId = pucDocumentId;
	}

	public DocumentDetail getRoadTaxDocumentId() {
		return roadTaxDocumentId;
	}

	public void setRoadTaxDocumentId(DocumentDetail roadTaxDocumentId) {
		this.roadTaxDocumentId = roadTaxDocumentId;
	}

	public DocumentDetail getFitnessDocumentId() {
		return fitnessDocumentId;
	}

	public void setFitnessDocumentId(DocumentDetail fitnessDocumentId) {
		this.fitnessDocumentId = fitnessDocumentId;
	}

	public DocumentDetail getPermitDocumentId() {
		return permitDocumentId;
	}

	public void setPermitDocumentId(DocumentDetail permitDocumentId) {
		this.permitDocumentId = permitDocumentId;
	}

	public DocumentDetail getAadharDocumentId() {
		return aadharDocumentId;
	}

	public void setAadharDocumentId(DocumentDetail aadharDocumentId) {
		this.aadharDocumentId = aadharDocumentId;
	}

	public String getReminderRequired() {
		return reminderRequired;
	}

	public void setReminderRequired(String reminderRequired) {
		this.reminderRequired = reminderRequired;
	}

	public LocalDate getReminderDate() {
		return reminderDate;
	}

	public void setReminderDate(LocalDate reminderDate) {
		this.reminderDate = reminderDate;
	}

	public String getRegisterType() {
		return registerType;
	}

	public void setRegisterType(String registerType) {
		this.registerType = registerType;
	}

	public String getRegistrationNumber() {
		return registrationNumber;
	}

	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}

	public ConfigurationValue getVehicleManufacturer() {
		return vehicleManufacturer;
	}

	public void setVehicleManufacturer(ConfigurationValue vehicleManufacturer) {
		this.vehicleManufacturer = vehicleManufacturer;
	}

	public ConfigurationValue getBodyType() {
		return bodyType;
	}

	public void setBodyType(ConfigurationValue bodyType) {
		this.bodyType = bodyType;
	}

	public ConfigurationValue getSeats() {
		return seats;
	}

	public void setSeats(ConfigurationValue seats) {
		this.seats = seats;
	}

	public ConfigurationValue getVehicleName() {
		return vehicleName;
	}

	public void setVehicleName(ConfigurationValue vehicleName) {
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

	public ConfigurationValue getFuelType() {
		return fuelType;
	}

	public void setFuelType(ConfigurationValue fuelType) {
		this.fuelType = fuelType;
	}

	public String getTransmission() {
		return transmission;
	}

	public void setTransmission(String transmission) {
		this.transmission = transmission;
	}

	public ConfigurationValue getRegistrationType() {
		return registrationType;
	}

	public void setRegistrationType(ConfigurationValue registrationType) {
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

	public ConfigurationValue getSelfPartner() {
		return selfPartner;
	}

	public void setSelfPartner(ConfigurationValue selfPartner) {
		this.selfPartner = selfPartner;
	}

	public LocalDate getPurchasedDate() {
		return purchasedDate;
	}

	public void setPurchasedDate(LocalDate purchasedDate) {
		this.purchasedDate = purchasedDate;
	}

	public ConfigurationValue getOnLoan() {
		return onLoan;
	}

	public void setOnLoan(ConfigurationValue onLoan) {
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

	public BigDecimal getAskingPrice() {
		return askingPrice;
	}

	public void setAskingPrice(BigDecimal askingPrice) {
		this.askingPrice = askingPrice;
	}

	public BigDecimal getPendingLoanAmount() {
		return pendingLoanAmount;
	}

	public void setPendingLoanAmount(BigDecimal pendingLoanAmount) {
		this.pendingLoanAmount = pendingLoanAmount;
	}

	public BigDecimal getFinalBuyPrice() {
		return finalBuyPrice;
	}

	public void setFinalBuyPrice(BigDecimal finalBuyPrice) {
		this.finalBuyPrice = finalBuyPrice;
	}

	public ConfigurationValue getBankName() {
		return bankName;
	}

	public void setBankName(ConfigurationValue bankName) {
		this.bankName = bankName;
	}

	public ConfigurationValue getBuyingFor() {
		return buyingFor;
	}

	public void setBuyingFor(ConfigurationValue buyingFor) {
		this.buyingFor = buyingFor;
	}

	public ConfigurationValue getNegotiable() {
		return negotiable;
	}

	public void setNegotiable(ConfigurationValue negotiable) {
		this.negotiable = negotiable;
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

	public ConfigurationValue getOccupation() {
		return occupation;
	}

	public void setOccupation(ConfigurationValue occupation) {
		this.occupation = occupation;
	}

	public ConfigurationValue getState() {
		return state;
	}

	public void setState(ConfigurationValue state) {
		this.state = state;
	}

	public ConfigurationValue getCustomerConsent() {
		return customerConsent;
	}

	public void setCustomerConsent(ConfigurationValue customerConsent) {
		this.customerConsent = customerConsent;
	}

	public String getMobileNumber2() {
		return mobileNumber2;
	}

	public void setMobileNumber2(String mobileNumber2) {
		this.mobileNumber2 = mobileNumber2;
	}

	public ConfigurationValue getInsurance() {
		return insurance;
	}

	public void setInsurance(ConfigurationValue insurance) {
		this.insurance = insurance;
	}

	public ConfigurationValue getRoadTax() {
		return roadTax;
	}

	public void setRoadTax(ConfigurationValue roadTax) {
		this.roadTax = roadTax;
	}

	public ConfigurationValue getPermit() {
		return permit;
	}

	public void setPermit(ConfigurationValue permit) {
		this.permit = permit;
	}

	public ConfigurationValue getFitness() {
		return fitness;
	}

	public void setFitness(ConfigurationValue fitness) {
		this.fitness = fitness;
	}

	public ConfigurationValue getChallan() {
		return challan;
	}

	public void setChallan(ConfigurationValue challan) {
		this.challan = challan;
	}

	public ConfigurationValue getCngPassing() {
		return cngPassing;
	}

	public void setCngPassing(ConfigurationValue cngPassing) {
		this.cngPassing = cngPassing;
	}

	public ConfigurationValue getPuc() {
		return puc;
	}

	public void setPuc(ConfigurationValue puc) {
		this.puc = puc;
	}

	public ConfigurationValue getServiceStatus() {
		return serviceStatus;
	}

	public void setServiceStatus(ConfigurationValue serviceStatus) {
		this.serviceStatus = serviceStatus;
	}

	public ConfigurationValue getTransmissionType() {
		return transmissionType;
	}

	public void setTransmissionType(ConfigurationValue transmissionType) {
		this.transmissionType = transmissionType;
	}

	public ConfigurationValue getHeater() {
		return heater;
	}

	public void setHeater(ConfigurationValue heater) {
		this.heater = heater;
	}

	public ConfigurationValue getParkingSensor() {
		return parkingSensor;
	}

	public void setParkingSensor(ConfigurationValue parkingSensor) {
		this.parkingSensor = parkingSensor;
	}

	public ConfigurationValue getLuggageHook() {
		return luggageHook;
	}

	public void setLuggageHook(ConfigurationValue luggageHook) {
		this.luggageHook = luggageHook;
	}

	public ConfigurationValue getAdjustableSteering() {
		return adjustableSteering;
	}

	public void setAdjustableSteering(ConfigurationValue adjustableSteering) {
		this.adjustableSteering = adjustableSteering;
	}

	public ConfigurationValue getFoldableRearSeat() {
		return foldableRearSeat;
	}

	public void setFoldableRearSeat(ConfigurationValue foldableRearSeat) {
		this.foldableRearSeat = foldableRearSeat;
	}

	public ConfigurationValue getIdleTime() {
		return idleTime;
	}

	public void setIdleTime(ConfigurationValue idleTime) {
		this.idleTime = idleTime;
	}

	public ConfigurationValue getAccessoryPowerOutlet() {
		return accessoryPowerOutlet;
	}

	public void setAccessoryPowerOutlet(ConfigurationValue accessoryPowerOutlet) {
		this.accessoryPowerOutlet = accessoryPowerOutlet;
	}

	public ConfigurationValue getKeylessEntry() {
		return keylessEntry;
	}

	public void setKeylessEntry(ConfigurationValue keylessEntry) {
		this.keylessEntry = keylessEntry;
	}

	public ConfigurationValue getVanityMirror() {
		return vanityMirror;
	}

	public void setVanityMirror(ConfigurationValue vanityMirror) {
		this.vanityMirror = vanityMirror;
	}

	public ConfigurationValue getGearShiftIndicator() {
		return gearShiftIndicator;
	}

	public void setGearShiftIndicator(ConfigurationValue gearShiftIndicator) {
		this.gearShiftIndicator = gearShiftIndicator;
	}

	public ConfigurationValue getPassengerAirbag() {
		return passengerAirbag;
	}

	public void setPassengerAirbag(ConfigurationValue passengerAirbag) {
		this.passengerAirbag = passengerAirbag;
	}

	public ConfigurationValue getAntiLockBrakingSystem() {
		return antiLockBrakingSystem;
	}

	public void setAntiLockBrakingSystem(ConfigurationValue antiLockBrakingSystem) {
		this.antiLockBrakingSystem = antiLockBrakingSystem;
	}

	public ConfigurationValue getSeatBeltWarning() {
		return seatBeltWarning;
	}

	public void setSeatBeltWarning(ConfigurationValue seatBeltWarning) {
		this.seatBeltWarning = seatBeltWarning;
	}

	public ConfigurationValue getSpeedAlert() {
		return speedAlert;
	}

	public void setSpeedAlert(ConfigurationValue speedAlert) {
		this.speedAlert = speedAlert;
	}

	public ConfigurationValue getDriverAirbag() {
		return driverAirbag;
	}

	public void setDriverAirbag(ConfigurationValue driverAirbag) {
		this.driverAirbag = driverAirbag;
	}

	public ConfigurationValue getDoorAjarWarning() {
		return doorAjarWarning;
	}

	public void setDoorAjarWarning(ConfigurationValue doorAjarWarning) {
		this.doorAjarWarning = doorAjarWarning;
	}

	public ConfigurationValue getSpeedSensingDoor() {
		return speedSensingDoor;
	}

	public void setSpeedSensingDoor(ConfigurationValue speedSensingDoor) {
		this.speedSensingDoor = speedSensingDoor;
	}

	public ConfigurationValue getChildSafetyLock() {
		return childSafetyLock;
	}

	public void setChildSafetyLock(ConfigurationValue childSafetyLock) {
		this.childSafetyLock = childSafetyLock;
	}

	public ConfigurationValue getDayNightRearViewMirror() {
		return dayNightRearViewMirror;
	}

	public void setDayNightRearViewMirror(ConfigurationValue dayNightRearViewMirror) {
		this.dayNightRearViewMirror = dayNightRearViewMirror;
	}

	public ConfigurationValue getEngineImmobilizer() {
		return engineImmobilizer;
	}

	public void setEngineImmobilizer(ConfigurationValue engineImmobilizer) {
		this.engineImmobilizer = engineImmobilizer;
	}

	public ConfigurationValue getAntiTheftDevice() {
		return antiTheftDevice;
	}

	public void setAntiTheftDevice(ConfigurationValue antiTheftDevice) {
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

	public DocumentDetail getRcDocumentId() {
		return rcDocumentId;
	}

	public void setRcDocumentId(DocumentDetail rcDocumentId) {
		this.rcDocumentId = rcDocumentId;
	}

	public DocumentDetail getSpeedGovernerDocumentId() {
		return speedGovernerDocumentId;
	}

	public void setSpeedGovernerDocumentId(DocumentDetail speedGovernerDocumentId) {
		this.speedGovernerDocumentId = speedGovernerDocumentId;
	}

	public DocumentDetail getPtDocumentId() {
		return ptDocumentId;
	}

	public void setPtDocumentId(DocumentDetail ptDocumentId) {
		this.ptDocumentId = ptDocumentId;
	}

	public DocumentDetail getCustomerConsentDocumentId() {
		return customerConsentDocumentId;
	}

	public void setCustomerConsentDocumentId(DocumentDetail customerConsentDocumentId) {
		this.customerConsentDocumentId = customerConsentDocumentId;
	}

	public DocumentDetail getCustomerPhotoDocumentId() {
		return customerPhotoDocumentId;
	}

	public void setCustomerPhotoDocumentId(DocumentDetail customerPhotoDocumentId) {
		this.customerPhotoDocumentId = customerPhotoDocumentId;
	}

	public DocumentDetail getMainPhotoDocumentId() {
		return mainPhotoDocumentId;
	}

	public void setMainPhotoDocumentId(DocumentDetail mainPhotoDocumentId) {
		this.mainPhotoDocumentId = mainPhotoDocumentId;
	}

	public DocumentDetail getMainVideoDocumentId() {
		return mainVideoDocumentId;
	}

	public void setMainVideoDocumentId(DocumentDetail mainVideoDocumentId) {
		this.mainVideoDocumentId = mainVideoDocumentId;
	}

	public DocumentDetail getPanDocumentId() {
		return panDocumentId;
	}

	public void setPanDocumentId(DocumentDetail panDocumentId) {
		this.panDocumentId = panDocumentId;
	}

	public BigDecimal getFinalSellPrice() {
		return finalSellPrice;
	}

	public void setFinalSellPrice(BigDecimal finalSellPrice) {
		this.finalSellPrice = finalSellPrice;
	}

	public ConfigurationValue getTokenReceived() {
		return tokenReceived;
	}

	public void setTokenReceived(ConfigurationValue tokenReceived) {
		this.tokenReceived = tokenReceived;
	}

	public DocumentDetail getOtherDocumentId() {
		return otherDocumentId;
	}

	public void setOtherDocumentId(DocumentDetail otherDocumentId) {
		this.otherDocumentId = otherDocumentId;
	}

	public DocumentDetail getNocDocumentId() {
		return nocDocumentId;
	}

	public void setNocDocumentId(DocumentDetail nocDocumentId) {
		this.nocDocumentId = nocDocumentId;
	}

	public DocumentDetail getTransferDocumentId() {
		return transferDocumentId;
	}

	public void setTransferDocumentId(DocumentDetail transferDocumentId) {
		this.transferDocumentId = transferDocumentId;
	}

}