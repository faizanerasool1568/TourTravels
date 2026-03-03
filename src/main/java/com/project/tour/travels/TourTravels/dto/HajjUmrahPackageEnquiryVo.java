package com.project.tour.travels.TourTravels.dto;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

public class HajjUmrahPackageEnquiryVo extends AbstractDTO {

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
	private LocalDate fromDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate toDate;
	private String fromTime;
	private String toTime;

	private String city;
	private CodeAndDescriptionDTO passportStatus;
	private CodeAndDescriptionDTO numberOfPax;
	private CodeAndDescriptionDTO referredBy;
	private CodeAndDescriptionDTO dailyCommuter;
	private CodeAndDescriptionDTO state;

	private CodeAndDescriptionDTO packageType;
	private CodeAndDescriptionDTO specialAssistance;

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

	public LocalDate getFromDate() {
		return fromDate;
	}

	public void setFromDate(LocalDate fromDate) {
		this.fromDate = fromDate;
	}

	public LocalDate getToDate() {
		return toDate;
	}

	public void setToDate(LocalDate toDate) {
		this.toDate = toDate;
	}

	public String getFromTime() {
		return fromTime;
	}

	public void setFromTime(String fromTime) {
		this.fromTime = fromTime;
	}

	public String getToTime() {
		return toTime;
	}

	public void setToTime(String toTime) {
		this.toTime = toTime;
	}

	public CodeAndDescriptionDTO getNumberOfPax() {
		return numberOfPax;
	}

	public void setNumberOfPax(CodeAndDescriptionDTO numberOfPax) {
		this.numberOfPax = numberOfPax;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public CodeAndDescriptionDTO getPassportStatus() {
		return passportStatus;
	}

	public void setPassportStatus(CodeAndDescriptionDTO passportStatus) {
		this.passportStatus = passportStatus;
	}

	public CodeAndDescriptionDTO getState() {
		return state;
	}

	public void setState(CodeAndDescriptionDTO state) {
		this.state = state;
	}

	public CodeAndDescriptionDTO getPackageType() {
		return packageType;
	}

	public void setPackageType(CodeAndDescriptionDTO packageType) {
		this.packageType = packageType;
	}

	public CodeAndDescriptionDTO getSpecialAssistance() {
		return specialAssistance;
	}

	public void setSpecialAssistance(CodeAndDescriptionDTO specialAssistance) {
		this.specialAssistance = specialAssistance;
	}

	public CodeAndDescriptionDTO getTypeOfEnquiry() {
		return typeOfEnquiry;
	}

	public void setTypeOfEnquiry(CodeAndDescriptionDTO typeOfEnquiry) {
		this.typeOfEnquiry = typeOfEnquiry;
	}

	@Override
	public String toString() {
		return "HajjUmrahPackageEnquiryVo [typeOfEnquiry=" + typeOfEnquiry + ", firstName=" + firstName + ", lastName="
				+ lastName + ", mobileNumber=" + mobileNumber + ", whatsAppNumber=" + whatsAppNumber + ", email="
				+ email + ", gender=" + gender + ", fromDate=" + fromDate + ", toDate=" + toDate + ", fromTime="
				+ fromTime + ", toTime=" + toTime + ", city=" + city + ", passportStatus=" + passportStatus
				+ ", numberOfPax=" + numberOfPax + ", referredBy=" + referredBy + ", dailyCommuter=" + dailyCommuter
				+ ", state=" + state + ", packageType=" + packageType + ", specialAssistance=" + specialAssistance
				+ ", comments=" + comments + ", status=" + status + "]";
	}

}
