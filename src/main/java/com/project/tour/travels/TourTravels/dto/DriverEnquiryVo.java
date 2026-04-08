package com.project.tour.travels.TourTravels.dto;

public class DriverEnquiryVo extends AbstractDTO {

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

	private String city;
	private CodeAndDescriptionDTO state;
	private CodeAndDescriptionDTO referredBy;
	private CodeAndDescriptionDTO dailyCommuter;
	private CodeAndDescriptionDTO policeVerification;
	private CodeAndDescriptionDTO industyExperience;

	private CodeAndDescriptionDTO trLicense;
	private CodeAndDescriptionDTO numberOfYears;
	private CodeAndDescriptionDTO mumbaiExperience;

	private String comments;
	private String status;

	public CodeAndDescriptionDTO getPoliceVerification() {
		return policeVerification;
	}

	public void setPoliceVerification(CodeAndDescriptionDTO policeVerification) {
		this.policeVerification = policeVerification;
	}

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

	public CodeAndDescriptionDTO getTypeOfEnquiry() {
		return typeOfEnquiry;
	}

	public void setTypeOfEnquiry(CodeAndDescriptionDTO typeOfEnquiry) {
		this.typeOfEnquiry = typeOfEnquiry;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public CodeAndDescriptionDTO getState() {
		return state;
	}

	public void setState(CodeAndDescriptionDTO state) {
		this.state = state;
	}

	public CodeAndDescriptionDTO getIndustyExperience() {
		return industyExperience;
	}

	public void setIndustyExperience(CodeAndDescriptionDTO industyExperience) {
		this.industyExperience = industyExperience;
	}

	public CodeAndDescriptionDTO getTrLicense() {
		return trLicense;
	}

	public void setTrLicense(CodeAndDescriptionDTO trLicense) {
		this.trLicense = trLicense;
	}

	public CodeAndDescriptionDTO getNumberOfYears() {
		return numberOfYears;
	}

	public void setNumberOfYears(CodeAndDescriptionDTO numberOfYears) {
		this.numberOfYears = numberOfYears;
	}

	public CodeAndDescriptionDTO getMumbaiExperience() {
		return mumbaiExperience;
	}

	public void setMumbaiExperience(CodeAndDescriptionDTO mumbaiExperience) {
		this.mumbaiExperience = mumbaiExperience;
	}

	@Override
	public String toString() {
		return "DriverEnquiryVo [typeOfEnquiry=" + typeOfEnquiry + ", firstName=" + firstName + ", lastName=" + lastName
				+ ", mobileNumber=" + mobileNumber + ", whatsAppNumber=" + whatsAppNumber + ", email=" + email
				+ ", gender=" + gender + ", city=" + city + ", state=" + state + ", referredBy=" + referredBy
				+ ", dailyCommuter=" + dailyCommuter + ", industyExperience=" + industyExperience + ", trLicense="
				+ trLicense + ", numberOfYears=" + numberOfYears + ", mumbaiExperience=" + mumbaiExperience
				+ ", comments=" + comments + ", status=" + status + "]";
	}

}
