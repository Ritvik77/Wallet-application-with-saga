package com.saga.shardedsagawallet.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "saga_step")
public class SagaStep {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "saga_instance_id", nullable = false)
	private Long sagaInstanceId;

	@Column(name = "saga_name", nullable = false)
	private Long stepName;

	@Column(name = "step_status", nullable = false)
	private StepStatus sagaStatus;

	@Column(name = "error_message", nullable = true)
	private String errorMessage;

	@Column(name = "step_data", columnDefinition = "json")
	private String StepData;

}
