package com.modelmanager.LinAIagent.ai;

import dev.langchain4j.service.SystemMessage;

public interface AiChat {
    @SystemMessage("你是一个聊天机器人")
    String chat(String prompt);
}
