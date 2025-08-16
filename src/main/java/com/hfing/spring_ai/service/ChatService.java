package com.hfing.spring_ai.service;

import com.hfing.spring_ai.dto.ChatRequest;
import com.hfing.spring_ai.dto.ExpenseInfo;
import com.hfing.spring_ai.dto.FilmInfo;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.content.Media;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class ChatService {
    private final ChatClient  chatClient;

    public ChatService(ChatClient.Builder builder) {
        chatClient = builder.build();
    }


    public ExpenseInfo chat(ChatRequest chatRequest) {

        SystemMessage systemMessage = new SystemMessage("""
                You are HFing AI Shop
                You should response with a formal voice
                """);

        UserMessage userMessage = new UserMessage(chatRequest.message());
        Prompt prompt = new Prompt(systemMessage, userMessage);
        return chatClient
                .prompt(prompt)
                .call()
                .entity(ExpenseInfo.class);
    }

    public String chatWithImage(MultipartFile file, String message){
        Media media =  Media.builder().mimeType(MimeTypeUtils.parseMimeType(file.getContentType())).data(file.getResource()).build();

        ChatOptions chatOptions = ChatOptions.builder()
                .temperature(1.0).build();

        return  chatClient.prompt()
                .options(chatOptions)
                .system("You are HFing AI Shop")
                .user(promptUserSpec
                        -> promptUserSpec.media(media)
                        .text(message))
                .call()
                .content();
    }
}
