package com.project.tour.travels.TourTravels.dto;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

public class WeddingCarEnquiryVo extends AbstractDTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8694186944446538174L;
	private CodeAndDescriptionDTO typeOfEnquiry;
	private String firstName;
	private String lastName;
	private String mobileNumber;
	private String whatsAppNumber;
	private String email;
	private CodeAndDescriptionDTO gender;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate eventDate;
	private String eventTime;

	private String fromLocation;
	private String toLocation;
	private CodeAndDescriptionDTO numberOfPax;
	private CodeAndDescriptionDTO referredBy;
	private CodeAndDescriptionDTO dailyCommuter;
	private CodeAndDescriptionDTO vehicleType;

	private CodeAndDescriptionDTO numberOfSeater;
	private CodeAndDescriptionDTO typeOfCar;

	private String comments;
	private String status;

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

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getWhatsAppNumber() {
		return whatsAppNumber;
	}

	public void setWhatsAppNumber(String whatsAppNumber) {
		this.whatsAppNumber = whatsAppNumber;
	}

	public CodeAndDescriptionDTO getGender() {
		return gender;
	}

	public void setGender(CodeAndDescriptionDTO gender) {
		this.gender = gender;
	}

	public CodeAndDescriptionDTO getReferredBy() {
		return referredBy;
	}

	public void setReferredBy(CodeAndDescriptionDTO referredBy) {
		this.referredBy = referredBy;
	}

	public CodeAndDescriptionDTO getDailyCommuter() {
		return dailyCommuter;
	}

	public void setDailyCommuter(CodeAndDescriptionDTO dailyCommuter) {
		this.dailyCommuter = dailyCommuter;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getFromLocation() {
		return fromLocation;
	}

	public void setFromLocation(String fromLocation) {
		this.fromLocation = fromLocation;
	}

	public String getToLocation() {
		return toLocation;
	}

	public void setToLocation(String toLocation) {
		this.toLocation = toLocation;
	}

	public CodeAndDescriptionDTO getNumberOfPax() {
		return numberOfPax;
	}

	public void setNumberOfPax(CodeAndDescriptionDTO numberOfPax) {
		this.numberOfPax = numberOfPax;
	}

	public CodeAndDescriptionDTO getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(CodeAndDescriptionDTO vehicleType) {
		this.vehicleType = vehicleType;
	}

	public CodeAndDescriptionDTO getTypeOfEnquiry() {
		return typeOfEnquiry;
	}

	public void setTypeOfEnquiry(CodeAndDescriptionDTO typeOfEnquiry) {
		this.typeOfEnquiry = typeOfEnquiry;
	}

	public CodeAndDescriptionDTO getTypeOfCar() {
		return typeOfCar;
	}

	public void setTypeOfCar(CodeAndDescriptionDTO typeOfCar) {
		this.typeOfCar = typeOfCar;
	}

	public LocalDate getEventDate() {
		return eventDate;
	}

	public void setEventDate(LocalDate eventDate) {
		this.eventDate = eventDate;
	}

	public String getEventTime() {
		return eventTime;
	}

	public void setEventTime(String eventTime) {
		this.eventTime = eventTime;
	}

	public CodeAndDescriptionDTO getNumberOfSeater() {
		return numberOfSeater;
	}

	public void setNumberOfSeater(CodeAndDescriptionDTO numberOfSeater) {
		this.numberOfSeater = numberOfSeater;
	}

	@Override
	public String toString() {
		return "WeddingCarEnquiryVo [typeOfEnquiry=" + typeOfEnquiry + ", firstName=" + firstName + ", lastName="
				+ lastName + ", mobileNumber=" + mobileNumber + ", whatsAppNumber=" + whatsAppNumber + ", email="
				+ email + ", gender=" + gender + ", eventDate=" + eventDate + ", eventTime=" + eventTime
				+ ", fromLocation=" + fromLocation + ", toLocation=" + toLocation + ", numberOfPax=" + numberOfPax
				+ ", referredBy=" + referredBy + ", dailyCommuter=" + dailyCommuter + ", vehicleType=" + vehicleType
				+ ", numberOfSeater=" + numberOfSeater + ", typeOfCar=" + typeOfCar + ", comments=" + comments
				+ ", status=" + status + "]";
	}

}
