package com.project.tour.travels.TourTravels.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.project.tour.travels.TourTravels.dto.AdminProfileVo;
import com.project.tour.travels.TourTravels.dto.CustomerProfileVo;
import com.project.tour.travels.TourTravels.dto.SearchCriteria;

@Mapper
public interface ReportMapper {

	List<AdminProfileVo> getAdminProfileReport(SearchCriteria vo);

	List<CustomerProfileVo> getCustomerProfileReport(SearchCriteria vo);

}
