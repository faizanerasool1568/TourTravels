package com.project.tour.travels.TourTravels.repo;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.project.tour.travels.TourTravels.domain.ConfigurationValue;
	
@Repository
public interface ConfigurationValueRepository extends AbstractRepository<ConfigurationValue> {

	@Query(" from ConfigurationValue where code =:code ")
	ConfigurationValue getConfigurationValueByCode(@Param("code") String code);

	public ConfigurationValue findByConfigurationTypeCodeAndCode(String configurationTypeCode, String code);
	
	@Query(value = "SELECT cv.* FROM INF_CONFIGURATION_VALUE cv INNER JOIN INF_CONFIGURATION_TYPE ct ON ct.ID = cv.CONFIGURATION_TYPE_ID WHERE TRIM(ct.CODE) = TRIM(:configurationTypeCode) AND TRIM(cv.CODE) = TRIM(:code)", nativeQuery = true)
	ConfigurationValue findConfigurationValue(@Param("configurationTypeCode") String configurationTypeCode,
			@Param("code") String code);
	
	
}