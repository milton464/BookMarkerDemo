package com.bookmarker.dbconnection;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@ConfigurationProperties(prefix = "app.datasource.mysql")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class MysqlConnection {

    private String url;
    private String username;
    private String password;
    private String driverClassName;
}
