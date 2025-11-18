package com.tnsif.orderservice.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration


public class OrderConfig {
	    @Bean
	    public DataSource dataSource() {
	        return DataSourceBuilder.create()
	                .driverClassName("org.postgresql.Driver")
	                .url("jdbc:postgresql://localhost:5432/shopping_mall")
	                .username("postgres")
	                .password("your_password")
	                .build();
	    }

	    // ✅ Define EntityManagerFactory bean
	    @Bean
	    public LocalContainerEntityManagerFactoryBean entityManagerFactory() {
	        LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
	        em.setDataSource(dataSource());
	        em.setPackagesToScan("com.tnsif.orderservice.entity"); // your entity package
	        em.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
	        em.setJpaProperties(hibernateProperties());
	        return em;
	    }

	    // ✅ Define TransactionManager bean
	    @Bean
	    public JpaTransactionManager transactionManager() {
	        JpaTransactionManager transactionManager = new JpaTransactionManager();
	        transactionManager.setEntityManagerFactory(entityManagerFactory().getObject());
	        return transactionManager;
	    }

	    // ✅ Hibernate properties
	    private Properties hibernateProperties() {
	        Properties props = new Properties();
	        props.setProperty("hibernate.hbm2ddl.auto", "update");
	        props.setProperty("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
	        props.setProperty("hibernate.show_sql", "true");
	        return props;
	    }
	}

