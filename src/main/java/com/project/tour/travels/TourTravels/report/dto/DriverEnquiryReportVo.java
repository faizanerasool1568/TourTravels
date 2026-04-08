package com.project.tour.travels.TourTravels.report.dto;

import java.time.LocalDate;

public class DriverEnquiryReportVo {

	private String enquiryType;
	private String firstName;
	private String lastName;
	private String mobileNumber;
	private String whatsAppNumber;
	private String email;

	private String state;
	private String city;
	private String industryExperience;
	private String mumbaiExperience;
	private String numberOfYears;
	private String trLicense;

	private String referredBy;
	private String dailyCommuter;
	private String policeVerification;

	private String status;
	private LocalDate createdDate;
	private String createdBy;
	private String approverComments;
	private String reminderRequired;
	private LocalDate reminderDate;

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPoliceVerification() {
		return policeVerification;
	}

	public void setPoliceVerification(String policeVerification) {
		this.policeVerification = policeVerification;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getWhatsAppNumber() {
		return whatsAppNumber;
	}

	public void setWhatsAppNumber(String whatsAppNumber) {
		this.whatsAppNumber = whatsAppNumber;
	}

	public String getReferredBy() {
		return referredBy;
	}

	public void setReferredBy(String referredBy) {
		this.referredBy = referredBy;
	}

	public String getDailyCommuter() {
		return dailyCommuter;
	}

	public void setDailyCommuter(String dailyCommuter) {
		this.dailyCommuter = dailyCommuter;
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

	public String getEnquiryType() {
		return enquiryType;
	}

	public void setEnquiryType(String enquiryType) {
		this.enquiryType = enquiryType;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getIndustryExperience() {
		return industryExperience;
	}

	public void setIndustryExperience(String industryExperience) {
		this.industryExperience = industryExperience;
	}

	public String getMumbaiExperience() {
		return mumbaiExperience;
	}

	public void setMumbaiExperience(String mumbaiExperience) {
		this.mumbaiExperience = mumbaiExperience;
	}

	public String getNumberOfYears() {
		return numberOfYears;
	}

	public void setNumberOfYears(String numberOfYears) {
		this.numberOfYears = numberOfYears;
	}

	public String getTrLicense() {
		return trLicense;
	}

	public void setTrLicense(String trLicense) {
		this.trLicense = trLicense;
	}

}
