package org.example.springwithangularcrud.exception;

public class CategoryInUseException
		extends RuntimeException {

	public CategoryInUseException(
			String message) {

		super(message);

	}

}