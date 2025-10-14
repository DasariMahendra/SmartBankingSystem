package com.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class DispatcherServletConfig extends AbstractAnnotationConfigDispatcherServletInitializer {

	@Override
	protected Class<?>[] getRootConfigClasses() {
		return null;
	}

	@Override
	protected Class<?>[] getServletConfigClasses() {
		Class[] configClass = { Config.class };
		return configClass;
	}

	@Override
	protected String[] getServletMappings() {
		String[] mapping = { "/bank/*" };
		return mapping;
	}
}
