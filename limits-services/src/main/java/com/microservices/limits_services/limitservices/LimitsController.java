package com.microservices.limits_services.limitservices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LimitsController {

    @Autowired
    private Configaration configaration;

    @GetMapping("/limits")
    public Limits retriveLimits() {
        return new Limits(configaration.getMinimum(), configaration.getMaximum());
    }
}
