package com.example.library_system_backend.exception;

/**
 * 业务异常（运行时），用于触发事务回滚并向上层抛出清晰错误信息
 */
public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}