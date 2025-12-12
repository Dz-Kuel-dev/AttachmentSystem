package com.deniz.AttachmentSystem.websocket;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.ChannelRegistration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

//zusätzlich für dummy
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;


@Configuration
@EnableWebSocketMessageBroker//Aktiviert den Nachrichtenaustausch mit STOMP.
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws-chat")//definiert WebSocket-Einstiegspunkt
                .setAllowedOriginPatterns("*")
                .withSockJS();
    }

    @Override
    // /topic/ und /user/ sind nur Broker-Kanäle --> sieht man nicht in der url oder ctrl ...
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.enableSimpleBroker("/topic", "/queue");//Broker erstellen: Alle Messages, die an "/topic/..." gehen --> BROADCAST an alle WebSocket-Clients
        registry.setApplicationDestinationPrefixes("/app");//alle "/app/.." --> an Controller
        registry.setUserDestinationPrefix("/user");
    }

    @Override
    public void configureClientInboundChannel(ChannelRegistration registration) {
        registration.interceptors(new ChannelInterceptor() {
            @Override
            public Message<?> preSend(Message<?> message, MessageChannel channel) {
                StompHeaderAccessor accessor = StompHeaderAccessor.wrap(message);
                //todo: entfernen wenn authentification da ist
                if (accessor.getUser() == null) {
                    // setze Dummy, da noch kein user login da ist
                    accessor.setUser(() -> accessor.getSessionId());  // SessionId als Username
                }
                return message;
            }
        });
    }
}
