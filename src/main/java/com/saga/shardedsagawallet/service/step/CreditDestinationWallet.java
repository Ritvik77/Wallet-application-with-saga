package com.saga.shardedsagawallet.service.step;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.saga.shardedsagawallet.entities.Wallet;
import com.saga.shardedsagawallet.repository.WalletRepository;
import com.saga.shardedsagawallet.service.saga.SagaContext;
import com.saga.shardedsagawallet.service.saga.SagaStep;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class CreditDestinationWallet implements SagaStep {

	private final WalletRepository walletRepository;

	@Override
	@Transactional
	public boolean execute(SagaContext sagaContext) {
		// step 1 Get the execution wallet id from the context
		Long toWalletId = sagaContext.getLong("toWalletId");
		BigDecimal amount = sagaContext.getBigDecimal("amount");
		log.info("Crediting destination wallet {} with amount {}", toWalletId, amount);

		// step 2 fetch the destination wallet from the db with lock
		Wallet wallet = walletRepository.findByIdWithLock(toWalletId)
				.orElseThrow(() -> new RuntimeException("Wallet not found"));

		// step 3 credit the amount to the destination wallet

		log.info("wallet fetched with balance{}", wallet.getBalance());
		sagaContext.put("orginalToWalletBalance", wallet.getBalance());
		wallet.credit(amount);
		walletRepository.save(wallet);

		// step 4 Update the context with changes
		log.info("wallet saved with balance{}", wallet.getBalance());
		sagaContext.put("toWalletBalanceAfterCredit", wallet.getBalance());
		return true;
	}

	@Override
	@Transactional
	public boolean compensate(SagaContext sagaContext) {
		// step 1 Get the execution wallet id from the context
		Long toWalletId = sagaContext.getLong("toWalletId");
		BigDecimal amount = sagaContext.getBigDecimal("amount");
		log.info("Compenstion credit of destination wallet {} with amount {}", toWalletId, amount);

		// step 2 fetch the destination wallet from the db with lock
		Wallet wallet = walletRepository.findByIdWithLock(toWalletId)
				.orElseThrow(() -> new RuntimeException("Wallet not found"));

		// step 3 credit the amount to the destination wallet

		log.info("wallet fetched with balance{}", wallet.getBalance());

		wallet.debit(amount);
		walletRepository.save(wallet);

		// step 4 Update the context with changes
		log.info("wallet saved with balance{}", wallet.getBalance());
		sagaContext.put("toWalletBalanceAfterCreditCompensation", wallet.getBalance());

		log.info("Credit compensation of destination wallet step executed successsfully");
		return true;
	}

	@Override
	public String getStepName(SagaContext sagaContext) {
		return "CreditDestinationWalletStep";
	}

}
