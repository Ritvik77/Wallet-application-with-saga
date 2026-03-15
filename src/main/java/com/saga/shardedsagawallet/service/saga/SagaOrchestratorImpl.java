package com.saga.shardedsagawallet.service.saga;

import com.saga.shardedsagawallet.entities.SagaInstance;

public class SagaOrchestratorImpl implements SagaOrchestrator {

	@Override
	public Long startSaga(SagaContext sagaContext) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean executeStep(SagaContext sagaContext) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean compensateStep(SagaContext sagaContext) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public SagaInstance getSagaInstance(Long sagaInstanceId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void compensateSaga(Long sagaInstanceId) {
		// TODO Auto-generated method stub

	}

	@Override
	public void failSaga(Long sagaInstanceId) {
		// TODO Auto-generated method stub

	}

	@Override
	public void completeSaga(Long sagaInstanceId) {
		// TODO Auto-generated method stub

	}

}
