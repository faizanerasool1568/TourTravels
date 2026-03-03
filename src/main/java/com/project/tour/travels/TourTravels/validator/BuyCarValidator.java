package com.project.tour.travels.TourTravels.validator;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;

import com.project.tour.travels.TourTravels.dto.UsedCarVo;
import com.project.tour.travels.TourTravels.dto.ErrorConstants;

@Component
public class BuyCarValidator extends AbstractValidator {

	@Override
	public boolean supports(Class<?> clazz) {
		return BuyCarValidator.class.equals(clazz);
	}

	@Override
	public void validate(Object obj, Errors err, boolean isCreate) {

		UsedCarVo DriverProfileVo = (UsedCarVo) obj;
		ValidationUtils.rejectIfEmpty(err, "vehicleType", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "registrationNumber", ErrorConstants.REQUIRED_FIELD);

		ValidationUtils.rejectIfEmpty(err, "vehicleNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "mobileNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "vehicleManufacturer", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "registrationDate", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "bodyType", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "vehicleName", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "seats", ErrorConstants.REQUIRED_FIELD);

		ValidationUtils.rejectIfEmpty(err, "chesisNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "ownership", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "comments", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "reminder", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "color", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "modelNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "monthYearOfManufacture", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "fuelType", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "transmission", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "registrationType", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "kmDriven", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "rtoLocation", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "selfPartner", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "purchasedDate", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "onLoan", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "onlineAmount", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "partnerName", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "vehiclePrice", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "companyName", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "askingPrice", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "buyingFor", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "negotiable", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "finalBuyPrice", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "firstName", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "email", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "fullAddress", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "occupation", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "areaLocation", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "state", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "pinCode", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "city", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "customerConsent", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "insurance", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "roadTax", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "permit", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "challan", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "fitness", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "cngPassing", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "puc", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "serviceStatus", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "auditorName", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "parkingSensor", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "heater", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "luggageHook", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "adjustableSteering", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "foldableRearSeat", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "idleTime", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "accessoryPowerOutlet", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "keylessEntry", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "vanityMirror", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "gearShiftIndicator", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "passengerAirbag", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "antiLockBrakingSystem", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "seatBeltWarning", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "speedAlert", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "driverAirbag", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "doorAjarWarning", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "speedSensingDoor", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "childSafetyLock", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "passengerAirbag", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "engineImmobilizer", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "dayNightRearViewMirror", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "antiTheftDevice", ErrorConstants.REQUIRED_FIELD);

		if (!err.hasErrors()) {
			if (DriverProfileVo.getVehicleNumber().length() < 1) {
				err.rejectValue("vehicleNumber", "Minimum 1 characters required");
			}
			if (DriverProfileVo.getVehicleNumber().length() > 30) {
				err.rejectValue("vehicleNumber", "Maximum 30 characters allowed");
			}

			if (StringUtils.isNotBlank(DriverProfileVo.getModelNumber())
					&& DriverProfileVo.getModelNumber().length() < 2) {
				err.rejectValue("modelNumber", "Minimum 2 characters required");
			}
			if (StringUtils.isNotBlank(DriverProfileVo.getModelNumber())
					&& DriverProfileVo.getModelNumber().length() > 20) {
				err.rejectValue("modelNumber", "Maximum 20 characters allowed");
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
			if (DriverProfileVo.getCngStartDate() == null && DriverProfileVo.getCngEndDate() != null) {
				err.rejectValue("cngKitStartDate", "This Field is Required");
			}
			if (DriverProfileVo.getCngStartDate() != null && DriverProfileVo.getCngEndDate() == null) {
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
			}
		}

	}
}
