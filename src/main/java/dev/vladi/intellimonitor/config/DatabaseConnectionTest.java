package dev.vladi.intellimonitor.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DatabaseConnectionTest implements CommandLineRunner {

    private final JdbcTemplate jdbcTemplate;

    public DatabaseConnectionTest(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(String... args) {

        String containerName = jdbcTemplate.queryForObject(
                "SELECT SYS_CONTEXT('USERENV', 'CON_NAME') FROM dual",
                String.class
        );

        System.out.println("Connected to Oracle container: " + containerName);

    }

}