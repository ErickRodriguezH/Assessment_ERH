package com.erick.customer_service.web;

import com.erick.customer_service.dto.CustomerDTO;
import com.erick.customer_service.service.CustomerService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = CustomerController.class)
@Import(CustomerControllerTest.TestConfig.class)
class CustomerControllerTest {

    @Autowired
    MockMvc mvc;

    @Autowired
    CustomerService customerService; // mock

    @TestConfiguration
    static class TestConfig {
        @Bean
        CustomerService customerService() {
            return Mockito.mock(CustomerService.class);
        }
    }

    @Test
    void list_returnsPagedCustomers() throws Exception {
        var sample = List.of(
                new CustomerDTO(1L, "CUST001", "Alice", "Smith"),
                new CustomerDTO(2L, "CUST002", "Bob", "Jones")
        );
        when(customerService.listCustomers(5, 0)).thenReturn(sample);

        mvc.perform(get("/api/customers").param("limit", "5").param("offset", "0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].customerSk").value(1))
                .andExpect(jsonPath("$[0].customerId").value("CUST001"))
                .andExpect(jsonPath("$[1].firstName").value("Bob"));
    }
}
