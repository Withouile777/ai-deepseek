package org.example.ai.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RequiredArgsConstructor
@RestController
@RequestMapping("/ai")
public class ChatController {

    private final ChatClient chatClient;




    @RequestMapping(value = "/chat", produces = "text/html;charset=utf-8" )
    public Flux<String> chat(@RequestParam("prompt") String prompt,
                             @RequestParam(value = "conversationId", required = false) String conversationId) {
        String currentConversationId = StringUtils.hasText(conversationId)
                ? conversationId
                : ChatMemory.DEFAULT_CONVERSATION_ID;
        return chatClient
                .prompt()
                .advisors(spec -> spec.param(ChatMemory.CONVERSATION_ID, currentConversationId))
                .user(prompt)
                .stream()
                .content();
    }
}
