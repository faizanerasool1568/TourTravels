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
@Table(name = "INF_BOOK_APPOINTMENT")
//@SequenceGenerator(initialValue = 1, allocationSize = 1, name = "bookappointmentgen", sequenceName = "INF_BOOK_APPOINTMENT_SEQ")
//@Cache(region = "baseDomainCache", usage = CacheConcurrencyStrategy.READ_ONLY)
public class BookAppointment extends AbstractEntity {

	@Version
	@Column(name = "VERSION", nullable = false)
	private Long version;

	@OneToOne
	@JoinColumn(name = "APPOINTMENT_MODE_ID")
	private ConfigurationValue appointmentMode;

	@OneToOne
	@JoinColumn(name = "VEHICLE_MANUFACTURER_ID")
	private ConfigurationValue vehicleManufacturer;

	@OneToOne
	@JoinColumn(name = "APPOINTMENT_TYPE_ID")
	private ConfigurationValue appointmentType;

	@OneToOne
	@JoinColumn(name = "REGISTRATION_TYPE_ID")
	private ConfigurationValue registrationType;

	@OneToOne
	@JoinColumn(name = "VEHICLE_TYPE_ID")
	private ConfigurationValue vehicleType;

	@OneToOne
	@JoinColumn(name = "PRIORITY_LEVEL_ID")
	private ConfigurationValue priorityLevel;

	@Column(name = "APPOINTMENT_DATE")
	private LocalDate appointmentDate;

	@Column(name = "PROBLEM_DESCRIPTION")
	private String problemDescription;

	@Column(name = "FULL_NAME")
	private String fullName;

	@Column(name = "EMAIL")
	private String email;

	@Column(name = "MOBILE_NUMBER", nullable = false)
	private String mobileNumber;

	@Column(name = "VEHICLE_NUMBER", nullable = false)
	private String vehicleNumber;

	@Column(name = "APPOINTMENT_TIME")
	private String appointmentTime;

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

	@Column(name = "COMMENTS")
	private String comments;

	@Column(name = "REMINDER_REQUIRED")
	private String reminderRequired;

	@Column(name = "REMINDER_DATE")
	private LocalDate reminderDate;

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

	public ConfigurationValue getAppointmentMode() {
		return appointmentMode;
	}

	public void setAppointmentMode(ConfigurationValue appointmentMode) {
		this.appointmentMode = appointmentMode;
	}

	public ConfigurationValue getVehicleManufacturer() {
		return vehicleManufacturer;
	}

	public void setVehicleManufacturer(ConfigurationValue vehicleManufacturer) {
		this.vehicleManufacturer = vehicleManufacturer;
	}

	public ConfigurationValue getAppointmentType() {
		return appointmentType;
	}

	public void setAppointmentType(ConfigurationValue appointmentType) {
		this.appointmentType = appointmentType;
	}

	public ConfigurationValue getRegistrationType() {
		return registrationType;
	}

	public void setRegistrationType(ConfigurationValue registrationType) {
		this.registrationType = registrationType;
	}

	public ConfigurationValue getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(ConfigurationValue vehicleType) {
		this.vehicleType = vehicleType;
	}

	public ConfigurationValue getPriorityLevel() {
		return priorityLevel;
	}

	public void setPriorityLevel(ConfigurationValue priorityLevel) {
		this.priorityLevel = priorityLevel;
	}

	public LocalDate getAppointmentDate() {
		return appointmentDate;
	}

	public void setAppointmentDate(LocalDate appointmentDate) {
		this.appointmentDate = appointmentDate;
	}

	public String getProblemDescription() {
		return problemDescription;
	}

	public void setProblemDescription(String problemDescription) {
		this.problemDescription = problemDescription;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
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

	public String getAppointmentTime() {
		return appointmentTime;
	}

	public void setAppointmentTime(String appointmentTime) {
		this.appointmentTime = appointmentTime;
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