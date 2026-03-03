package com.project.tour.travels.TourTravels.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

public class DriverProfileVo extends AbstractDTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8694186944446538174L;
	private String firstName;
	private String lastName;
	private String mobileNumber;
	private String whatsAppNumber;
	private String email;
	private CodeAndDescriptionDTO gender;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate dateOfJoining;

	private String roomNumber;
	private String nagar;
	private String pinCode;
	private String street;
	private String nearBy;
	private CodeAndDescriptionDTO referredBy;
	private CodeAndDescriptionDTO dailyCommuter;

	private String permanentRoomNumber;
	private String permanentNagar;
	private String permanentPinCode;
	private String permanentStreet;
	private String permanentNearBy;
	private String experience;
	private CodeAndDescriptionDTO touristLicense;

	private String companyName;
	private String managerMobileNumber;
	private String managerName;
	private String managerEmail;

	private String shopNumber;
	private String companyNagar;
	private String companyPinCode;
	private String companyStreet;
	private String companyNearBy;

	private BigDecimal currentSalary;
	private BigDecimal approvedSalary;
	private BigDecimal expectedSalary;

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

	public String getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(String roomNumber) {
		this.roomNumber = roomNumber;
	}

	public String getNagar() {
		return nagar;
	}

	public void setNagar(String nagar) {
		this.nagar = nagar;
	}

	public String getPinCode() {
		return pinCode;
	}

	public void setPinCode(String pinCode) {
		this.pinCode = pinCode;
	}

	public CodeAndDescriptionDTO getReferredBy() {
		return referredBy;
	}

	public void setReferredBy(CodeAndDescriptionDTO referredBy) {
		this.referredBy = referredBy;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getNearBy() {
		return nearBy;
	}

	public void setNearBy(String nearBy) {
		this.nearBy = nearBy;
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

	public LocalDate getDateOfJoining() {
		return dateOfJoining;
	}

	public void setDateOfJoining(LocalDate dateOfJoining) {
		this.dateOfJoining = dateOfJoining;
	}

	public String getPermanentRoomNumber() {
		return permanentRoomNumber;
	}

	public void setPermanentRoomNumber(String permanentRoomNumber) {
		this.permanentRoomNumber = permanentRoomNumber;
	}

	public String getPermanentNagar() {
		return permanentNagar;
	}

	public void setPermanentNagar(String permanentNagar) {
		this.permanentNagar = permanentNagar;
	}

	public String getPermanentPinCode() {
		return permanentPinCode;
	}

	public void setPermanentPinCode(String permanentPinCode) {
		this.permanentPinCode = permanentPinCode;
	}

	public String getPermanentStreet() {
		return permanentStreet;
	}

	public void setPermanentStreet(String permanentStreet) {
		this.permanentStreet = permanentStreet;
	}

	public String getPermanentNearBy() {
		return permanentNearBy;
	}

	public void setPermanentNearBy(String permanentNearBy) {
		this.permanentNearBy = permanentNearBy;
	}

	public CodeAndDescriptionDTO getTouristLicense() {
		return touristLicense;
	}

	public void setTouristLicense(CodeAndDescriptionDTO touristLicense) {
		this.touristLicense = touristLicense;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getManagerMobileNumber() {
		return managerMobileNumber;
	}

	public void setManagerMobileNumber(String managerMobileNumber) {
		this.managerMobileNumber = managerMobileNumber;
	}

	public String getManagerName() {
		return managerName;
	}

	public void setManagerName(String managerName) {
		this.managerName = managerName;
	}

	public String getManagerEmail() {
		return managerEmail;
	}

	public void setManagerEmail(String managerEmail) {
		this.managerEmail = managerEmail;
	}

	public String getShopNumber() {
		return shopNumber;
	}

	public void setShopNumber(String shopNumber) {
		this.shopNumber = shopNumber;
	}

	public String getCompanyNagar() {
		return companyNagar;
	}

	public void setCompanyNagar(String companyNagar) {
		this.companyNagar = companyNagar;
	}

	public String getCompanyPinCode() {
		return companyPinCode;
	}

	public void setCompanyPinCode(String companyPinCode) {
		this.companyPinCode = companyPinCode;
	}

	public String getCompanyStreet() {
		return companyStreet;
	}

	public void setCompanyStreet(String companyStreet) {
		this.companyStreet = companyStreet;
	}

	public String getCompanyNearBy() {
		return companyNearBy;
	}

	public void setCompanyNearBy(String companyNearBy) {
		this.companyNearBy = companyNearBy;
	}

	public BigDecimal getCurrentSalary() {
		return currentSalary;
	}

	public void setCurrentSalary(BigDecimal currentSalary) {
		this.currentSalary = currentSalary;
	}

	public BigDecimal getApprovedSalary() {
		return approvedSalary;
	}

	public void setApprovedSalary(BigDecimal approvedSalary) {
		this.approvedSalary = approvedSalary;
	}

	public BigDecimal getExpectedSalary() {
		return expectedSalary;
	}

	public void setExpectedSalary(BigDecimal expectedSalary) {
		this.expectedSalary = expectedSalary;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getExperience() {
		return experience;
	}

	public void setExperience(String experience) {
		this.experience = experience;
	}

	public boolean experienceDriver() {
		if (this.getExperience() != null && !"FRESHER".equals(this.getExperience()))
			return true;
		return false;
	}

	@Override
	public String toString() {
		return "DriverProfileVo [firstName=" + firstName + ", lastName=" + lastName + ", mobileNumber=" + mobileNumber
				+ ", whatsAppNumber=" + whatsAppNumber + ", email=" + email + ", gender=" + gender + ", dateOfJoining="
				+ dateOfJoining + ", roomNumber=" + roomNumber + ", nagar=" + nagar + ", pinCode=" + pinCode
				+ ", street=" + street + ", nearBy=" + nearBy + ", referredBy=" + referredBy + ", dailyCommuter="
				+ dailyCommuter + ", permanentRoomNumber=" + permanentRoomNumber + ", permanentNagar=" + permanentNagar
				+ ", permanentPinCode=" + permanentPinCode + ", permanentStreet=" + permanentStreet
				+ ", permanentNearBy=" + permanentNearBy + ", experience=" + experience + ", touristLicense="
				+ touristLicense + ", companyName=" + companyName + ", managerMobileNumber=" + managerMobileNumber
				+ ", managerName=" + managerName + ", managerEmail=" + managerEmail + ", shopNumber=" + shopNumber
				+ ", companyNagar=" + companyNagar + ", companyPinCode=" + companyPinCode + ", companyStreet="
				+ companyStreet + ", companyNearBy=" + companyNearBy + ", currentSalary=" + currentSalary
				+ ", approvedSalary=" + approvedSalary + ", expectedSalary=" + expectedSalary + ", comments=" + comments
				+ ", status=" + status + ", getMobileNumber()=" + getMobileNumber() + ", getEmail()=" + getEmail()
				+ ", getFirstName()=" + getFirstName() + ", getLastName()=" + getLastName() + ", getWhatsAppNumber()="
				+ getWhatsAppNumber() + ", getGender()=" + getGender() + ", getRoomNumber()=" + getRoomNumber()
				+ ", getNagar()=" + getNagar() + ", getPinCode()=" + getPinCode() + ", getReferredBy()="
				+ getReferredBy() + ", getStreet()=" + getStreet() + ", getNearBy()=" + getNearBy()
				+ ", getDailyCommuter()=" + getDailyCommuter() + ", getComments()=" + getComments() + ", getStatus()="
				+ getStatus() + ", getDateOfJoining()=" + getDateOfJoining() + ", getPermanentRoomNumber()="
				+ getPermanentRoomNumber() + ", getPermanentNagar()=" + getPermanentNagar() + ", getPermanentPinCode()="
				+ getPermanentPinCode() + ", getPermanentStreet()=" + getPermanentStreet() + ", getPermanentNearBy()="
				+ getPermanentNearBy() + ", getExperience()=" + getExperience() + ", getTouristLicense()="
				+ getTouristLicense() + ", getCompanyName()=" + getCompanyName() + ", getManagerMobileNumber()="
				+ getManagerMobileNumber() + ", getManagerName()=" + getManagerName() + ", getManagerEmail()="
				+ getManagerEmail() + ", getShopNumber()=" + getShopNumber() + ", getCompanyNagar()="
				+ getCompanyNagar() + ", getCompanyPinCode()=" + getCompanyPinCode() + ", getCompanyStreet()="
				+ getCompanyStreet() + ", getCompanyNearBy()=" + getCompanyNearBy() + ", getCurrentSalary()="
				+ getCurrentSalary() + ", getApprovedSalary()=" + getApprovedSalary() + ", getExpectedSalary()="
				+ getExpectedSalary() + ", getExtras()=" + getExtras() + ", getAadharFileName()=" + getAadharFileName()
				+ ", getAadharUploadFile()=" + getAadharUploadFile() + ", getAadharDocumentId()="
				+ getAadharDocumentId() + ", getPanFileName()=" + getPanFileName() + ", getPanUploadFile()="
				+ getPanUploadFile() + ", getPanDocumentId()=" + getPanDocumentId() + ", getDlFileName()="
				+ getDlFileName() + ", getDlUploadFile()=" + getDlUploadFile() + ", getDlDocumentId()="
				+ getDlDocumentId() + ", getBillFileName()=" + getBillFileName() + ", getBillUploadFile()="
				+ getBillUploadFile() + ", getBillDocumentId()=" + getBillDocumentId() + ", getOtherFileName()="
				+ getOtherFileName() + ", getOtherUploadFile()=" + getOtherUploadFile() + ", getOtherDocumentId()="
				+ getOtherDocumentId() + ", getGhumastaFileName()=" + getGhumastaFileName()
				+ ", getGhumastaUploadFile()=" + getGhumastaUploadFile() + ", getGhumastaDocumentId()="
				+ getGhumastaDocumentId() + ", getAdvPayRecpFileName()=" + getAdvPayRecpFileName()
				+ ", getAdvPayRecpUploadFile()=" + getAdvPayRecpUploadFile() + ", getAdvPayRecpDocumentId()="
				+ getAdvPayRecpDocumentId() + ", getFullPayRecpFileName()=" + getFullPayRecpFileName()
				+ ", getFullPayRecpUploadFile()=" + getFullPayRecpUploadFile() + ", getFullPayRecpDocumentId()="
				+ getFullPayRecpDocumentId() + ", getId()=" + getId() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}

}
