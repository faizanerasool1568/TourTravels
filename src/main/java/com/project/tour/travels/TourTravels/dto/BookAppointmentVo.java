package com.project.tour.travels.TourTravels.dto;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

public class BookAppointmentVo extends AbstractDTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1634949944176004300L;
	private Long id;
	private String reminder;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate reminderDate;
	private String fullName;
	private CodeAndDescriptionDTO registrationType;
	private String vehicleNumber;
	private CodeAndDescriptionDTO appointmentType;
	private String mobileNumber;
	private String email;
	private CodeAndDescriptionDTO vehicleManufacturer;
	private CodeAndDescriptionDTO appointmentMode;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate appointmentDate;
	private String appointmentTime;
	private CodeAndDescriptionDTO vehicleType;
	private String vehicleTypeValue;
	private CodeAndDescriptionDTO priorityLevel;
	private String problemDescription;
	private Boolean isTermsAccepted;

	private String comments;
	private String status;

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

	public CodeAndDescriptionDTO getRegistrationType() {
		return registrationType;
	}

	public void setRegistrationType(CodeAndDescriptionDTO registrationType) {
		this.registrationType = registrationType;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getVehicleTypeValue() {
		return vehicleTypeValue;
	}

	public void setVehicleTypeValue(String vehicleTypeValue) {
		this.vehicleTypeValue = vehicleTypeValue;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getReminder() {
		return reminder;
	}

	public void setReminder(String reminder) {
		this.reminder = reminder;
	}

	public LocalDate getReminderDate() {
		return reminderDate;
	}

	public void setReminderDate(LocalDate reminderDate) {
		this.reminderDate = reminderDate;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public CodeAndDescriptionDTO getAppointmentType() {
		return appointmentType;
	}

	public void setAppointmentType(CodeAndDescriptionDTO appointmentType) {
		this.appointmentType = appointmentType;
	}

	public CodeAndDescriptionDTO getVehicleManufacturer() {
		return vehicleManufacturer;
	}

	public void setVehicleManufacturer(CodeAndDescriptionDTO vehicleManufacturer) {
		this.vehicleManufacturer = vehicleManufacturer;
	}

	public CodeAndDescriptionDTO getAppointmentMode() {
		return appointmentMode;
	}

	public void setAppointmentMode(CodeAndDescriptionDTO appointmentMode) {
		this.appointmentMode = appointmentMode;
	}

	public LocalDate getAppointmentDate() {
		return appointmentDate;
	}

	public void setAppointmentDate(LocalDate appointmentDate) {
		this.appointmentDate = appointmentDate;
	}

	public String getAppointmentTime() {
		return appointmentTime;
	}

	public void setAppointmentTime(String appointmentTime) {
		this.appointmentTime = appointmentTime;
	}

	public CodeAndDescriptionDTO getPriorityLevel() {
		return priorityLevel;
	}

	public void setPriorityLevel(CodeAndDescriptionDTO priorityLevel) {
		this.priorityLevel = priorityLevel;
	}

	public String getProblemDescription() {
		return problemDescription;
	}

	public void setProblemDescription(String problemDescription) {
		this.problemDescription = problemDescription;
	}

	public Boolean getIsTermsAccepted() {
		return isTermsAccepted;
	}

	public void setIsTermsAccepted(Boolean isTermsAccepted) {
		this.isTermsAccepted = isTermsAccepted;
	}

}
