package org.example.springwithangularcrud.exception;

public class DuplicateCategoryException
		extends RuntimeException {

	public DuplicateCategoryException(
			String message) {

		super(message);

	}
}