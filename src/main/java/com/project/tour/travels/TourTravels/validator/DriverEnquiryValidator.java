package com.project.tour.travels.TourTravels.validator;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;

import com.project.tour.travels.TourTravels.dto.DriverEnquiryVo;
import com.project.tour.travels.TourTravels.dto.ErrorConstants;

@Component
public class DriverEnquiryValidator extends AbstractValidator {

	@Override
	public boolean supports(Class<?> clazz) {
		return DriverEnquiryValidator.class.equals(clazz);
	}

	@Override
	public void validate(Object obj, Errors err, boolean isCreate) {

		DriverEnquiryVo DriverProfileVo = (DriverEnquiryVo) obj;
		ValidationUtils.rejectIfEmpty(err, "firstName", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "whatsAppNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "mobileNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "email", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "gender", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "comments", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "reminder", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "state", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "city", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "typeOfEnquiry", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "industyExperience", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "trLicense", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "mumbaiExperience", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "numberOfYears", ErrorConstants.REQUIRED_FIELD);

		if (!err.hasErrors()) {
			if (DriverProfileVo.getFirstName().length() < 2) {
				err.rejectValue("firstName", "Minimum 2 characters required");
			}
			if (DriverProfileVo.getFirstName().length() > 30) {
				err.rejectValue("firstName", "Maximum 30 characters allowed");
			}
			if (DriverProfileVo.getMobileNumber().length() != 10) {
				err.rejectValue("mobileNumber", "Exactly 10 characters required");
			}
			if (DriverProfileVo.getWhatsAppNumber().length() != 10) {
				err.rejectValue("whatsAppNumber", "Exactly 10 characters required");
			}
			if (DriverProfileVo.getEmail().length() < 5) {
				err.rejectValue("email", "Minimum 5 characters required");
			}
			if (DriverProfileVo.getEmail().length() > 30) {
				err.rejectValue("email", "Maximum 30 characters allowed");
			}

			if (StringUtils.isNotBlank(DriverProfileVo.getLastName()) && DriverProfileVo.getLastName().length() < 2) {
				err.rejectValue("lastName", "Minimum 2 characters required");
			}
			if (StringUtils.isNotBlank(DriverProfileVo.getLastName()) && DriverProfileVo.getLastName().length() > 30) {
				err.rejectValue("lastName", "Maximum 30 characters allowed");
			}

			if (DriverProfileVo.getComments().length() < 5) {
				err.rejectValue("comments", "Minimum 5 characters required");
			}
			if (DriverProfileVo.getComments().length() > 100) {
				err.rejectValue("comments", "Maximum 100 characters allowed");
			}
			if (DriverProfileVo.getReminder().equals("YES") && DriverProfileVo.getReminderDate() == null) {
				err.rejectValue("reminderDate", ErrorConstants.REQUIRED_FIELD);
			}

		}

	}
}
