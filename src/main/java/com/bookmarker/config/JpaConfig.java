package com.bookmarker.config;

import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import jakarta.persistence.EntityManagerFactory;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
    basePackages = "com.bookmarker.repository",
    entityManagerFactoryRef = "entityManagerFactory",
    transactionManagerRef = "transactionManager"
)
public class JpaConfig {

	@Bean(name = "entityManagerFactory")
    @Profile("mysql")
    @Primary
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(
            EntityManagerFactoryBuilder builder,
            @Qualifier("mysqlConnection") DataSource dataSource) {

        return builder
                .dataSource(dataSource)
                .packages("com.bookmarker.model")
                .persistenceUnit("mysqlPU")
                .properties(buildJpaProperties("org.hibernate.dialect.MySQL8Dialect"))
                .build();
    }

    private Map<String, Object> buildJpaProperties(String dialect) {
        Map<String, Object> map = new HashMap<>();
        map.put("hibernate.hbm2ddl.auto", "update");
        map.put("hibernate.show_sql", true);
        map.put("hibernate.format_sql", true);
        map.put("hibernate.dialect", dialect);
        return map;
    }

//    @Bean
//    public PlatformTransactionManager transactionManager(
//            @Qualifier("entityManagerFactory") EntityManagerFactory entityManagerFactory) {
//        return new JpaTransactionManager(entityManagerFactory);
//    }
    
    @Bean(name = "entityManagerFactory")
    @Profile("h2")
    public LocalContainerEntityManagerFactoryBean entityManagerFactoryH2(
            EntityManagerFactoryBuilder builder,
            @Qualifier("h2Connection") DataSource dataSource) {

        return builder
                .dataSource(dataSource)
                .packages("com.bookmarker.model")
                .persistenceUnit("h2PU")
                .properties(buildJpaProperties("org.hibernate.dialect.H2Dialect"))
                .build();
    }
}
