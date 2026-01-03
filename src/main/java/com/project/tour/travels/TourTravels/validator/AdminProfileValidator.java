package com.project.tour.travels.TourTravels.validator;

import java.time.LocalDate;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;

import com.project.tour.travels.TourTravels.dto.AdminProfileVo;
import com.project.tour.travels.TourTravels.dto.ErrorConstants;

@Component
public class AdminProfileValidator extends AbstractValidator {

	@Override
	public boolean supports(Class<?> clazz) {
		return AdminProfileValidator.class.equals(clazz);
	}

	@Override
	public void validate(Object obj, Errors err, boolean isCreate) {

		AdminProfileVo adminProfileVo = (AdminProfileVo) obj;
		if (null == adminProfileVo.getId()) {
			ValidationUtils.rejectIfEmpty(err, "userId", ErrorConstants.REQUIRED_FIELD);
			if (isCreate) {
				ValidationUtils.rejectIfEmpty(err, "newPassword", ErrorConstants.REQUIRED_FIELD);
				ValidationUtils.rejectIfEmpty(err, "newConfirmPassword", ErrorConstants.REQUIRED_FIELD);
			}
			ValidationUtils.rejectIfEmpty(err, "fullName", ErrorConstants.REQUIRED_FIELD);
			ValidationUtils.rejectIfEmpty(err, "mobileNumber", ErrorConstants.REQUIRED_FIELD);
			ValidationUtils.rejectIfEmpty(err, "email", ErrorConstants.REQUIRED_FIELD);
			ValidationUtils.rejectIfEmpty(err, "effectiveFromDate", ErrorConstants.REQUIRED_FIELD);
			ValidationUtils.rejectIfEmpty(err, "services", ErrorConstants.REQUIRED_FIELD);

			if (!err.hasErrors()) {
				if (adminProfileVo.getUserId().length() < 8) {
					err.rejectValue("userId", "Minimum 8 characters required");
				}
				if (adminProfileVo.getUserId().length() > 20) {
					err.rejectValue("userId", "Maximum 20 characters allowed");
				}
				if (isCreate) {
					if (adminProfileVo.getNewPassword().length() < 8) {
						err.rejectValue("newPassword", "Minimum 8 characters required");
					}
					if (adminProfileVo.getNewPassword().length() > 20) {
						err.rejectValue("newPassword", "Maximum 20 characters allowed");
					}
					if (adminProfileVo.getNewConfirmPassword().length() < 8) {
						err.rejectValue("newConfirmPassword", "Minimum 8 characters required");
					}
					if (adminProfileVo.getNewConfirmPassword().length() > 20) {
						err.rejectValue("newConfirmPassword", "Maximum 20 characters allowed");
					}
					if (adminProfileVo.getEffectiveFromDate().isBefore(LocalDate.now())) {
						err.rejectValue("effectiveFromDate", "Should be today or Future Date");
					}
				}
				if (adminProfileVo.getFullName().length() < 8) {
					err.rejectValue("fullName", "Minimum 8 characters required");
				}
				if (adminProfileVo.getFullName().length() > 20) {
					err.rejectValue("fullName", "Maximum 20 characters allowed");
				}
				if (adminProfileVo.getMobileNumber().length() != 10) {
					err.rejectValue("mobileNumber", "Exactly 10 characters required");
				}
				if (adminProfileVo.getEmail().length() < 5) {
					err.rejectValue("email", "Minimum 5 characters required");
				}
				if (adminProfileVo.getEmail().length() > 30) {
					err.rejectValue("email", "Maximum 30 characters allowed");
				}

				if (adminProfileVo.getEffectiveToDate() != null
						&& adminProfileVo.getEffectiveToDate().isBefore(LocalDate.now())) {
					err.rejectValue("effectiveFromDate", "Should be today or Future Date");
				}
				if (null == err.getFieldError("services")) {
					if (null == adminProfileVo.getServices()
							|| (null != adminProfileVo.getServices() && adminProfileVo.getServices().size() == 0)) {
						err.rejectValue("services", ErrorConstants.REQUIRED_FIELD);
					}
				}
			}
		}
	}
}
