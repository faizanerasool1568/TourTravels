package com.project.tour.travels.TourTravels.config;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

	private @Autowired WebAppProperties props;

	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		String uploadDirectory = props.getUploadedFilePath() + File.separator;
		registry.addResourceHandler("/uploads/**").addResourceLocations("file:" + uploadDirectory);
	}
}
