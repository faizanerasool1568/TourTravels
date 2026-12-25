package com.project.tour.travels.TourTravels.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Version;

@Entity
@Table(name = "INF_VEHICLE")
////@SequenceGenerator(initialValue = 1, allocationSize = 1, name = "vehiclegen", sequenceName = "INF_VEHICLE_SEQ")
//@Cache(region = "baseDomainCache", usage = CacheConcurrencyStrategy.READ_ONLY)
public class Vehicle extends AbstractEntity {

	private static final long serialVersionUID = -2600136362917470259L;

	@Version
	@Column(name = "VERSION", nullable = false)
	private Long version;

	@OneToOne
	@JoinColumn(name = "VEHICLE_TYPE_ID", nullable = false)
	private ConfigurationValue vehicleType;

	@Column(name = "MOBILE_NUMBER", nullable = false)
	private String mobileNumber;

	@Column(name = "VEHICLE_NUMBER", nullable = false)
	private String vehicleNumber;

	@Column(name = "MONTH_ID")
	private String month;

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

	@OneToOne
	@JoinColumn(name = "OWNERS_NUMBER_ID")
	private ConfigurationValue numberofOwners;

	@Column(name = "SELLER_NAME")
	private String sellerName;

	@Column(name = "VEHICLE_PRICE")
	private String vehiclePrice;

	@OneToOne
	@JoinColumn(name = "MODEL_NUMBER_ID")
	private ConfigurationValue modelNumber;

	@Column(name = "CHESIS_NUMBER")
	private String chesisNumber;

	@OneToOne
	@JoinColumn(name = "INSURANCE_PROVIDER_ID")
	private ConfigurationValue insuranceProvider;

	@Column(name = "YEAR_ID")
	private Long year;

	@OneToOne
	@JoinColumn(name = "BRAND_TYPE_ID")
	private ConfigurationValue brandType;

	@OneToOne
	@JoinColumn(name = "OWNERSHIP_ID")
	private ConfigurationValue ownership;

	@OneToOne
	@JoinColumn(name = "PAYMENT_TYPE_ID")
	private ConfigurationValue paymentType;

	@OneToOne
	@JoinColumn(name = "INSURANCE_TYPE_ID")
	private ConfigurationValue insuranceType;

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

	@Column(name = "CNG_KIT_START_DATE")
	private LocalDate cngKitStartDate;

	@Column(name = "CNG_KIT_END_DATE")
	private LocalDate cngKitEndDate;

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
	@JoinColumn(name = "TRANSFER_COPY_ID")
	private DocumentDetail transferCopyDocumentId;

	@Column(name = "COMMENTS")
	private String comments;

	@OneToOne
	@JoinColumn(name = "PERMIT_DOCUMENT_ID")
	private DocumentDetail permitDocumentId;

	@OneToOne
	@JoinColumn(name = "CNG_KIT_DOCUMENT_ID")
	private DocumentDetail cngKitDocumentId;

	@Column(name = "REMINDER_REQUIRED")
	private String reminderRequired;

	@Column(name = "REMINDER_DATE")
	private LocalDate reminderDate;

	@OneToOne
	@JoinColumn(name = "VEHICLE_REGISTRATION_TYPE_ID")
	private ConfigurationValue vehicleRegistrationType;

	public ConfigurationValue getVehicleRegistrationType() {
		return vehicleRegistrationType;
	}

	public void setVehicleRegistrationType(ConfigurationValue vehicleRegistrationType) {
		this.vehicleRegistrationType = vehicleRegistrationType;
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

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public LocalDate getRegistrationDate() {
		return registrationDate;
	}

	public void setRegistrationDate(LocalDate registrationDate) {
		this.registrationDate = registrationDate;
	}

	public ConfigurationValue getNumberofOwners() {
		return numberofOwners;
	}

	public void setNumberofOwners(ConfigurationValue numberofOwners) {
		this.numberofOwners = numberofOwners;
	}

	public String getSellerName() {
		return sellerName;
	}

	public void setSellerName(String sellerName) {
		this.sellerName = sellerName;
	}

	public String getVehiclePrice() {
		return vehiclePrice;
	}

	public void setVehiclePrice(String vehiclePrice) {
		this.vehiclePrice = vehiclePrice;
	}

	public ConfigurationValue getModelNumber() {
		return modelNumber;
	}

	public void setModelNumber(ConfigurationValue modelNumber) {
		this.modelNumber = modelNumber;
	}

	public String getChesisNumber() {
		return chesisNumber;
	}

	public void setChesisNumber(String chesisNumber) {
		this.chesisNumber = chesisNumber;
	}

	public ConfigurationValue getInsuranceProvider() {
		return insuranceProvider;
	}

	public void setInsuranceProvider(ConfigurationValue insuranceProvider) {
		this.insuranceProvider = insuranceProvider;
	}

	public Long getYear() {
		return year;
	}

	public void setYear(Long year) {
		this.year = year;
	}

	public ConfigurationValue getBrandType() {
		return brandType;
	}

	public void setBrandType(ConfigurationValue brandType) {
		this.brandType = brandType;
	}

	public ConfigurationValue getOwnership() {
		return ownership;
	}

	public void setOwnership(ConfigurationValue ownership) {
		this.ownership = ownership;
	}

	public ConfigurationValue getPaymentType() {
		return paymentType;
	}

	public void setPaymentType(ConfigurationValue paymentType) {
		this.paymentType = paymentType;
	}

	public ConfigurationValue getInsuranceType() {
		return insuranceType;
	}

	public void setInsuranceType(ConfigurationValue insuranceType) {
		this.insuranceType = insuranceType;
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

	public LocalDate getCngKitStartDate() {
		return cngKitStartDate;
	}

	public void setCngKitStartDate(LocalDate cngKitStartDate) {
		this.cngKitStartDate = cngKitStartDate;
	}

	public LocalDate getCngKitEndDate() {
		return cngKitEndDate;
	}

	public void setCngKitEndDate(LocalDate cngKitEndDate) {
		this.cngKitEndDate = cngKitEndDate;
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

	public DocumentDetail getCngKitDocumentId() {
		return cngKitDocumentId;
	}

	public void setCngKitDocumentId(DocumentDetail cngKitDocumentId) {
		this.cngKitDocumentId = cngKitDocumentId;
	}

	public DocumentDetail getAadharDocumentId() {
		return aadharDocumentId;
	}

	public void setAadharDocumentId(DocumentDetail aadharDocumentId) {
		this.aadharDocumentId = aadharDocumentId;
	}

	public DocumentDetail getTransferCopyDocumentId() {
		return transferCopyDocumentId;
	}

	public void setTransferCopyDocumentId(DocumentDetail transferCopyDocumentId) {
		this.transferCopyDocumentId = transferCopyDocumentId;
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

}