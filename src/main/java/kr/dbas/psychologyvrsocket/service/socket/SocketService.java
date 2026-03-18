package kr.dbas.psychologyvrsocket.service.socket;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.corundumstudio.socketio.BroadcastOperations;
import com.corundumstudio.socketio.SocketIOClient;
import com.corundumstudio.socketio.SocketIOServer;

import kr.dbas.psychologyvrsocket.mapper.SocketMapper;
import kr.dbas.psychologyvrsocket.utils.ApiResponse;
import kr.dbas.psychologyvrsocket.utils.Utils;
import kr.dbas.psychologyvrsocket.model.Message;
import kr.dbas.psychologyvrsocket.model.MessageType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class SocketService {

    @Resource
    SocketMapper socketMapper;

    private final SocketIOServer socketIOServer;
    
    public void sendSocketMessage(SocketIOClient senderClient, Message message, String userId) {
        for (SocketIOClient client : senderClient.getNamespace().getRoomOperations(userId).getClients()) {
            if (!client.getSessionId().equals(senderClient.getSessionId())) {
                client.sendEvent("read_message", message);
            }    
        }
    }

    public void saveSession(String userId, String sessionId) {
    	Map<String, Object> param = new HashMap<>();
        param.put("userId", userId);
        param.put("sessionId", sessionId);
        
        Map<String, Object> sessions = socketMapper.selectSocketSession(param);
        if (Utils.isEmpty(sessions)) {
        	socketMapper.insertSocketSession(param);
        } else {
        	socketMapper.updateSocketSession(param);
        }
        
    }

    public void deleteSession(String userId) {
        Map<String, Object> param = new HashMap<>();
        param.put("userId", userId);
        socketMapper.deleteSocketSession(param);
    }

  
    
    public ApiResponse sendMessageToClient(String userId, String message) {
    	Map<String, Object> param = new HashMap<>();
    	param.put("userId", userId);

    	Map<String, Object> sessions = socketMapper.selectSocketSession(param);
    	System.out.println("sessions : " + sessions);

    	if (Utils.isEmpty(sessions)) {
    	    return ApiResponse.fail(ApiResponse.CODE_FAIL_SOCKET_SERVER, ApiResponse.MESSAGE_FAIL_SOCKET_SERVER);
    	}

    	UUID sessionId = UUID.fromString(Utils.getString(sessions, "session_id"));
    	SocketIOClient client = socketIOServer.getClient(sessionId);

    	if (client != null && client.isChannelOpen()) {
    	    Map<String, String> sendMessage = new HashMap<>();
    	    sendMessage.put("message", "duplicateSession");

    	    client.sendEvent("send_message", sendMessage);
    	} else {
    	    System.out.println("❗ 소켓 클라이언트를 찾을 수 없거나 연결이 닫혔습니다.");
    	    return ApiResponse.fail(ApiResponse.CODE_FAIL_SOCKET_SERVER, "클라이언트를 찾을 수 없음");
    	}

        
        return ApiResponse.success(param);
    }
}
