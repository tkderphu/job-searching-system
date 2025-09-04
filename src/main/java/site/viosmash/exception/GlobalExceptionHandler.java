package site.viosmash.exception;

import jakarta.validation.ConstraintViolationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import site.viosmash.pojo.CommonResult;

/**
 * @author Nguyen Quang Phu
 * @since 04/09/2025
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ServiceException.class)
    public CommonResult<?> handleException(ServiceException ex) {
        return null;
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public CommonResult<?> handleException(ConstraintViolationException ex) {
        return null;
    }

}
