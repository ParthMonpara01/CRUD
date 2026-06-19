package org.example.springwithangularcrud.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handleValidationException(
			MethodArgumentNotValidException ex) {

		String message = ex.getBindingResult()
				.getFieldError()
				.getDefaultMessage();

		return new ResponseEntity<>(
				new ErrorResponse(message),
				HttpStatus.BAD_REQUEST
		);
	}

	@ExceptionHandler(DuplicateCategoryException.class)
	public ResponseEntity<ErrorResponse> handleDuplicateCategoryException(
			DuplicateCategoryException ex) {

		ErrorResponse error =
				new ErrorResponse(ex.getMessage());

		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(CategoryInUseException.class)
	public ResponseEntity<ErrorResponse>
	handleCategoryInUseException(
			CategoryInUseException ex) {

		ErrorResponse error =
				new ErrorResponse(
						ex.getMessage()
				);

		return ResponseEntity
				.badRequest()
				.body(error);
	}
}