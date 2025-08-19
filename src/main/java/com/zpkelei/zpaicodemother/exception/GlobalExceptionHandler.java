package com.zpkelei.zpaicodemother.exception;


import com.zpkelei.zpaicodemother.common.BaseResponse;
import com.zpkelei.zpaicodemother.common.ResultUtils;
import io.swagger.v3.oas.annotations.Hidden;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// 由于本项目使用的 Spring Boot 版本 >= 3.5
// 并且是 OpenAPI 3 版本的 Knife4j
// 这会导致 @RestControllerAdvice 注解不兼容
// 添加@Hidden注解 使类不被 Swagger 加载
@Hidden
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public BaseResponse<?> businessExceptionHandler(BusinessException e) {
        log.error("BusinessException", e);
        return ResultUtils.error(e.getCode(), e.getMessage());
    }

    @ExceptionHandler(RuntimeException.class)
    public BaseResponse<?> runtimeExceptionHandler(RuntimeException e) {
        log.error("RuntimeException", e);
        return ResultUtils.error(ErrorCode.SYSTEM_ERROR, "系统错误");
    }
}
