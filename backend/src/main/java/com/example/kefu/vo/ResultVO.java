package com.example.kefu.vo;


import lombok.Data;

@Data
public class ResultVO<T>{

    private Integer code;
    private String message;
    private T data;




    public static <T> ResultVO<T> success(T data) {
        ResultVO<T> VO = new ResultVO<>();
        VO.setCode(200);
        VO.setMessage("操作成功");
        VO.setData(data);
        return VO;
    }

    public static <T> ResultVO<T> success(String message,T data){
        ResultVO<T> VO = new ResultVO<>();
        VO.setCode(200);
        VO.setMessage(message);
        VO.setData(data);
        return VO;
    }

    public static <T> ResultVO<T> fail(String message){
        ResultVO<T> VO = new ResultVO<>();
        VO.setCode(500);
        VO.setMessage(message);
        return VO;
    }

    public static <T> ResultVO<T> fail(Integer code,String message){
        ResultVO<T> VO = new ResultVO<>();
        VO.setCode(code);
        VO.setMessage(message);
        return VO;
    }
}












