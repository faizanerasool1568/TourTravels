package com.project.tour.travels.TourTravels.validator;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;

import com.project.tour.travels.TourTravels.dto.CustomerProfileVo;
import com.project.tour.travels.TourTravels.dto.ErrorConstants;

@Component
public class CustomerProfileValidator extends AbstractValidator {

	@Override
	public boolean supports(Class<?> clazz) {
		return CustomerProfileValidator.class.equals(clazz);
	}

	@Override
	public void validate(Object obj, Errors err, boolean isCreate) {

		CustomerProfileVo customerProfileVo = (CustomerProfileVo) obj;
		ValidationUtils.rejectIfEmpty(err, "firstName", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "whatsAppNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "mobileNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "email", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "gender", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "roomNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "nagar", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "pinCode", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "street", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "comments", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "reminder", ErrorConstants.REQUIRED_FIELD);

		if (!err.hasErrors()) {
			if (customerProfileVo.getFirstName().length() < 2) {
				err.rejectValue("firstName", "Minimum 5 characters required");
			}
			if (customerProfileVo.getFirstName().length() > 30) {
				err.rejectValue("firstName", "Maximum 30 characters allowed");
			}
			if (customerProfileVo.getMobileNumber().length() != 10) {
				err.rejectValue("mobileNumber", "Exactly 10 characters required");
			}
			if (customerProfileVo.getWhatsAppNumber().length() != 10) {
				err.rejectValue("whatsAppNumber", "Exactly 10 characters required");
			}

			if (customerProfileVo.getEmail().length() < 5) {
				err.rejectValue("email", "Minimum 5 characters required");
			}
			if (customerProfileVo.getEmail().length() > 30) {
				err.rejectValue("email", "Maximum 30 characters allowed");
			}

			if (StringUtils.isNotBlank(customerProfileVo.getLastName())
					&& customerProfileVo.getLastName().length() < 2) {
				err.rejectValue("lastName", "Minimum 2 characters required");
			}
			if (StringUtils.isNotBlank(customerProfileVo.getLastName())
					&& customerProfileVo.getLastName().length() > 30) {
				err.rejectValue("lastName", "Maximum 30 characters allowed");
			}
			if (customerProfileVo.getRoomNumber().length() < 1) {
				err.rejectValue("roomNumber", "Minimum 1 characters required");
			}
			if (customerProfileVo.getRoomNumber().length() > 30) {
				err.rejectValue("roomNumber", "Maximum 30 characters allowed");
			}
			if (customerProfileVo.getNagar().length() < 1) {
				err.rejectValue("nagar", "Minimum 1 characters required");
			}
			if (customerProfileVo.getNagar().length() > 50) {
				err.rejectValue("nagar", "Maximum 50 characters allowed");
			}
			if (customerProfileVo.getPinCode().length() < 1) {
				err.rejectValue("pinCode", "Minimum 1 characters required");
			}
			if (customerProfileVo.getPinCode().length() > 20) {
				err.rejectValue("pinCode", "Maximum 20 characters allowed");
			}
			if (customerProfileVo.getStreet().length() < 5) {
				err.rejectValue("street", "Minimum 5 characters required");
			}
			if (customerProfileVo.getStreet().length() > 50) {
				err.rejectValue("street", "Maximum 50 characters allowed");
			}

			if (StringUtils.isNotBlank(customerProfileVo.getNearBy()) && customerProfileVo.getNearBy().length() < 1) {
				err.rejectValue("nearBy", "Minimum 1 characters required");
			}
			if (StringUtils.isNotBlank(customerProfileVo.getNearBy()) && customerProfileVo.getNearBy().length() > 30) {
				err.rejectValue("nearBy", "Maximum 30 characters allowed");
			}
			if (customerProfileVo.getComments().length() < 5) {
				err.rejectValue("comments", "Minimum 5 characters required");
			}
			if (customerProfileVo.getComments().length() > 100) {
				err.rejectValue("comments", "Maximum 100 characters allowed");
			}
			if (customerProfileVo.getReminder().equals("YES") && customerProfileVo.getReminderDate() == null) {
				err.rejectValue("reminderDate", ErrorConstants.REQUIRED_FIELD);
			}
		}
	}
}
