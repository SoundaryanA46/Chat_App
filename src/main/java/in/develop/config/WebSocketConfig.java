package in.develop.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.*;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    // Register the STOMP endpoint with SockJS fallback
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // Use setAllowedOriginPatterns("*") if you are on Spring Boot 2.4+, or setAllowedOrigins("*")
        registry.addEndpoint("/chat").setAllowedOriginPatterns("*").withSockJS();
    }

    // Configure message broker for in-app messaging
    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.enableSimpleBroker("/topic");  // Simple in-memory broker for subscriptions.
        registry.setApplicationDestinationPrefixes("/app"); // Prefix for messages from client to server.
    }
}
