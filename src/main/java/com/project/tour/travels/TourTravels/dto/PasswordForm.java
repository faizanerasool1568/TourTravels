package com.project.tour.travels.TourTravels.dto;

import java.io.Serializable;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

public class PasswordForm implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1835847273356073492L;

	private String oldPassword;
	private String emailId;

	@NotBlank(message = "Password is required")
	@Pattern(regexp = "^[A-Z][A-Za-z\\d]{6,}\\d$", message = "Password must start with uppercase, contain digits, and be minimum 8 characters")
	private String newPassword;

	@NotBlank(message = "Confirm password is required")
	private String confirmPassword;

	public String getOldPassword() {
		return oldPassword;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public void setOldPassword(String oldPassword) {
		this.oldPassword = oldPassword;
	}

	public String getNewPassword() {
		return newPassword;
	}

	public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
	}

	public String getConfirmPassword() {
		return confirmPassword;
	}

	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}

}