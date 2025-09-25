package com.example.app;

import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Repository;

@Slf4j
@Repository
public class CustomerDao {

    // стандартный компонент Spring, кот будем использовать для создания запросов с именованными параметрами.
    // проинициализируем его в @Configuration
    private final NamedParameterJdbcTemplate template;

    public CustomerDao(NamedParameterJdbcTemplate template) {
        // использует Bean "NamedParameterJdbcTemplate" с уже инициализтрованным DataSource в DbConfig
        this.template = template;
    }

    public Long createCustomer(Customer customer) {
        String sql = "INSERT INTO customer (fio, phone, address) "
                + "VALUES (:fio, :phone, :address) RETURNING ID";
        SqlParameterSource parameterSource = new MapSqlParameterSource()
                .addValue("fio", customer.getFio())
                .addValue("phone", customer.getPhone())
                .addValue("address", customer.getAddress());
        return template.queryForObject(sql, parameterSource, Long.class);
    }

    public Customer getCustomerById(long id) {
        String sql = "SELECT * FROM customer WHERE customer.id = :id";
        SqlParameterSource parameterSource = new MapSqlParameterSource("id", id);
        return template.queryForObject(sql,
                parameterSource,
                new CustomerRowMapper()
                );
    }

    // аналогичный вариант getCustomerById через лямбду, без использования класса производного от RowMapper
    public Customer getCustomerById_2(long id) {
        String sql = "SELECT * FROM customer WHERE customer.id = :id";
        SqlParameterSource parameterSource = new MapSqlParameterSource().addValue("id", id);

        return template.queryForObject(sql, parameterSource,
                //  RowMapper - этот интерфейс определяет, как каждая строка из результата запроса будет преобразована в объект Java
                (rs, rowNum) -> {
                    Customer customer = new Customer();
                    customer.setId(rs.getLong("id"));
                    customer.setFio(rs.getString("fio"));
                    customer.setPhone(rs.getString("phone"));
                    customer.setAddress(rs.getString("address"));
                    customer.setCreated(rs.getTimestamp("created").toLocalDateTime());
                    return customer;
                }
                );
    }

    public void editCustomer(Customer customer) {
        String sql = "UPDATE customer SET fio = :fio, address = :address, phone = :phone WHERE id = :id";
        SqlParameterSource parameterSource = new MapSqlParameterSource()
                .addValue("id", customer.getId())
                .addValue("fio", customer.getFio())
                .addValue("phone", customer.getPhone())
                .addValue("address", customer.getAddress());
        template.update(sql, parameterSource);
    }

    public void deleteCustomer(long id) {
        String sql = "DELETE FROM customer WHERE id = :id";
        SqlParameterSource parameterSource = new MapSqlParameterSource("id", id);
        template.update(sql, parameterSource);
    }
}
