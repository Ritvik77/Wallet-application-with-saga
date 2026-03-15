package com.saga.shardedsagawallet.service.saga;

import com.saga.shardedsagawallet.entities.SagaInstance;

public interface SagaOrchestrator {

	Long startSaga(SagaContext sagaContext);

	boolean executeStep(SagaContext sagaContext);

	boolean compensateStep(SagaContext sagaContext);

	SagaInstance getSagaInstance(Long sagaInstanceId);

	void compensateSaga(Long sagaInstanceId);

	void failSaga(Long sagaInstanceId);

	void completeSaga(Long sagaInstanceId);

}
