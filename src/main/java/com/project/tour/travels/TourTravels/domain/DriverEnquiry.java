package com.project.tour.travels.TourTravels.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "INF_DRIVER_ENQUIRY")
//@SequenceGenerator(initialValue = 1, allocationSize = 1, name = "drivergen", sequenceName = "INF_DRIVER_ENQUIRY_SEQ")
//@Cache(region = "baseDomainCache", usage = CacheConcurrencyStrategy.READ_ONLY)
public class DriverEnquiry extends EnquiryCommonEntity {

	private static final long serialVersionUID = -2600136362917470259L;

	@OneToOne
	@JoinColumn(name = "STATE_ID")
	private ConfigurationValue state;

	@Column(name = "CITY")
	private String city;

	@OneToOne
	@JoinColumn(name = "INDUSTRY_EXPERIENCE_ID")
	private ConfigurationValue industryExperience;

	@OneToOne
	@JoinColumn(name = "REFER_BY_ID")
	private ConfigurationValue referById;

	@OneToOne
	@JoinColumn(name = "DAILY_COMMUTER_ID")
	private ConfigurationValue dailyCommuterId;

	@OneToOne
	@JoinColumn(name = "POLICE_VERIFICATION_ID")
	private ConfigurationValue policeVerificationId;

	@OneToOne
	@JoinColumn(name = "NUMBER_OF_YEAR_ID")
	private ConfigurationValue numberOfYear;

	@OneToOne
	@JoinColumn(name = "TR_LICENSE_ID")
	private ConfigurationValue trLicense;

	@OneToOne
	@JoinColumn(name = "MUMBAI_EXPERIENCE_ID")
	private ConfigurationValue mumbaiExperience;

	public ConfigurationValue getPoliceVerificationId() {
		return policeVerificationId;
	}

	public void setPoliceVerificationId(ConfigurationValue policeVerificationId) {
		this.policeVerificationId = policeVerificationId;
	}

	public ConfigurationValue getReferById() {
		return referById;
	}

	public void setReferById(ConfigurationValue referById) {
		this.referById = referById;
	}

	public ConfigurationValue getDailyCommuterId() {
		return dailyCommuterId;
	}

	public void setDailyCommuterId(ConfigurationValue dailyCommuterId) {
		this.dailyCommuterId = dailyCommuterId;
	}

	public ConfigurationValue getState() {
		return state;
	}

	public void setState(ConfigurationValue state) {
		this.state = state;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public ConfigurationValue getIndustryExperience() {
		return industryExperience;
	}

	public void setIndustryExperience(ConfigurationValue industryExperience) {
		this.industryExperience = industryExperience;
	}

	public ConfigurationValue getNumberOfYear() {
		return numberOfYear;
	}

	public void setNumberOfYear(ConfigurationValue numberOfYear) {
		this.numberOfYear = numberOfYear;
	}

	public ConfigurationValue getTrLicense() {
		return trLicense;
	}

	public void setTrLicense(ConfigurationValue trLicense) {
		this.trLicense = trLicense;
	}

	public ConfigurationValue getMumbaiExperience() {
		return mumbaiExperience;
	}

	public void setMumbaiExperience(ConfigurationValue mumbaiExperience) {
		this.mumbaiExperience = mumbaiExperience;
	}

}