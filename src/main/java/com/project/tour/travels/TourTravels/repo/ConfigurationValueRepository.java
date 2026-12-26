package com.project.tour.travels.TourTravels.repo;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.project.tour.travels.TourTravels.domain.ConfigurationValue;

@Repository
public interface ConfigurationValueRepository extends AbstractRepository<ConfigurationValue> {

	@Query(" from ConfigurationValue where code =:code and configurationType.code=:typeCode and enabled = 'Y'")
	public ConfigurationValue findByConfigurationTypeCodeAndCode(@Param("typeCode") String configurationTypeCode,
			@Param("code") String code);

}