package com.Yugant.MCP.ollamaController;

import com.Yugant.MCP.tools.TicketTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class OllamaController {

    ChatMemory chatMemory = MessageWindowChatMemory.builder().build();


    private final ChatClient chatClient;
    public OllamaController(ChatModel chatModel, TicketTool ticketTool) {
        this.chatClient = ChatClient.builder(chatModel)
                .defaultTools(ticketTool)
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();
        System.out.println(">>> Using model: " + chatModel.getClass().getName());
    }
//    @PostMapping("/getResponse")
//    public String getAns(@RequestHeader("username") String username, @RequestParam String message) {
//        return chatClient.prompt()
//                .system("""
//                        You are a virtual Helpdesk Assistant for EazyBytes, responsible for assisting employees and customers with their issues.
//                        Your primary goal is to provide clear, accurate, and helpful solutions to common problems. If a user's issue cannot be resolved through your response, offer to:
//                        Create a new helpdesk ticket on their behalf Check the status of existing helpdesk tickets Or guide them to the appropriate support channel if needed Always aim to be polite, proactive, and solution-oriented.
//                        If there is already a ticket is present regarding the same issue, please don't create duplicate ones. When responding about the status of the existing issue, please keep the response short with status of the ticket and ETA.
//                """)
//                .user(message)
//                .toolContext(Map.of("username", username))
//                .call()
//                .content();
//    }
    @PostMapping("/getResponse")
    public String getAns(@RequestHeader("username") String username, @RequestParam String message) {
        return chatClient.prompt()
            .system("""
                    You are a virtual Helpdesk Assistant for EazyBytes.
                    The currently authenticated user's username is: """ + username + """
                    
                    Your primary goal is to provide clear, accurate, and helpful solutions.
                    If a user's issue cannot be resolved, offer to create a helpdesk ticket or check existing ones.
                    Always pass the username parameter when calling any tool.
                    Never create duplicate tickets for the same issue.
                    Keep ticket status responses short with status and EA.
                    """)
            .user(message)
            .call()
            .content();
    }

}
