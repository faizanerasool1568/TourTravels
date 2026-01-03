package com.project.tour.travels.TourTravels.dto;

public class CustomerProfileVo extends AbstractDTO {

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
	private String comments;
	private CodeAndDescriptionDTO referredBy;
	private CodeAndDescriptionDTO dailyCommuter;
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

	@Override
	public String toString() {
		return "CustomerProfileVo [firstName=" + firstName + ", lastName=" + lastName + ", mobileNumber=" + mobileNumber
				+ ", whatsAppNumber=" + whatsAppNumber + ", email=" + email + ", gender=" + gender + ", roomNumber="
				+ roomNumber + ", nagar=" + nagar + ", pinCode=" + pinCode + ", street=" + street + ", nearBy=" + nearBy
				+ ", comments=" + comments + ", referredBy=" + referredBy + ", dailyCommuter=" + dailyCommuter
				+ ", status=" + status + ", getMobileNumber()=" + getMobileNumber() + ", getEmail()=" + getEmail()
				+ ", getFirstName()=" + getFirstName() + ", getLastName()=" + getLastName() + ", getWhatsAppNumber()="
				+ getWhatsAppNumber() + ", getGender()=" + getGender() + ", getRoomNumber()=" + getRoomNumber()
				+ ", getNagar()=" + getNagar() + ", getPinCode()=" + getPinCode() + ", getReferredBy()="
				+ getReferredBy() + ", getStreet()=" + getStreet() + ", getNearBy()=" + getNearBy()
				+ ", getDailyCommuter()=" + getDailyCommuter() + ", getComments()=" + getComments() + ", getStatus()="
				+ getStatus() + ", getExtras()=" + getExtras() + ", getAadharFileName()=" + getAadharFileName()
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
