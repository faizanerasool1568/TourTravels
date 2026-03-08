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
		ValidationUtils.rejectIfEmpty(err, "vehicleType.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "registrationNumber", ErrorConstants.REQUIRED_FIELD);

		ValidationUtils.rejectIfEmpty(err, "vehicleNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "mobileNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "vehicleManufacturer.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "registrationDate", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "bodyType.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "vehicleName.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "seats.id", ErrorConstants.REQUIRED_FIELD);

		ValidationUtils.rejectIfEmpty(err, "chesisNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "ownership.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "reminder", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "color", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "modelNumber", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "monthYearOfManufacture", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "fuelType.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "transmission", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "registrationType.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "kmDriven", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "rtoLocation", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "selfPartner.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "purchasedDate", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "onLoan.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "onlineAmount", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "partnerName", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "vehiclePrice", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "companyName", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "askingPrice", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "buyingFor.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "negotiable.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "finalBuyPrice", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "firstName", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "email", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "fullAddress", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "occupation.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "areaLocation", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "state.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "pinCode", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "city", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "customerConsent.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "insurance.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "roadTax.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "permit.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "challan.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "fitness.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "cngPassing.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "puc.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "serviceStatus.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "auditorName", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "parkingSensor.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "heater.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "luggageHook.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "adjustableSteering.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "foldableRearSeat.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "idleTime.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "accessoryPowerOutlet.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "keylessEntry.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "vanityMirror.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "gearShiftIndicator.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "passengerAirbag.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "antiLockBrakingSystem.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "seatBeltWarning.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "speedAlert.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "driverAirbag.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "doorAjarWarning.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "speedSensingDoor.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "childSafetyLock.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "passengerAirbag.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "engineImmobilizer.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "dayNightRearViewMirror.id", ErrorConstants.REQUIRED_FIELD);
		ValidationUtils.rejectIfEmpty(err, "antiTheftDevice.id", ErrorConstants.REQUIRED_FIELD);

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
