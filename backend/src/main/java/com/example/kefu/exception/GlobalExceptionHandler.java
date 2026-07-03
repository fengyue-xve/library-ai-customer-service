package com.example.kefu.exception;

import com.example.kefu.vo.ResultVO;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @RestControllerAdvice全局异常处理器
 * @ExceptionHandler异常处理器
 *
 * 作为全局异常处理页，其中将异常信息报为三层
 * 先导入所需工具类及其他骨架
 * 然后在globalexception类中进行分层
 * 1.businessexception层，负责将所有此类中的错误信息和错误码返回，将返回信息对应相关错误码及错误信息
 * 2.RuntimeException层，把此类下除了businessexception外的错误信息统一返回
 * 3.Exception层，将所有除了上两层的错误信息全部收集，统一返回系统错误。
 */
@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(BusinessException.class)
    public ResultVO<Void> handlerBusinessException (BusinessException e){
        return ResultVO.fail (e.getCode(),e.getMessage());
    }

    @ExceptionHandler(RuntimeException.class)
    public ResultVO<Void> handlerRuntimeException (RuntimeException e){
        return ResultVO.fail ("运行时异常");
    }

    @ExceptionHandler(Exception.class)
    public ResultVO<Void> handlerException (Exception e){
        return ResultVO.fail ("系统异常，请稍后再试");
    }

}
