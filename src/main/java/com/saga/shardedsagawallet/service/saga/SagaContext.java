package com.saga.shardedsagawallet.service.saga;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SagaContext {

	private Map<String, Object> sagaContext;

	public SagaContext(Map<String, Object> data) {
		this.sagaContext = data == null ? new HashMap<>() : data;
	}

	public void put(String key, Object value) {
		sagaContext.put(key, value);
	}

	public Object get(String key) {
		return sagaContext.get(key);
	}

	public Long getLong(String key) {
		Object value = sagaContext.get(key);

		if (value instanceof Number) {
			return ((Number) value).longValue();
		}
		return null;
	}

	public BigDecimal getBigDecimal(String key) {
		Object value = sagaContext.get(key);

		if (value instanceof Number) {
			return BigDecimal.valueOf(((Number) value).doubleValue());
		}
		return null;
	}

	public String getString(String key) {
		Object value = sagaContext.get(key);

		if (value instanceof String) {
			return value.toString();
		}
		return null;
	}
}
