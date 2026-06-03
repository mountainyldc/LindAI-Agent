package com.modelmanager.LinAIagent.ai;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
// AiChatService,负责创建代理实例

@Configuration
public class AiChatService {
    @Resource
    private ChatModel chatModel;
    @Bean
    public AiChat aiChat(){
        return AiServices.create(AiChat.class,chatModel);
    }
}
