package com.example.app;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import javax.sql.DataSource;

@Slf4j
@Configuration
public class DbConfig {

    @Bean
    // создаем @Bean, который инициализирует DataSource из application.properties и затем используется в Dao
    public NamedParameterJdbcTemplate template(DataSource dataSource) {
        // подтягивает настройки dataSource из application.properties
        return new NamedParameterJdbcTemplate(dataSource);
    }
}
