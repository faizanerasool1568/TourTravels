package com.project.tour.travels.TourTravels.validator;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;

import com.project.tour.travels.TourTravels.dto.BookAppointmentVo;
import com.project.tour.travels.TourTravels.dto.ErrorConstants;

@Component
public class BookAppointmentValidator extends AbstractValidator {

	@Override
	public boolean supports(Class<?> clazz) {
		return BookAppointmentValidator.class.equals(clazz);
	}

	@Override
	public void validate(Object obj, Errors err, boolean isCreate) {

		BookAppointmentVo DriverProfileVo = (BookAppointmentVo) obj;
		ValidationUtils.rejectIfEmpty(err, "registrationType.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "fullName", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "reminder", ErrorConstants.REQUIRED_FIELD);

		ValidationUtils.rejectIfEmpty(err, "vehicleNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "mobileNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "vehicleManufacturer.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "appointmentType.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "email", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "appointmentMode.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "appointmentDate", ErrorConstants.REQUIRED_FIELD);

		ValidationUtils.rejectIfEmpty(err, "appointmentTime", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "vehicleType.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "priorityLevel.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "problemDescription", ErrorConstants.REQUIRED_FIELD);
		//ValidationUtils.rejectIfEmpty(err, "isTermsAccepted", ErrorConstants.REQUIRED_FIELD);

		if (!err.hasErrors()) {
			if (DriverProfileVo.getVehicleNumber().length() < 1) {
				err.rejectValue("vehicleNumber", "Minimum 1 characters required");
			}
			if (DriverProfileVo.getVehicleNumber().length() > 30) {
				err.rejectValue("vehicleNumber", "Maximum 30 characters allowed");
			}

			if (DriverProfileVo.getMobileNumber().length() != 10) {
				err.rejectValue("mobileNumber", "Exactly 10 characters required");
			}

			if (DriverProfileVo.getReminder().equals("YES") && DriverProfileVo.getReminderDate() == null) {
				err.rejectValue("reminderDate", ErrorConstants.REQUIRED_FIELD);
				err.rejectValue("comments", ErrorConstants.REQUIRED_FIELD);
				if (DriverProfileVo.getComments() != null && DriverProfileVo.getComments().length() < 5) {
					err.rejectValue("comments", "Minimum 5 characters required");
				}
				if (DriverProfileVo.getComments() != null && DriverProfileVo.getComments().length() > 100) {
					err.rejectValue("comments", "Maximum 100 characters allowed");
				}
			}
		}

	}
}
