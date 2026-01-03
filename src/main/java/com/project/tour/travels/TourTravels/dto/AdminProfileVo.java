package com.project.tour.travels.TourTravels.dto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

public class AdminProfileVo extends AbstractDTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8694186944446538174L;
	private Long id;
	private String userId;
	private String newPassword;
	private String newConfirmPassword;
	private String fullName;
	private String mobileNumber;
	private String email;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate effectiveFromDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate effectiveToDate;
	private List<Long> services = new ArrayList<Long>();
	private String status;

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getNewPassword() {
		return newPassword;
	}

	public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
	}

	public String getNewConfirmPassword() {
		return newConfirmPassword;
	}

	public void setNewConfirmPassword(String newConfirmPassword) {
		this.newConfirmPassword = newConfirmPassword;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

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

	public LocalDate getEffectiveFromDate() {
		return effectiveFromDate;
	}

	public void setEffectiveFromDate(LocalDate effectiveFromDate) {
		this.effectiveFromDate = effectiveFromDate;
	}

	public LocalDate getEffectiveToDate() {
		return effectiveToDate;
	}

	public void setEffectiveToDate(LocalDate effectiveToDate) {
		this.effectiveToDate = effectiveToDate;
	}

	public List<Long> getServices() {
		return services;
	}

	public void setServices(List<Long> services) {
		this.services = services;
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

	@Override
	public String toString() {
		return "AdminProfileVo [id=" + id + ", userId=" + userId + ", newPassword=" + newPassword
				+ ", newConfirmPassword=" + newConfirmPassword + ", fullName=" + fullName + ", mobileNumber="
				+ mobileNumber + ", email=" + email + ", effectiveFromDate=" + effectiveFromDate + ", effectiveToDate="
				+ effectiveToDate + ", services=" + services + ", status=" + status + "]";
	}

}
