package com.aquaalerta.aquaalerta;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "aquaalerta.bluetooth.enabled=false",
        "spring.mongodb.uri=mongodb://localhost:27017/aqua_alerta",
        "aquaalerta.mongo.indexes.enabled=false",
        "management.health.mongo.enabled=false"
})
@AutoConfigureMockMvc
class AquaAlertaApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoads() {
    }

    @Test
    void actuatorHealthIsAvailableWithoutAnAuthenticatedSession() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk());
    }
}