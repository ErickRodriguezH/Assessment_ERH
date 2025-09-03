package com.erick.customer_service.repository;

import com.erick.customer_service.dto.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

//import java.sql.ResultSet;
//import java.sql.SQLException;
import java.util.List;

@Repository
public class SnowflakeCustomerRepository {

    private final JdbcTemplate jdbc;

    public SnowflakeCustomerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // SELECT base con aliases que coinciden con los DTOs
    private static final String BASE_SELECT = """
        SELECT
          c.c_customer_sk        AS customer_sk,
          c.c_customer_id        AS customer_id,
          c.c_first_name         AS first_name,
          c.c_last_name          AS last_name,
          a.ca_address_sk        AS ca_address_sk,
          a.ca_address_id        AS ca_address_id,
          a.ca_street_number     AS ca_street_number,
          a.ca_street_name       AS ca_street_name,
          a.ca_street_type       AS ca_street_type,
          a.ca_suite_number      AS ca_suite_number,
          a.ca_city              AS ca_city,
          a.ca_state             AS ca_state,
          a.ca_zip               AS ca_zip,
          a.ca_country           AS ca_country
        FROM SNOWFLAKE_SAMPLE_DATA.TPCDS_SF100TCL.CUSTOMER c
        LEFT JOIN SNOWFLAKE_SAMPLE_DATA.TPCDS_SF100TCL.CUSTOMER_ADDRESS a
          ON c.c_current_addr_sk = a.ca_address_sk
        """;

    /** Mapper ligero: solo 4 columnas → CustomerDTO */
    private static final RowMapper<CustomerDTO> LIGHT_MAPPER = (rs, rowNum) -> new CustomerDTO(
            rs.getLong("CUSTOMER_SK"),
            rs.getString("CUSTOMER_ID"),
            rs.getString("FIRST_NAME"),
            rs.getString("LAST_NAME")
    );

    /** Mapper completo: Customer + Address → CustomerWithAddressDTO */
    private static final RowMapper<CustomerWithAddressDTO> FULL_MAPPER = (rs, rowNum) -> {
        AddressDTO address = new AddressDTO(
                rs.getLong("CA_ADDRESS_SK"),
                rs.getString("CA_ADDRESS_ID"),
                rs.getString("CA_STREET_NUMBER"),
                rs.getString("CA_STREET_NAME"),
                rs.getString("CA_STREET_TYPE"),
                rs.getString("CA_SUITE_NUMBER"),
                rs.getString("CA_CITY"),
                rs.getString("CA_STATE"),
                rs.getString("CA_ZIP"),
                rs.getString("CA_COUNTRY")
        );
        return new CustomerWithAddressDTO(
                rs.getLong("CUSTOMER_SK"),
                rs.getString("CUSTOMER_ID"),
                rs.getString("FIRST_NAME"),
                rs.getString("LAST_NAME"),
                address
        );
    };

    /**
     * Fetch a paginated list of customers.
     * Note: Using LIMIT/OFFSET; for production you might prefer keyset pagination.
     */
    public List<CustomerDTO> findPage(int limit, int offset) {
        String sql = BASE_SELECT + " ORDER BY customer_sk LIMIT ? OFFSET ?";
        return jdbc.query(sql, LIGHT_MAPPER, limit, offset);
    }

    /**
     * Fetch a single customer (with address) by business ID.
     * Used for GET /api/customers/fetch/{id}.
     */
    public CustomerWithAddressDTO findByCustomerId(String customerId) {
        String sql = BASE_SELECT + " WHERE c.c_customer_id = ?";
        return jdbc.queryForObject(sql, FULL_MAPPER, customerId);
    }
}
