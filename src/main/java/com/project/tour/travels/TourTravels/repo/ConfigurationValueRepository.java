package com.project.tour.travels.TourTravels.repo;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.project.tour.travels.TourTravels.domain.ConfigurationValue;
	
@Repository
public interface ConfigurationValueRepository extends AbstractRepository<ConfigurationValue> {

	@Query(" from ConfigurationValue where code =:code ")
	ConfigurationValue getConfigurationValueByCode(@Param("code") String code);

	public ConfigurationValue findByConfigurationType_CodeAndCode(String configurationTypeCode, String code);
		
	
}