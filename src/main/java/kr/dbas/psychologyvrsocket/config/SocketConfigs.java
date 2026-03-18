package kr.dbas.psychologyvrsocket.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.corundumstudio.socketio.SocketConfig;
import com.corundumstudio.socketio.SocketIOServer;

@Configuration
public class SocketConfigs {

    @Bean
	public SocketIOServer socketIOServer() {
    	SocketConfig socketConfig = new SocketConfig();
        socketConfig.setTcpNoDelay(true);
        socketConfig.setSoLinger(0);
        
		com.corundumstudio.socketio.Configuration config = new com.corundumstudio.socketio.Configuration();
		config.setSocketConfig(socketConfig);
		config.setHostname("0.0.0.0");
		config.setPort(7777);
		config.setBossThreads(1);
		config.setWorkerThreads(100);
		config.setAllowCustomRequests(true);
        config.setUpgradeTimeout(1000000);
        config.setPingTimeout(6000000);
        config.setPingInterval(25000);
        config.setOrigin("https://vr-test.com");
		return new SocketIOServer(config);
	}	
}
