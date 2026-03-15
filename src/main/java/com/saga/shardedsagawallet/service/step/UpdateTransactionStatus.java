package com.saga.shardedsagawallet.service.step;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.saga.shardedsagawallet.entities.Transaction;
import com.saga.shardedsagawallet.entities.TransactionStatus;
import com.saga.shardedsagawallet.repository.TransactionRepository;
import com.saga.shardedsagawallet.service.saga.SagaContext;
import com.saga.shardedsagawallet.service.saga.SagaStep;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UpdateTransactionStatus implements SagaStep {

	private TransactionRepository transactionRepository;

	@Override
	public boolean execute(SagaContext sagaContext) {

		Long transactionId = sagaContext.getLong("transactionId");
		BigDecimal amount = sagaContext.getBigDecimal("amount");

		Transaction transaction = transactionRepository.findById(transactionId)
				.orElseThrow(() -> new RuntimeException("No id exists with transaction"));

		sagaContext.put("originalTransactionStatus", transaction.getStatus());

		transaction.setStatus(TransactionStatus.SUCCESS);
		transactionRepository.save(transaction);

		sagaContext.put("transactionStatusUpdate", transaction.getStatus());

		return true;
	}

	@Override
	public boolean compensate(SagaContext sagaContext) {
		Long transactionId = sagaContext.getLong("transactionId");
		BigDecimal amount = sagaContext.getBigDecimal("amount");

		TransactionStatus transactionStatus = TransactionStatus
				.valueOf(sagaContext.getString("originalTransactionStatus"));

		Transaction transaction = transactionRepository.findById(transactionId)
				.orElseThrow(() -> new RuntimeException("No id exists with transaction"));

		transaction.setStatus(transactionStatus);
		transactionRepository.save(transaction);
		return true;
	}

	@Override
	public String getStepName(SagaContext sagaContext) {
		return "UpdateTransactionStatus";
	}

}
