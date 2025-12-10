package org.demo.pricesservicedomain.exception;

import java.io.Serial;

public class ElementNotFoundException extends RuntimeException {

	@Serial
	private static final long serialVersionUID = -910272178498735394L;

	public ElementNotFoundException(String message) {
		super(message);
	}
}
