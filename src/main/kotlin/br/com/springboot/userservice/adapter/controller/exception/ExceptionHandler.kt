package br.com.springboot.userservice.adapter.controller.exception

import br.com.springboot.userservice.adapter.logs.logProvider
import br.com.springboot.userservice.domain.vo.error.ErrorResponse
import jakarta.servlet.http.HttpServletRequest
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

import br.com.springboot.userservice.usercase.exception.UserAlreadyRegisteredException
import feign.FeignException
import jakarta.persistence.EntityNotFoundException


@ControllerAdvice
class ExceptionHandler {

    companion object {
        private val LOGGER by logProvider()
        private const val DUPLICATED_DATA_ERROR = "Entity with duplicated data"
        private const val NOT_FOUND_EXCEPTION = "Entity not found exception"
        private const val UNAUTHORIZED_ERROR = "Unauthorized: Invalid or missing token"

    }

    @ExceptionHandler(
        value = [
            UserAlreadyRegisteredException::class
        ]
    )
    fun handleBadArgumentsProvided(
        exception: Exception,
        request: HttpServletRequest
    ): ResponseEntity<ErrorResponse> {
        LOGGER.error(exception.message, exception)
        val status =  HttpStatus.CONFLICT
        val errorResponse =
            ErrorResponse(
                status = status.value(),
                message = exception.message ?: DUPLICATED_DATA_ERROR,
                path = request.requestURI,
                error = exception.message
            )
        return ResponseEntity(errorResponse, status)
    }

    @ExceptionHandler(
        EntityNotFoundException::class,
    )
    fun entityNotFoundException(
        exception: Exception,
        request: HttpServletRequest,
    ): ResponseEntity<ErrorResponse> {
        LOGGER.error(exception.message, exception)
        val status = HttpStatus.NOT_FOUND
        val errorResponse =
            ErrorResponse(
                status = status.value(),
                message = NOT_FOUND_EXCEPTION,
                path = request.requestURI,
                error = exception.message,
            )
        return ResponseEntity(errorResponse, status)
    }

    @ExceptionHandler(FeignException.Unauthorized::class)
    fun handleFeignUnauthorizedException(
        exception: FeignException.Unauthorized,
        request: HttpServletRequest,
    ): ResponseEntity<ErrorResponse> {
        LOGGER.warn("Unauthorized access: ${exception.message}")
        val status = HttpStatus.UNAUTHORIZED
        val errorResponse = ErrorResponse(
            status = status.value(),
            message = UNAUTHORIZED_ERROR,
            path = request.requestURI,
            error = exception.message
        )
        return ResponseEntity(errorResponse, status)
    }
}