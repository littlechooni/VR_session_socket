package kr.dbas.psychologyvrsocket.controller;

import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import kr.dbas.psychologyvrsocket.service.socket.SocketService;
import kr.dbas.psychologyvrsocket.utils.ApiResponse;

@RestController
public class MessageController extends BaseController {
    private final SocketService socketIOService;

    @Autowired
    public MessageController(SocketService socketIOService) {
        this.socketIOService = socketIOService;
    }
    
    /**
     * 강제 로그아웃을 위한 처리
     * @param userId
     * @return
     * @throws Exception
     */
    @CrossOrigin("*")
    @GetMapping("/forceLogout")
    @ResponseBody
    public ApiResponse forceLogout(@RequestParam("userId") String userId) throws Exception {
        
        ApiResponse apiResponse = new ApiResponse(0, null, null);
        try {
            Map<String, Object> professor = new HashMap<>();
            professor.put("message", "duplicateSession");

            JSONObject jsonObject = new JSONObject(professor);
            apiResponse = sendMessageToClients(userId, jsonObject.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
        return apiResponse;
    }
    
    /**
     * 이전 브라우저에 메시지 보내기
     * @param userId
     * @param message
     * @return
     */
    private ApiResponse sendMessageToClients(String userId, String message) {
    	return socketIOService.sendMessageToClient(userId,message);
    }
}
