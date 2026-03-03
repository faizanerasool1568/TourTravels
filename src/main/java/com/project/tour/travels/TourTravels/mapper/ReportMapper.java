package com.project.tour.travels.TourTravels.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.project.tour.travels.TourTravels.dto.AdminProfileVo;
import com.project.tour.travels.TourTravels.dto.AirportEnquiryVo;
import com.project.tour.travels.TourTravels.dto.AirportRegisterVo;
import com.project.tour.travels.TourTravels.dto.BookAppointmentVo;
import com.project.tour.travels.TourTravels.dto.BusinessPartnerEnquiryVo;
import com.project.tour.travels.TourTravels.dto.BusinessPartnerProfileVo;
import com.project.tour.travels.TourTravels.dto.CustomerProfileVo;
import com.project.tour.travels.TourTravels.dto.DriverEnquiryVo;
import com.project.tour.travels.TourTravels.dto.DriverProfileVo;
import com.project.tour.travels.TourTravels.dto.HajjUmrahPackageEnquiryVo;
import com.project.tour.travels.TourTravels.dto.HolidayPackageEnquiryVo;
import com.project.tour.travels.TourTravels.dto.OutstationEnquiryVo;
import com.project.tour.travels.TourTravels.dto.OutstationVo;
import com.project.tour.travels.TourTravels.dto.RentCarEnquiryVo;
import com.project.tour.travels.TourTravels.dto.SearchCriteria;
import com.project.tour.travels.TourTravels.dto.SellCarVo;
import com.project.tour.travels.TourTravels.dto.TourTravelPartnerProfileVo;
import com.project.tour.travels.TourTravels.dto.UsedCarVo;
import com.project.tour.travels.TourTravels.dto.VehicleVo;
import com.project.tour.travels.TourTravels.dto.WeddingCarEnquiryVo;
import com.project.tour.travels.TourTravels.report.dto.AdminReportVo;
import com.project.tour.travels.TourTravels.report.dto.AirportEnquiryReportVo;
import com.project.tour.travels.TourTravels.report.dto.AirportTripReportVo;
import com.project.tour.travels.TourTravels.report.dto.BookAppointmentReportVo;
import com.project.tour.travels.TourTravels.report.dto.BusinessPartnerEnquiryReportVo;
import com.project.tour.travels.TourTravels.report.dto.BusinessPartnerReportVo;
import com.project.tour.travels.TourTravels.report.dto.CustomerReportVo;
import com.project.tour.travels.TourTravels.report.dto.DriverEnquiryReportVo;
import com.project.tour.travels.TourTravels.report.dto.DriverReportVo;
import com.project.tour.travels.TourTravels.report.dto.HajjUmrahPackageReportVo;
import com.project.tour.travels.TourTravels.report.dto.HolidayPackageReportVo;
import com.project.tour.travels.TourTravels.report.dto.OutstationEnquiryReportVo;
import com.project.tour.travels.TourTravels.report.dto.OutstationReportVo;
import com.project.tour.travels.TourTravels.report.dto.RentCarReportVo;
import com.project.tour.travels.TourTravels.report.dto.SellCarReportVo;
import com.project.tour.travels.TourTravels.report.dto.TourTravelPartnerReportVo;
import com.project.tour.travels.TourTravels.report.dto.UsedCarReportVo;
import com.project.tour.travels.TourTravels.report.dto.VehicleReportVo;
import com.project.tour.travels.TourTravels.report.dto.WeddingCarReportVo;

@Mapper
public interface ReportMapper {

	List<AdminProfileVo> getAdminProfileReport(SearchCriteria vo);

	List<CustomerProfileVo> getCustomerProfileReport(SearchCriteria vo);

	List<DriverProfileVo> getDriverProfileReport(SearchCriteria vo);

	List<TourTravelPartnerProfileVo> getTourPartnerReport(SearchCriteria vo);

	List<BusinessPartnerProfileVo> getBusinessPartnerReport(SearchCriteria vo);

	List<VehicleVo> getVehicleReport(SearchCriteria vo);

	List<OutstationVo> getOutstationReport(SearchCriteria vo);

	List<AirportRegisterVo> getAirportTripReport(SearchCriteria vo);

	List<AirportEnquiryVo> getAirportEnquiryReport(SearchCriteria vo);

	List<HolidayPackageEnquiryVo> getHolidayPacakgeEnquiryReport(SearchCriteria vo);

	List<HajjUmrahPackageEnquiryVo> getHajjUmrahPacakgeEnquiryReport(SearchCriteria vo);

	List<OutstationEnquiryVo> getOutstationEnquiryReport(SearchCriteria vo);

	List<RentCarEnquiryVo> getRentCarEnquiryReport(SearchCriteria vo);

	List<BusinessPartnerEnquiryVo> getBusinessPartnerEnquiryReport(SearchCriteria vo);

	List<DriverEnquiryVo> getDriverEnquiryReport(SearchCriteria vo);

	List<WeddingCarEnquiryVo> getWeddingCarEnquiryReport(SearchCriteria vo);

	List<UsedCarVo> getUsedCarRegisterReport(SearchCriteria vo);

	List<SellCarVo> getSellCarRegisterReport(SearchCriteria vo);

	List<BookAppointmentVo> getBookAppointmentReport(SearchCriteria vo);

	// Download

	List<AdminReportVo> getAdminReportDownload(SearchCriteria vo);

	List<CustomerReportVo> getCustomerReportDownload(SearchCriteria vo);

	List<DriverReportVo> getDriverReportDownload(SearchCriteria vo);

	List<TourTravelPartnerReportVo> getTourPartnerReportDownload(SearchCriteria vo);

	List<BusinessPartnerReportVo> getBusinessPartnerReportDownload(SearchCriteria vo);

	List<VehicleReportVo> getVehicleReportDownload(SearchCriteria vo);

	List<OutstationReportVo> getOutstationReportDownload(SearchCriteria vo);

	List<AirportTripReportVo> getAirportTripReportDownload(SearchCriteria vo);

	List<AirportEnquiryReportVo> getAirportEnquiryReportDownload(SearchCriteria vo);

	List<HolidayPackageReportVo> getHolidayPackageEnquiryReportDownload(SearchCriteria vo);

	List<HajjUmrahPackageReportVo> getHajjUmrahPackageEnquiryReportDownload(SearchCriteria vo);

	List<OutstationEnquiryReportVo> getOutstationEnquiryReportDownload(SearchCriteria vo);

	List<RentCarReportVo> getRentCarEnquiryReportDownload(SearchCriteria vo);

	List<BusinessPartnerEnquiryReportVo> getBusinessPartnerEnquiryReportDownload(SearchCriteria vo);

	List<DriverEnquiryReportVo> getDriverEnquiryReportDownload(SearchCriteria vo);

	List<WeddingCarReportVo> getWeddingCarEnquiryReportDownload(SearchCriteria vo);

	List<UsedCarReportVo> getUsedCarReportDownload(SearchCriteria vo);

	List<SellCarReportVo> getSellCarReportDownload(SearchCriteria vo);
	
	List<BookAppointmentReportVo> getBookAppointmentReportDownload(SearchCriteria vo);


}
