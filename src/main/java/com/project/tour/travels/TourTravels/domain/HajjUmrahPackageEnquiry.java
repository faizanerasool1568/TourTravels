package com.project.tour.travels.TourTravels.domain;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "INF_HAJJ_UMRAH_PACKAGE_ENQUIRY")
//@SequenceGenerator(initialValue = 1, allocationSize = 1, name = "hajjgen", sequenceName = "INF_HAJJ_UMRAH_PACKAGE_ENQUIRY_SEQ")
//@Cache(region = "baseDomainCache", usage = CacheConcurrencyStrategy.READ_ONLY)
public class HajjUmrahPackageEnquiry extends EnquiryCommonEntity {

	private static final long serialVersionUID = -2600136362917470259L;

	@OneToOne
	@JoinColumn(name = "STATE_ID")
	private ConfigurationValue state;

	@Column(name = "FROM_DATE")
	private LocalDate fromDate;

	@Column(name = "TO_DATE")
	private LocalDate toDate;

	@Column(name = "FROM_TIME")
	private String fromTime;

	@Column(name = "TO_TIME")
	private String toTime;

	@Column(name = "CITY")
	private String city;

	@OneToOne
	@JoinColumn(name = "NUMBER_OF_PAX_ID")
	private ConfigurationValue numberOfPax;

	@OneToOne
	@JoinColumn(name = "REFER_BY_ID")
	private ConfigurationValue referBy;

	@OneToOne
	@JoinColumn(name = "DAILY_COMMUTER_ID")
	private ConfigurationValue dailyCommuter;

	@OneToOne
	@JoinColumn(name = "PACKAGE_TYPE_ID")
	private ConfigurationValue packageType;

	@OneToOne
	@JoinColumn(name = "SPECIAL_ASSISTANCE_ID")
	private ConfigurationValue specialAssistance;

	@OneToOne
	@JoinColumn(name = "PASSPORT_STATUS_ID")
	private ConfigurationValue passportStatus;

	public String getToTime() {
		return toTime;
	}

	public ConfigurationValue getNumberOfPax() {
		return numberOfPax;
	}

	public void setNumberOfPax(ConfigurationValue numberOfPax) {
		this.numberOfPax = numberOfPax;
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

	public ConfigurationValue getReferBy() {
		return referBy;
	}

	public void setReferBy(ConfigurationValue referBy) {
		this.referBy = referBy;
	}

	public ConfigurationValue getDailyCommuter() {
		return dailyCommuter;
	}

	public void setDailyCommuter(ConfigurationValue dailyCommuter) {
		this.dailyCommuter = dailyCommuter;
	}

	public ConfigurationValue getPackageType() {
		return packageType;
	}

	public void setPackageType(ConfigurationValue packageType) {
		this.packageType = packageType;
	}

	public ConfigurationValue getSpecialAssistance() {
		return specialAssistance;
	}

	public void setSpecialAssistance(ConfigurationValue specialAssistance) {
		this.specialAssistance = specialAssistance;
	}

	public ConfigurationValue getPassportStatus() {
		return passportStatus;
	}

	public void setPassportStatus(ConfigurationValue passportStatus) {
		this.passportStatus = passportStatus;
	}

	public void setToTime(String toTime) {
		this.toTime = toTime;
	}

}