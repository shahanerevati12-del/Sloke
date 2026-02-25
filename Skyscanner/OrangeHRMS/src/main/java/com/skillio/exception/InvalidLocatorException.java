package com.skillio.exception;

public class InvalidLocatorException extends RuntimeException {

	public InvalidLocatorException(String locatorType) {
		super("locator " + locatorType + " is not supported");
	}

}
