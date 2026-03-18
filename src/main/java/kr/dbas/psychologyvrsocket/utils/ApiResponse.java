package kr.dbas.psychologyvrsocket.utils;

import java.util.Map;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApiResponse {
	
	private int resultCode;
	private String message;
	private Map<String, Object> body;
	
	public static int CODE_SUCESS = 1000;
	public static int CODE_DATA_EMPTY = 1001;
	public static int CODE_FAIL_ADD_DEVICE = 1002;
	public static int CODE_FAIL_SOCKET_SERVER = 1003;
	
	
	
	private final static String MESSAGE_SUCCESS = "SUCCESS";
	public final static String MESSAGE_DATA_EMPTY = "데이터가 존재하지 않습니다.";
	public final static String MESSAGE_FAIL_ADD_DEVICE = "기기등록에 실패했습니다.";
	public final static String MESSAGE_FAIL_SOCKET_SERVER = "소켓 연결에 실패했습니다.";
	
	public static ApiResponse success(Map<String, Object> body) {
        return new ApiResponse(CODE_SUCESS, MESSAGE_SUCCESS, body);
    }
	
	public static ApiResponse fail(int code, String message) {
        return new ApiResponse(code, message, null);
    }
	
	public static ApiResponse fail(int code, String message, Map<String, Object> body) {
        return new ApiResponse(code, message, body);
    }
	
}
