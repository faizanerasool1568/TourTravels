package com.project.tour.travels.TourTravels.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

public class BusinessPartnerProfileVo extends AbstractDTO {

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

	private String roomNumber;
	private String nagar;
	private String pinCode;
	private String street;
	private String nearBy;
	private CodeAndDescriptionDTO referredBy;

	private String permanentRoomNumber;
	private String permanentNagar;
	private String permanentPinCode;
	private String permanentStreet;
	private String permanentNearBy;
	private CodeAndDescriptionDTO experience;

	private String companyName;
	private String gstNumber;
	private String shopNumber;
	private String companyNagar;
	private String companyPinCode;
	private String companyStreet;
	private String companyNearBy;

	private String agreementId;
	private BigDecimal agreementAmount;
	private CodeAndDescriptionDTO lockingPeriod;
	private CodeAndDescriptionDTO companyNoticePeriod;
	private CodeAndDescriptionDTO agreementReviewer;
	private CodeAndDescriptionDTO breakingPenalty;
	private CodeAndDescriptionDTO partnerNoticePeriod;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate dateOfAgreement;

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

	public CodeAndDescriptionDTO getExperience() {
		return experience;
	}

	public void setExperience(CodeAndDescriptionDTO experience) {
		this.experience = experience;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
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

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getGstNumber() {
		return gstNumber;
	}

	public void setGstNumber(String gstNumber) {
		this.gstNumber = gstNumber;
	}

	public String getAgreementId() {
		return agreementId;
	}

	public void setAgreementId(String agreementId) {
		this.agreementId = agreementId;
	}

	public BigDecimal getAgreementAmount() {
		return agreementAmount;
	}

	public void setAgreementAmount(BigDecimal agreementAmount) {
		this.agreementAmount = agreementAmount;
	}

	public CodeAndDescriptionDTO getLockingPeriod() {
		return lockingPeriod;
	}

	public void setLockingPeriod(CodeAndDescriptionDTO lockingPeriod) {
		this.lockingPeriod = lockingPeriod;
	}

	public CodeAndDescriptionDTO getCompanyNoticePeriod() {
		return companyNoticePeriod;
	}

	public void setCompanyNoticePeriod(CodeAndDescriptionDTO companyNoticePeriod) {
		this.companyNoticePeriod = companyNoticePeriod;
	}

	public CodeAndDescriptionDTO getAgreementReviewer() {
		return agreementReviewer;
	}

	public void setAgreementReviewer(CodeAndDescriptionDTO agreementReviewer) {
		this.agreementReviewer = agreementReviewer;
	}

	public CodeAndDescriptionDTO getBreakingPenalty() {
		return breakingPenalty;
	}

	public void setBreakingPenalty(CodeAndDescriptionDTO breakingPenalty) {
		this.breakingPenalty = breakingPenalty;
	}

	public CodeAndDescriptionDTO getPartnerNoticePeriod() {
		return partnerNoticePeriod;
	}

	public void setPartnerNoticePeriod(CodeAndDescriptionDTO partnerNoticePeriod) {
		this.partnerNoticePeriod = partnerNoticePeriod;
	}

	public LocalDate getDateOfAgreement() {
		return dateOfAgreement;
	}

	public void setDateOfAgreement(LocalDate dateOfAgreement) {
		this.dateOfAgreement = dateOfAgreement;
	}

	@Override
	public String toString() {
		return "BusinessPartnerProfileVo [firstName=" + firstName + ", lastName=" + lastName + ", mobileNumber="
				+ mobileNumber + ", whatsAppNumber=" + whatsAppNumber + ", email=" + email + ", gender=" + gender
				+ ", roomNumber=" + roomNumber + ", nagar=" + nagar + ", pinCode=" + pinCode + ", street=" + street
				+ ", nearBy=" + nearBy + ", referredBy=" + referredBy + ", permanentRoomNumber=" + permanentRoomNumber
				+ ", permanentNagar=" + permanentNagar + ", permanentPinCode=" + permanentPinCode + ", permanentStreet="
				+ permanentStreet + ", permanentNearBy=" + permanentNearBy + ", experience=" + experience
				+ ", companyName=" + companyName + ", gstNumber=" + gstNumber + ", shopNumber=" + shopNumber
				+ ", companyNagar=" + companyNagar + ", companyPinCode=" + companyPinCode + ", companyStreet="
				+ companyStreet + ", companyNearBy=" + companyNearBy + ", agreementId=" + agreementId
				+ ", agreementAmount=" + agreementAmount + ", lockingPeriod=" + lockingPeriod + ", companyNoticePeriod="
				+ companyNoticePeriod + ", agreementReviewer=" + agreementReviewer + ", breakingPenalty="
				+ breakingPenalty + ", partnerNoticePeriod=" + partnerNoticePeriod + ", dateOfAgreement="
				+ dateOfAgreement + ", comments=" + comments + ", status=" + status + ", getMobileNumber()="
				+ getMobileNumber() + ", getEmail()=" + getEmail() + ", getFirstName()=" + getFirstName()
				+ ", getLastName()=" + getLastName() + ", getWhatsAppNumber()=" + getWhatsAppNumber() + ", getGender()="
				+ getGender() + ", getRoomNumber()=" + getRoomNumber() + ", getNagar()=" + getNagar()
				+ ", getPinCode()=" + getPinCode() + ", getReferredBy()=" + getReferredBy() + ", getStreet()="
				+ getStreet() + ", getNearBy()=" + getNearBy() + ", getComments()=" + getComments() + ", getStatus()="
				+ getStatus() + ", getPermanentRoomNumber()=" + getPermanentRoomNumber() + ", getPermanentNagar()="
				+ getPermanentNagar() + ", getPermanentPinCode()=" + getPermanentPinCode() + ", getPermanentStreet()="
				+ getPermanentStreet() + ", getPermanentNearBy()=" + getPermanentNearBy() + ", getExperience()="
				+ getExperience() + ", getCompanyName()=" + getCompanyName() + ", getShopNumber()=" + getShopNumber()
				+ ", getCompanyNagar()=" + getCompanyNagar() + ", getCompanyPinCode()=" + getCompanyPinCode()
				+ ", getCompanyStreet()=" + getCompanyStreet() + ", getCompanyNearBy()=" + getCompanyNearBy()
				+ ", getGstNumber()=" + getGstNumber() + ", getAgreementId()=" + getAgreementId()
				+ ", getAgreementAmount()=" + getAgreementAmount() + ", getLockingPeriod()=" + getLockingPeriod()
				+ ", getCompanyNoticePeriod()=" + getCompanyNoticePeriod() + ", getAgreementReviewer()="
				+ getAgreementReviewer() + ", getBreakingPenalty()=" + getBreakingPenalty()
				+ ", getPartnerNoticePeriod()=" + getPartnerNoticePeriod() + ", getDateOfAgreement()="
				+ getDateOfAgreement() + ", getExtras()=" + getExtras() + ", getAadharFileName()=" + getAadharFileName()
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
