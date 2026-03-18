package kr.dbas.psychologyvrsocket.service.socket;

import com.corundumstudio.socketio.SocketIOServer;
import com.corundumstudio.socketio.listener.ConnectListener;
import com.corundumstudio.socketio.listener.DataListener;
import com.corundumstudio.socketio.listener.DisconnectListener;

import kr.dbas.psychologyvrsocket.model.Message;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@Slf4j
public class SocketModule {

	private final SocketIOServer server;
    private final SocketService socketService;

    public SocketModule(SocketIOServer server, SocketService socketService) {
        this.server = server;
        this.socketService = socketService;
        server.addConnectListener(onConnected());
        server.addDisconnectListener(onDisconnected());
    }


    private ConnectListener onConnected() {
        return (client) -> {
            String userId = client.getHandshakeData().getSingleUrlParam("userId");
            client.joinRoom(userId);

            socketService.saveSession(userId, client.getSessionId().toString());
        };    
    }

    private DisconnectListener onDisconnected() {
        return (client) -> {
            String userId = client.getHandshakeData().getSingleUrlParam("userId");
            client.leaveRoom(userId);
            socketService.deleteSession(userId);
        }; 
    }    
}
