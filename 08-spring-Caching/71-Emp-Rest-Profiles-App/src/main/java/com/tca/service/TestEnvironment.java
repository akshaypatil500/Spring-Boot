package com.tca.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("test")
public class TestEnvironment implements EnvironmentService {

    @Override
    public String getEnvironment() {
        return "Testing Environment";
    }
}
