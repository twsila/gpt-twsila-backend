package com.twsila.common.exception_handler;

import com.twsila.common.exception_handler.entity.messages.GeneralResponseDetails;
import com.twsila.common.exception_handler.exception.GeneralFileException;
import com.twsila.common.exception_handler.exception.GeneralUserException;
import com.twsila.common.exception_handler.exception.GeneralValidationException;
import com.twsila.common.exception_handler.repository.GeneralResponseRepository;
import com.twsila.common.exception_handler.successHandling.CustomResponseAdvice;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import javax.annotation.PostConstruct;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@ControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

	private final GeneralResponseRepository generalResponseRepository;
	private List<GeneralResponseDetails> errorMessages;

	@PostConstruct
	public void cacheErrors() {
		errorMessages = generalResponseRepository.findByIdResponseType(ResponseType.FAILURE);
	}

	public Optional<GeneralResponseDetails> findByCodeAndLanguage(final String code, final String language) {
		return errorMessages
				.stream()
				.filter(ed -> ed.getId().getCode().equals(code) &&
						ed.getId().getLanguage().equals(language)).findFirst();
	}
	@ExceptionHandler(GeneralValidationException.class)
	public ResponseEntity<?> handleNameValidation(GeneralValidationException ex){
		Optional<GeneralResponseDetails> errorMessageEntity = findByCodeAndLanguage(ex.getMessage(), CustomResponseAdvice.language);
		ErrorResponse errorResponse = ErrorResponse.builder()
				.success(Boolean.FALSE)
				.dateTime(new Date().toString())
				.message(errorMessageEntity.map(GeneralResponseDetails::getMessage).orElse(null))
				.errorCode(ex.getMessage())
				.build();

		return ResponseEntity
				.status(HttpStatus.EXPECTATION_FAILED)
				.body(errorResponse);
	}
	@ExceptionHandler(GeneralUserException.class)
	public ResponseEntity<?> handlePassengerExceptions(GeneralUserException ex){
		Optional<GeneralResponseDetails> errorMessageEntity = findByCodeAndLanguage(ex.getMessage(), CustomResponseAdvice.language);
		ErrorResponse errorResponse = ErrorResponse.builder()
				.success(Boolean.FALSE)
				.dateTime(new Date().toString())
				.message(errorMessageEntity.map(GeneralResponseDetails::getMessage).orElse(null))
				.errorCode(ex.getMessage())
				.build();

		return ResponseEntity
				.status(HttpStatus.BAD_REQUEST)
				.body(errorResponse);
	}

	@ExceptionHandler(GeneralFileException.class)
	public ResponseEntity<?> handleFileNotExistException(GeneralFileException ex){

		ErrorResponse errorResponse = ErrorResponse.builder()
				.success(Boolean.FALSE)
				.dateTime(new Date().toString())
				.message(ex.getMessage())
				.build();

		return ResponseEntity
				.status(HttpStatus.BAD_REQUEST)
				.body(errorResponse);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> handleException(Exception ex){

		ErrorResponse errorResponse = ErrorResponse.builder()
				.success(Boolean.FALSE)
				.dateTime(new Date().toString())
				.message(ex.getMessage())
				.build();

		return ResponseEntity
				.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(errorResponse);
	}
}
