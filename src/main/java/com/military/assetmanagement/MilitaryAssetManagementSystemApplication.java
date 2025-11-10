package com.military.assetmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class MilitaryAssetManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(MilitaryAssetManagementSystemApplication.class, args);
	}

}
