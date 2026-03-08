package com.project.tour.travels.TourTravels.report.dto;

import java.time.LocalDate;

public class VehicleReportVo {

	private Long id;
	private String vehicleType;
	private String mobileNumber;
	private String vehicleRegistrationType;

	private String status;
	private LocalDate createdDate;
	private String createdBy;

	private String approverComments;
	private String vehicleNumber;

	private String monthValue;
	private LocalDate registrationDate;

	private String numberOfOwner;
	private String insuranceProvider;
	private String modelNumber;
	private String chesisNumber;

	private String yearValue;
	private String brandType;
	private String ownership;

	private LocalDate insuranceStartDate;
	private LocalDate insuranceEndDate;
	private LocalDate pucStartDate;
	private LocalDate pucEndDate;

	private LocalDate roadTaxStartDate;
	private LocalDate roadTaxEndDate;

	private LocalDate fitnessStartDate;
	private LocalDate fitnessEndDate;

	private LocalDate cngKitStartDate;
	private LocalDate cngKitEndDate;

	private LocalDate permitStartDate;
	private LocalDate permitEndDate;

	private String reminderRequired;
	private LocalDate reminderDate;

	public String getVehicleRegistrationType() {
		return vehicleRegistrationType;
	}

	public void setVehicleRegistrationType(String vehicleRegistrationType) {
		this.vehicleRegistrationType = vehicleRegistrationType;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDate getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDate createdDate) {
		this.createdDate = createdDate;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getApproverComments() {
		return approverComments;
	}

	public void setApproverComments(String approverComments) {
		this.approverComments = approverComments;
	}

	public String getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}

	public String getVehicleNumber() {
		return vehicleNumber;
	}

	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}

	public String getMonthValue() {
		return monthValue;
	}

	public void setMonth(String month) {
		this.monthValue = month;
	}

	public LocalDate getRegistrationDate() {
		return registrationDate;
	}

	public void setRegistrationDate(LocalDate registrationDate) {
		this.registrationDate = registrationDate;
	}

	public String getNumberOfOwner() {
		return numberOfOwner;
	}

	public void setNumberOfOwner(String numberOfOwner) {
		this.numberOfOwner = numberOfOwner;
	}

	public String getInsuranceProvider() {
		return insuranceProvider;
	}

	public void setInsuranceProvider(String insuranceProvider) {
		this.insuranceProvider = insuranceProvider;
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

	public String getYearValue() {
		return yearValue;
	}

	public void setYear(String year) {
		this.yearValue = year;
	}

	public String getBrandType() {
		return brandType;
	}

	public void setBrandType(String brandType) {
		this.brandType = brandType;
	}

	public String getOwnership() {
		return ownership;
	}

	public void setOwnership(String ownership) {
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

	public void setMonthValue(String monthValue) {
		this.monthValue = monthValue;
	}

	public void setYearValue(String yearValue) {
		this.yearValue = yearValue;
	}

}
