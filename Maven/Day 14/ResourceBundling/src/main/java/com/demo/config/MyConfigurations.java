package com.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;

@Configuration
public class MyConfigurations {
	@Bean
	public ResourceBundleMessageSource getResourceBundleMessageSource() {
		ResourceBundleMessageSource rms = new ResourceBundleMessageSource();
		rms.setBasename("messages");
		return rms;
	}
}
