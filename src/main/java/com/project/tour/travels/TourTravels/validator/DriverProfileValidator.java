package com.project.tour.travels.TourTravels.validator;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;

import com.project.tour.travels.TourTravels.dto.DriverProfileVo;
import com.project.tour.travels.TourTravels.dto.ErrorConstants;

@Component
public class DriverProfileValidator extends AbstractValidator {

	@Override
	public boolean supports(Class<?> clazz) {
		return DriverProfileValidator.class.equals(clazz);
	}

	@Override
	public void validate(Object obj, Errors err, boolean isCreate) {

		DriverProfileVo DriverProfileVo = (DriverProfileVo) obj;
		ValidationUtils.rejectIfEmpty(err, "firstName", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "whatsAppNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "mobileNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "email", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "gender", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "dateOfJoining", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "roomNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "nagar", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "pinCode", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "street", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "permanentRoomNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "permanentNagar", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "permanentPinCode", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "permanentStreet", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "experience", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "touristLicense", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "currentSalary", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "approvedSalary", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "expectedSalary", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "comments", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "reminder", ErrorConstants.REQUIRED_FIELD);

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
			if (DriverProfileVo.getRoomNumber().length() < 1) {
				err.rejectValue("roomNumber", "Minimum 1 characters required");
			}
			if (DriverProfileVo.getRoomNumber().length() > 30) {
				err.rejectValue("roomNumber", "Maximum 30 characters allowed");
			}
			if (DriverProfileVo.getNagar().length() < 1) {
				err.rejectValue("nagar", "Minimum 1 characters required");
			}
			if (DriverProfileVo.getNagar().length() > 50) {
				err.rejectValue("nagar", "Maximum 50 characters allowed");
			}
			if (DriverProfileVo.getPinCode().length() < 1) {
				err.rejectValue("pinCode", "Minimum 1 characters required");
			}
			if (DriverProfileVo.getPinCode().length() > 20) {
				err.rejectValue("pinCode", "Maximum 20 characters allowed");
			}
			if (DriverProfileVo.getStreet().length() < 5) {
				err.rejectValue("street", "Minimum 5 characters required");
			}
			if (DriverProfileVo.getStreet().length() > 50) {
				err.rejectValue("street", "Maximum 50 characters allowed");
			}

			if (StringUtils.isNotBlank(DriverProfileVo.getNearBy()) && DriverProfileVo.getNearBy().length() < 1) {
				err.rejectValue("nearBy", "Minimum 1 characters required");
			}
			if (StringUtils.isNotBlank(DriverProfileVo.getNearBy()) && DriverProfileVo.getNearBy().length() > 30) {
				err.rejectValue("nearBy", "Maximum 30 characters allowed");
			}
			if (DriverProfileVo.getComments().length() < 5) {
				err.rejectValue("comments", "Minimum 5 characters required");
			}
			if (DriverProfileVo.getComments().length() > 100) {
				err.rejectValue("comments", "Maximum 100 characters allowed");
			}

			if (DriverProfileVo.getPermanentRoomNumber().length() < 1) {
				err.rejectValue("permanentRoomNumber", "Minimum 1 characters required");
			}
			if (DriverProfileVo.getPermanentRoomNumber().length() > 30) {
				err.rejectValue("permanentRoomNumber", "Maximum 30 characters allowed");
			}
			if (DriverProfileVo.getPermanentNagar().length() < 1) {
				err.rejectValue("permanentNagar", "Minimum 1 characters required");
			}
			if (DriverProfileVo.getPermanentNagar().length() > 50) {
				err.rejectValue("permanentNagar", "Maximum 50 characters allowed");
			}
			if (DriverProfileVo.getPermanentPinCode().length() < 1) {
				err.rejectValue("permanentPinCode", "Minimum 1 characters required");
			}
			if (DriverProfileVo.getPermanentPinCode().length() > 20) {
				err.rejectValue("permanentPinCode", "Maximum 20 characters allowed");
			}
			if (DriverProfileVo.getPermanentStreet().length() < 5) {
				err.rejectValue("permanentStreet", "Minimum 5 characters required");
			}
			if (DriverProfileVo.getPermanentStreet().length() > 50) {
				err.rejectValue("permanentStreet", "Maximum 50 characters allowed");
			}

			if (StringUtils.isNotBlank(DriverProfileVo.getPermanentNearBy())
					&& DriverProfileVo.getPermanentNearBy().length() < 1) {
				err.rejectValue("permanentNearBy", "Minimum 1 characters required");
			}
			if (StringUtils.isNotBlank(DriverProfileVo.getPermanentNearBy())
					&& DriverProfileVo.getPermanentNearBy().length() > 30) {
				err.rejectValue("permanentNearBy", "Maximum 30 characters allowed");
			}
			if (DriverProfileVo.getReminder().equals("YES") && DriverProfileVo.getReminderDate() == null) {
				err.rejectValue("reminderDate", ErrorConstants.REQUIRED_FIELD);
			}
		}
	}

}
