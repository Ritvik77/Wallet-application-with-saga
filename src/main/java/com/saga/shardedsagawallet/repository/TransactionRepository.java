package com.saga.shardedsagawallet.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.saga.shardedsagawallet.entities.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

	public List<Transaction> findByFromWalletId(Long id);

	public List<Transaction> findByToWalletId(Long id);

	@Query("Select t from Transaction t where t.fromWalletId= :walletId or t.toWalletId=:walletId")
	public List<Transaction> findByWalletId(@Param("walletId") Long walletId);

	List<Transaction> findStatus(Transaction status);
}
