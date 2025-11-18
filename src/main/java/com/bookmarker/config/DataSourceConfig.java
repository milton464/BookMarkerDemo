package com.bookmarker.config;

import javax.sql.DataSource;

import com.bookmarker.dbconnection.H2Connection;
import com.bookmarker.dbconnection.MysqlConnection;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@EnableConfigurationProperties({MysqlConnection.class, H2Connection.class})
public class DataSourceConfig {

    @Bean
    @Qualifier("mysqlConnection")
    @Profile("mysql")
    public DataSource mysqlDataSource(MysqlConnection mysqlConnection) {
        System.out.println("Loaded MySQL config: " + mysqlConnection.getUrl());
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName(mysqlConnection.getDriverClassName());
        dataSource.setUrl(mysqlConnection.getUrl());
        dataSource.setUsername(mysqlConnection.getUsername());
        dataSource.setPassword(mysqlConnection.getPassword());
        return dataSource;
    }
    
    @Bean(name = "h2Connection")
    @Profile("h2")
    public DataSource h2DataSource(H2Connection h2Connection) {
        System.out.println("Loaded H2 config: " + h2Connection);
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName(h2Connection.getDriverClassName());
        dataSource.setUrl(h2Connection.getUrl());
        dataSource.setUsername(h2Connection.getUsername());
        dataSource.setPassword(h2Connection.getPassword());
        return dataSource;
    }
}
