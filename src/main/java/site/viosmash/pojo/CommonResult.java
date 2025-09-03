package site.viosmash.pojo;

import lombok.Data;

@Data
public class CommonResult <T>{
    private T data;
    private String message;
    private int code;

    public CommonResult(T data, String message, int code) {
        this.data = data;
        this.message = message;
        this.code = code;
    }

    public static <T> CommonResult<T> success(T data) {
        return new CommonResult<>(data, "success", 200);
    }
    public static <T> CommonResult<T> error(String message, int code) {
        return new CommonResult<>(null, message, code);
    }
}
