package in.develop.Controller;

import in.develop.model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller
public class ChatController {

    // Map messages from /app/send to /topic/messages
    @MessageMapping("/send")
    @SendTo("/topic/messages")
    public ChatMessage send(ChatMessage message) {
        // Log to console for debugging (check your IDE/terminal)
        System.out.println("Received from client: " + message.getSender() + " - " + message.getContent());

        // Set the current time as timestamp in HH:mm:ss format
        message.setTimestamp(LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
        return message;
    }
}
