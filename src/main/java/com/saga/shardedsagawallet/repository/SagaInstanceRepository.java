package com.saga.shardedsagawallet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.saga.shardedsagawallet.entities.SagaInstance;

@Repository
public interface SagaInstanceRepository extends JpaRepository<SagaInstance, Long> {

	public SagaInstance findBySagaInstanceid(Long sagaInstanceId);

}
