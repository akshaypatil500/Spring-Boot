package com.tca.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class DevEnvironment implements EnvironmentService {

	@Override
	public String getEnvironment() {
		
		 return "Development Environment";
	}

}
