package com.project.tour.travels.TourTravels.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.project.tour.travels.TourTravels.dto.AdminProfileVo;
import com.project.tour.travels.TourTravels.dto.CustomerProfileVo;
import com.project.tour.travels.TourTravels.dto.DriverProfileVo;
import com.project.tour.travels.TourTravels.dto.SearchCriteria;
import com.project.tour.travels.TourTravels.dto.TourTravelPartnerProfileVo;
import com.project.tour.travels.TourTravels.report.dto.AdminReportVo;
import com.project.tour.travels.TourTravels.report.dto.CustomerReportVo;
import com.project.tour.travels.TourTravels.report.dto.DriverReportVo;
import com.project.tour.travels.TourTravels.report.dto.TourTravelPartnerReportVo;

@Mapper
public interface ReportMapper {

	List<AdminProfileVo> getAdminProfileReport(SearchCriteria vo);

	List<CustomerProfileVo> getCustomerProfileReport(SearchCriteria vo);

	List<DriverProfileVo> getDriverProfileReport(SearchCriteria vo);

	List<TourTravelPartnerProfileVo> getTourPartnerReport(SearchCriteria vo);

	List<AdminReportVo> getAdminReportDownload(SearchCriteria vo);

	List<CustomerReportVo> getCustomerReportDownload(SearchCriteria vo);

	List<DriverReportVo> getDriverReportDownload(SearchCriteria vo);

	List<TourTravelPartnerReportVo> getTourPartnerReportDownload(SearchCriteria vo);

}
