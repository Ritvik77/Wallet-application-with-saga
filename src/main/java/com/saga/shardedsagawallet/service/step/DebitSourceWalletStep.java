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
public class DebitSourceWalletStep implements SagaStep {

	private final WalletRepository walletRepository;

	@Override
	@Transactional
	public boolean execute(SagaContext sagaContext) {
		// step 1 Get the execution wallet id from the context
		Long fromWalletId = sagaContext.getLong("fromWalletId");
		BigDecimal amount = sagaContext.getBigDecimal("amount");
		log.info("Debiting source wallet {} with amount {}", fromWalletId, amount);

		// step 2 fetch the destination wallet from the db with lock
		Wallet wallet = walletRepository.findByIdWithLock(fromWalletId)
				.orElseThrow(() -> new RuntimeException("Wallet not found"));

		if (!wallet.hasSufficientBalance(amount)) {
			throw new RuntimeException("Insufficient balance");
		}

		// step 3 credit the amount to the destination wallet

		log.info("wallet fetched with balance{}", wallet.getBalance());
		sagaContext.put("orginalSourceWalletBalance", wallet.getBalance());
		wallet.debit(amount);
		walletRepository.save(wallet);

		// step 4 Update the context with changes
		log.info("wallet saved with balance{}", wallet.getBalance());
		sagaContext.put("SourceWalletBalanceAfterDebit", wallet.getBalance());
		return true;
	}

	@Override
	@Transactional
	public boolean compensate(SagaContext sagaContext) {
		// step 1 Get the execution wallet id from the context
		Long toWalletId = sagaContext.getLong("toWalletId");
		BigDecimal amount = sagaContext.getBigDecimal("amount");
		log.info("Compenstion credit to source wallet {} with amount {}", toWalletId, amount);

		// step 2 fetch the destination wallet from the db with lock
		Wallet wallet = walletRepository.findByIdWithLock(toWalletId)
				.orElseThrow(() -> new RuntimeException("Wallet not found"));

		// step 3 credit the amount to the destination wallet

		log.info("wallet fetched with balance{}", wallet.getBalance());

		wallet.credit(amount);
		walletRepository.save(wallet);

		// step 4 Update the context with changes
		log.info("wallet saved with balance{}", wallet.getBalance());
		sagaContext.put("SourceWalletBalanceAfterDebitCompensation", wallet.getBalance());

		log.info("Debit compensation of destination wallet step executed successsfully");
		return true;
	}

	@Override
	public String getStepName(SagaContext sagaContext) {
		return "DebitSouceWalletStep";
	}

}
