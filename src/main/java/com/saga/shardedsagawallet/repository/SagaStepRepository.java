package com.saga.shardedsagawallet.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.saga.shardedsagawallet.entities.SagaStep;

@Repository
public interface SagaStepRepository extends JpaRepository<SagaStep, Long> {

	public SagaStep findBysagaInstanceId(Long sagaInstanceId);

	@Query("select s from SagaStep s where id=:sagaInstanceId and status='COMPLETED'")
	public List<SagaStep> findByCompletedSagaInstanceId(@Param("sagaInstanceId") Long sagaInstanceId);

	@Query("select s from SagaStep s where id=:sagaInstanceId and status in ['COMPLETED', 'PENDING']")
	public List<SagaStep> findByPendingOrCompletedSagaInstanceId(@Param("sagaInstanceId") Long sagaInstanceId);
}
