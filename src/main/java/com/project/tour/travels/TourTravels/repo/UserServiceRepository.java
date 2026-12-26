package com.project.tour.travels.TourTravels.repo;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.project.tour.travels.TourTravels.domain.UserService;

@Repository
public interface UserServiceRepository extends AbstractRepository<UserService> {
	
	@Query("from UserService u where u.code = ?1")
	UserService findByCode(String code);

}