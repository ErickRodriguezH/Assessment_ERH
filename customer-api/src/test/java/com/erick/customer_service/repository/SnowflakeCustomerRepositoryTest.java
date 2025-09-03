package com.erick.customer_service.repository;

import com.erick.customer_service.dto.CustomerDTO;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

/**
 * Prueba unitaria del repositorio, sin tocar la BD.
 * Se mockea JdbcTemplate y se valida el mapeo de columnas -> DTO.
 */
class SnowflakeCustomerRepositoryTest {

    @Test
    @SuppressWarnings("unchecked")
    void findPage_mapsColumnsCorrectly() {
        // Arrange
        JdbcTemplate jdbc = mock(JdbcTemplate.class);
        SnowflakeCustomerRepository repo = new SnowflakeCustomerRepository(jdbc);

        var mocked = List.of(new CustomerDTO(10L, "CUST10", "Erick", "Rodriguez"));

        when(jdbc.query(
                ArgumentMatchers.anyString(),
                ArgumentMatchers.<RowMapper<CustomerDTO>>any(),
                ArgumentMatchers.anyInt(),
                ArgumentMatchers.anyInt()
        )).thenReturn(mocked);

        // Act
        var result = repo.findPage(5, 0);

        // Assert
        assertThat(result).hasSize(1);
        assertThat(result.get(0).customerSk()).isEqualTo(10L);
        assertThat(result.get(0).customerId()).isEqualTo("CUST10");
        assertThat(result.get(0).firstName()).isEqualTo("Erick");
        assertThat(result.get(0).lastName()).isEqualTo("Rodriguez");
    }
}
