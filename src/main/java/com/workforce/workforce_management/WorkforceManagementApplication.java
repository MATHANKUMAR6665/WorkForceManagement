package com.workforce.workforce_management;

import com.workforce.workforce_management.Common.dto.ApiResponse;
import com.workforce.workforce_management.Common.exception.DuplicateResourceException;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

@SpringBootApplication

public class WorkforceManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(WorkforceManagementApplication.class, args);
	}

	@ExceptionHandler(DuplicateResourceException.class)
	public ResponseEntity<ApiResponse<Void>> handleDuplicateResource(
			DuplicateResourceException ex) {

		ApiResponse<Void> response = new ApiResponse<>(
				false,
				ex.getMessage(),
				null
		);

		return ResponseEntity
				.status(HttpStatus.CONFLICT)
				.body(response);
	}

}
