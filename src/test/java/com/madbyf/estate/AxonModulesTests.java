package com.madbyf.estate;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class AxonModulesTests {

    @Test
    void modulesVerify() {
        ApplicationModules.of(EstateApplication.class).verify();
    }
}
