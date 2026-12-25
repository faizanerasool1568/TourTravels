package com.project.tour.travels.TourTravels.domain;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "INF_WEDDING_CAR_ENQUIRY")
////@SequenceGenerator(initialValue = 1, allocationSize = 1, name = "weddinggen", sequenceName = "INF_WEDDING_CAR_ENQUIRY_SEQ")
//@Cache(region = "baseDomainCache", usage = CacheConcurrencyStrategy.READ_ONLY)
public class WeddingCarEnquiry extends EnquiryCommonEntity {

	private static final long serialVersionUID = -2600136362917470259L;

	@OneToOne
	@JoinColumn(name = "VEHICLE_TYPE_ID")
	private ConfigurationValue vehicleType;

	@Column(name = "EVENT_DATE")
	private LocalDate eventDate;

	@Column(name = "EVENT_TIME")
	private String eventTime;

	@Column(name = "FROM_LOCATION")
	private String fromLocation;

	@Column(name = "TO_LOCATION")
	private String toLocation;

	@OneToOne
	@JoinColumn(name = "NUMBER_OF_PAX_ID")
	private ConfigurationValue numberOfPax;

	@OneToOne
	@JoinColumn(name = "REFER_BY_ID")
	private ConfigurationValue referById;

	@OneToOne
	@JoinColumn(name = "DAILY_COMMUTER_ID")
	private ConfigurationValue dailyCommuterId;

	@OneToOne
	@JoinColumn(name = "CAR_TYPE_ID")
	private ConfigurationValue typeOfCar;

	@OneToOne
	@JoinColumn(name = "NUMBER_OF_SEATER_ID")
	private ConfigurationValue numberOfSeater;

	public void setFromLocation(String fromLocation) {
		this.fromLocation = fromLocation;
	}

	public String getToLocation() {
		return toLocation;
	}

	public void setToLocation(String toLocation) {
		this.toLocation = toLocation;
	}

	public ConfigurationValue getNumberOfPax() {
		return numberOfPax;
	}

	public void setNumberOfPax(ConfigurationValue numberOfPax) {
		this.numberOfPax = numberOfPax;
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

	public ConfigurationValue getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(ConfigurationValue vehicleType) {
		this.vehicleType = vehicleType;
	}

	public String getFromLocation() {
		return fromLocation;
	}

	public ConfigurationValue getTypeOfCar() {
		return typeOfCar;
	}

	public void setTypeOfCar(ConfigurationValue typeOfCar) {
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

	public ConfigurationValue getNumberOfSeater() {
		return numberOfSeater;
	}

	public void setNumberOfSeater(ConfigurationValue numberOfSeater) {
		this.numberOfSeater = numberOfSeater;
	}

}