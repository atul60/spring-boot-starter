package com.example;

import lombok.extern.java.Log;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;

//import jakarta.sql.DataSource;
import javax.sql.DataSource;
import java.util.List;

@SpringBootApplication
@Log
public class DataBaseApplication implements CommandLineRunner {

    private final DataSource dataSource;

    public DataBaseApplication(final DataSource dataSource) {
        this.dataSource = dataSource;
    }

   public static void main(String[] args) {
       SpringApplication.run(DataBaseApplication.class, args);
   }

   @Override
    public void run(final String... args) {
        log.info("Datasource - " + dataSource.toString());
        final JdbcTemplate restTemplate = new JdbcTemplate(dataSource);
//        restTemplate.execute("select 1");
   }
}
