package com.charterassignment.charterassignment.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class RewardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testGetAllRewards() throws Exception {
        mockMvc.perform(get("/api/v1/customers/rewards"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].customerId").exists())
                .andExpect(jsonPath("$[0].monthlyPoints").exists())
                .andExpect(jsonPath("$[0].totalPoints").exists());
    }

    @Test
    public void testGetCustomerRewards() throws Exception {
        mockMvc.perform(get("/api/v1/customers/CUST01/rewards"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.customerId").value("CUST01"))
                .andExpect(jsonPath("$.monthlyPoints").exists())
                .andExpect(jsonPath("$.totalPoints").exists());
    }

    @Test
    public void testGetCustomerRewardsNotFound() throws Exception {
        mockMvc.perform(get("/api/v1/customers/INVALID/rewards"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Customer not found with ID: INVALID"));
    }
}
