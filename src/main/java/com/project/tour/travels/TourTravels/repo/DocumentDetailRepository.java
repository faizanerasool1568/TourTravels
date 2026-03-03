package com.project.tour.travels.TourTravels.repo;

import java.util.List;

import org.springframework.data.jpa.repository.Query;

import com.project.tour.travels.TourTravels.domain.DocumentDetail;

public interface DocumentDetailRepository extends AbstractRepository<DocumentDetail> {

	@Query("from DocumentDetail u where u.buySellCarPhotos.id = ?1")
	List<DocumentDetail> findByBuyCarServiceId(Long id);

}
