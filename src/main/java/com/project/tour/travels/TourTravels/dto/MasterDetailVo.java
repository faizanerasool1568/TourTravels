package com.project.tour.travels.TourTravels.dto;

public class MasterDetailVo {

	private String code;
	private Long id;

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public MasterDetailVo() {
		super();
		// TODO Auto-generated constructor stub
	}

	public MasterDetailVo(String code) {
		super();
		this.code = code;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public MasterDetailVo(String code, Long id) {
		super();
		this.code = code;
		this.id = id;
	}

}
