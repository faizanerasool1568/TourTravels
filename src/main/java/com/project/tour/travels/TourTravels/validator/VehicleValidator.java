package com.project.tour.travels.TourTravels.validator;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;

import com.project.tour.travels.TourTravels.dto.ErrorConstants;
import com.project.tour.travels.TourTravels.dto.VehicleVo;

@Component
public class VehicleValidator extends AbstractValidator {

	@Override
	public boolean supports(Class<?> clazz) {
		return VehicleValidator.class.equals(clazz);
	}

	@Override
	public void validate(Object obj, Errors err, boolean isCreate) {

		VehicleVo DriverProfileVo = (VehicleVo) obj;
		ValidationUtils.rejectIfEmpty(err, "vehicleType.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "vehicleNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "mobileNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "month.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "registrationDate", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "numberOfOwner.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "sellerName", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "year.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "brandType.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "ownership.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "reminder", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "vehicleRegistrationType.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "modelNumber.id", ErrorConstants.REQUIRED_FIELD);

		if (!err.hasErrors()) {
			if (DriverProfileVo.getVehicleNumber().length() < 1) {
				err.rejectValue("vehicleNumber", "Minimum 1 characters required");
			}
			if (DriverProfileVo.getVehicleNumber().length() > 30) {
				err.rejectValue("vehicleNumber", "Maximum 30 characters allowed");
			}

			if (DriverProfileVo.getSellerName().length() < 1) {
				err.rejectValue("sellerName", "Minimum 1 characters required");
			}
			if (DriverProfileVo.getSellerName().length() > 50) {
				err.rejectValue("sellerName", "Maximum 30 characters allowed");
			}

			if (StringUtils.isNotBlank(DriverProfileVo.getVehiclePrice())
					&& DriverProfileVo.getVehiclePrice().length() < 1) {
				err.rejectValue("vehiclePrice", "Minimum 1 characters required");
			}
			if (StringUtils.isNotBlank(DriverProfileVo.getVehiclePrice())
					&& DriverProfileVo.getVehiclePrice().length() > 20) {
				err.rejectValue("vehiclePrice", "Maximum 20 characters allowed");
			}

			if (StringUtils.isNotBlank(DriverProfileVo.getChesisNumber())
					&& DriverProfileVo.getChesisNumber().length() < 2) {
				err.rejectValue("chesisNumber", "Minimum 2 characters required");
			}
			if (StringUtils.isNotBlank(DriverProfileVo.getChesisNumber())
					&& DriverProfileVo.getChesisNumber().length() > 20) {
				err.rejectValue("chesisNumber", "Maximum 20 characters allowed");
			}

			if (DriverProfileVo.getMobileNumber().length() != 10) {
				err.rejectValue("mobileNumber", "Exactly 10 characters required");
			}
			if (DriverProfileVo.getInsuranceStartDate() == null && DriverProfileVo.getInsuranceEndDate() != null) {
				err.rejectValue("insuranceStartDate", "This Field is Required");
			}
			if (DriverProfileVo.getInsuranceStartDate() != null && DriverProfileVo.getInsuranceEndDate() == null) {
				err.rejectValue("insuranceEndDate", "This Field is Required");
			}
			if (DriverProfileVo.getPucStartDate() == null && DriverProfileVo.getPucEndDate() != null) {
				err.rejectValue("pucStartDate", "This Field is Required");
			}
			if (DriverProfileVo.getPucStartDate() != null && DriverProfileVo.getPucEndDate() == null) {
				err.rejectValue("pucEndDate", "This Field is Required");
			}
			if (DriverProfileVo.getRoadTaxStartDate() == null && DriverProfileVo.getRoadTaxEndDate() != null) {
				err.rejectValue("roadTaxStartDate", "This Field is Required");
			}
			if (DriverProfileVo.getRoadTaxStartDate() != null && DriverProfileVo.getRoadTaxEndDate() == null) {
				err.rejectValue("roadTaxEndDate", "This Field is Required");
			}
			if (DriverProfileVo.getFitnessStartDate() == null && DriverProfileVo.getFitnessEndDate() != null) {
				err.rejectValue("fitnessStartDate", "This Field is Required");
			}
			if (DriverProfileVo.getFitnessStartDate() != null && DriverProfileVo.getFitnessEndDate() == null) {
				err.rejectValue("fitnessEndDate", "This Field is Required");
			}
			if (DriverProfileVo.getCngKitStartDate() == null && DriverProfileVo.getCngKitEndDate() != null) {
				err.rejectValue("cngKitStartDate", "This Field is Required");
			}
			if (DriverProfileVo.getCngKitStartDate() != null && DriverProfileVo.getCngKitEndDate() == null) {
				err.rejectValue("cngKitEndDate", "This Field is Required");
			}
			if (DriverProfileVo.getPermitStartDate() == null && DriverProfileVo.getPermitEndDate() != null) {
				err.rejectValue("permitStartDate", "This Field is Required");
			}
			if (DriverProfileVo.getPermitStartDate() != null && DriverProfileVo.getPermitEndDate() == null) {
				err.rejectValue("permitEndDate", "This Field is Required");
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
