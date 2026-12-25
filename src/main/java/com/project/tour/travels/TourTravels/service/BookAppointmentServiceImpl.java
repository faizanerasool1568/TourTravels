package com.project.tour.travels.TourTravels.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.project.tour.travels.TourTravels.config.SecurityUtils;
import com.project.tour.travels.TourTravels.domain.BookAppointment;
import com.project.tour.travels.TourTravels.domain.QBookAppointment;
import com.project.tour.travels.TourTravels.dto.BookAppointmentVo;
import com.project.tour.travels.TourTravels.dto.CodeAndDescriptionDTO;
import com.project.tour.travels.TourTravels.dto.ErrorConstants;
import com.project.tour.travels.TourTravels.dto.FieldErrorVM;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
import com.project.tour.travels.TourTravels.dto.PageWrapperDTO;
import com.project.tour.travels.TourTravels.dto.SearchCriteria;
import com.project.tour.travels.TourTravels.dto.Tour_Services_Constants;
import com.project.tour.travels.TourTravels.mapper.ReportMapper;
import com.project.tour.travels.TourTravels.repo.BookAppointmentRepository;
import com.project.tour.travels.TourTravels.repo.ConfigurationValueRepository;
import com.project.tour.travels.TourTravels.repo.UserLoginProfileRepository;
import com.querydsl.core.types.dsl.BooleanExpression;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class BookAppointmentServiceImpl extends AbstractCrudService<BookAppointmentVo, UserLoginProfileRepository> {
	private static final Logger LOGGER = LoggerFactory.getLogger(BookAppointmentServiceImpl.class);

	private @Autowired BookAppointmentRepository repository;
	private @Autowired ConfigurationValueRepository configurationValueRepository;
	private @Autowired ReportMapper reportMapper;
	private @Autowired ReportsExcelGenerator reportsExcelGenerator;

	@Autowired
	public BookAppointmentServiceImpl() {
		super(Tour_Services_Constants.BOOK_APPOINTMENT, BookAppointmentServiceImpl.class);
	}

	@Override
	public BookAppointmentVo createOrUpdate(BookAppointmentVo vo, boolean isCreate) {
		BookAppointment vehicle = null;
		if (isCreate) {
			vehicle = new BookAppointment();
		} else {
			vehicle = repository.findOne(vo.getId());
		}
		if (isCreate) {
			vehicle.setCreatedDate(LocalDateTime.now());
			vehicle.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
			vehicle.setModifiedDate(LocalDateTime.now());
			vehicle.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
		} else {
			vehicle.setModifiedDate(LocalDateTime.now());
			vehicle.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
		}
		vehicle.setVehicleType(configurationValueRepository.findOne(vo.getVehicleType().getId()));
		vehicle.setVehicleManufacturer(configurationValueRepository.findOne(vo.getVehicleManufacturer().getId()));
		vehicle.setAppointmentMode(configurationValueRepository.findOne(vo.getAppointmentMode().getId()));
		vehicle.setAppointmentType(configurationValueRepository.findOne(vo.getAppointmentType().getId()));
		vehicle.setPriorityLevel(configurationValueRepository.findOne(vo.getPriorityLevel().getId()));
		vehicle.setVehicleNumber(vo.getVehicleNumber().toLowerCase());
		vehicle.setAppointmentDate(vo.getAppointmentDate());
		vehicle.setAppointmentTime(vo.getAppointmentTime());
		vehicle.setProblemDescription(vo.getProblemDescription());
		vehicle.setFullName(vo.getFullName());
		vehicle.setRegistrationType(configurationValueRepository.findOne(vo.getRegistrationType().getId()));
		vehicle.setEmail(vo.getEmail());
		vehicle.setMobileNumber(vo.getMobileNumber());
		vehicle.setReminderRequired(vo.getReminder());
		if (vo.getReminder().equals("YES"))
			vehicle.setReminderDate(vo.getReminderDate());
		else {
			vehicle.setReminderDate(null);
			vehicle.setComments(vo.getComments());
		}
		vehicle.setStatus(configurationValueRepository.findByConfigurationType_CodeAndCode("COMMON_STATUS", "ACTIVE"));
		vehicle = repository.saveAndFlush(vehicle);
		vo.setId(vehicle.getId());
		return vo;

	}

	@Override
	public void delete(IdentityDTO dto, boolean isDelete) {
		BookAppointment appointment = repository.findOne(dto.getId());
		appointment.setStatus(
				configurationValueRepository.findByConfigurationType_CodeAndCode("COMMON_STATUS", "INACTIVE"));
		appointment.setModifiedDate(LocalDateTime.now());
		appointment.setModifiedBy(SecurityUtils.getCurrentUserLoginProfileId());
		repository.save(appointment);
	}

	@Override
	public BookAppointmentVo mapEntityIntoDTO(Long id, boolean isDelete) {
		BookAppointmentVo buyCarVo = new BookAppointmentVo();
		BookAppointment buySellCar = repository.findOne(id);
		BeanUtils.copyProperties(buySellCar, buyCarVo);
		if (buySellCar.getVehicleType() != null) {
			buyCarVo.setVehicleType(new CodeAndDescriptionDTO(buySellCar.getVehicleType().getId()));
		}
		if (buySellCar.getVehicleManufacturer() != null) {
			buyCarVo.setVehicleManufacturer(new CodeAndDescriptionDTO(buySellCar.getVehicleManufacturer().getId()));
		}
		if (buySellCar.getRegistrationType() != null) {
			buyCarVo.setRegistrationType(new CodeAndDescriptionDTO(buySellCar.getRegistrationType().getId()));
		}
		if (buySellCar.getReminderRequired() != null) {
			buyCarVo.setReminder(buySellCar.getReminderRequired());
		}
		if (buySellCar.getAppointmentMode() != null) {
			buyCarVo.setAppointmentMode(new CodeAndDescriptionDTO(buySellCar.getAppointmentMode().getId()));
		}
		if (buySellCar.getAppointmentType() != null) {
			buyCarVo.setAppointmentType(new CodeAndDescriptionDTO(buySellCar.getAppointmentType().getId()));
		}
		if (buySellCar.getPriorityLevel() != null) {
			buyCarVo.setPriorityLevel(new CodeAndDescriptionDTO(buySellCar.getPriorityLevel().getId()));
		}
		return buyCarVo;
	}

	@Override
	public PageWrapperDTO<BookAppointmentVo> filter(SearchCriteria searchCriteria, Pageable pageable) {
		PageHelper.startPage(pageable.getPageNumber() + 1, pageable.getPageSize());
		List<BookAppointmentVo> usage = reportMapper.getBookAppointmentReport(searchCriteria);
		Page<?> page = (Page<?>) usage;
		org.springframework.data.domain.Page<BookAppointmentVo> pageDto = new PageImpl(page.getResult(), pageable,
				page.getTotal());
		PageWrapperDTO<BookAppointmentVo> pageWrapperDTO = new PageWrapperDTO<BookAppointmentVo>(pageDto);
		return pageWrapperDTO;
	}

	@Override
	public List<FieldErrorVM> isDuplicateRecordExists(BookAppointmentVo Entry) {
		List<FieldErrorVM> errors = new ArrayList<FieldErrorVM>();
		QBookAppointment qVehicle = QBookAppointment.bookAppointment;
		BooleanExpression statusExpr = qVehicle.status.code.in("COMMON_STATUS", "ACTIVE");
		BooleanExpression userIdExpr = qVehicle.vehicleNumber.equalsIgnoreCase(Entry.getVehicleNumber().toLowerCase());
		Long count = repository.count(userIdExpr.and(statusExpr));
		if (count > 0) {
			errors.add(new FieldErrorVM(ErrorConstants.DUPLICATE_RECORD, Entry.getClass().getSimpleName(),
					"vehicleNumber", ErrorConstants.DUPLICATE_USER_RECORD));
		}
		return errors;
	}

	@Override
	public String download(SearchCriteria searchCriteria) {
		String fileName = "";
		@SuppressWarnings("rawtypes")
		List list = new ArrayList();
		list = reportMapper.getBookAppointmentReportDownload(searchCriteria);
		List<String> headers = Arrays.asList("Full Name", "Vehicle Number", "Vehicle Type", "Registration Type",
				"Vehicle Manufacturer", "Email", "Mobile Number", "Appointment Type", "Appointment Mode",
				"Appointment Date", "Appointment Time", "Priority Level", "Problem Description", "Reminder Flag",
				"Reminder Date", "Status", "Last Approver Comments", "Created Date", "Created By");
		searchCriteria.setReportName(Tour_Services_Constants.BOOK_APPOINTMENT);
		try {
			fileName = reportsExcelGenerator.generateReport(list, headers, "Book Appointment Report", searchCriteria);
		} catch (Exception e) {
			LOGGER.info("GOT ERROR : ", e);
		}
		return fileName;
	}

}
