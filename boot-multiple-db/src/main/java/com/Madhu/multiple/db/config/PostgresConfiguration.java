package com.Madhu.multiple.db.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.Madhu.multiple.db.postgres.repository",
        transactionManagerRef = "postgresTransactionManager",
        entityManagerFactoryRef = "postgresEntityManagerFactory"

)
public class PostgresConfiguration {
}
