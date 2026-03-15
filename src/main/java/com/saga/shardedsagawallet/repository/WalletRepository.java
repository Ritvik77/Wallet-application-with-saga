package com.saga.shardedsagawallet.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.saga.shardedsagawallet.entities.Wallet;

import jakarta.persistence.LockModeType;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, Long> {

	List<Wallet> findByUserId();

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("Select w from Wallet w where id=:id")
	Optional<Wallet> findByIdWithLock(@Param("id") Long id);

}
