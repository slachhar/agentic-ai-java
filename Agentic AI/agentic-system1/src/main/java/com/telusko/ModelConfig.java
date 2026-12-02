package com.telusko;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

public class ModelConfig
{
    public static ChatModel getChatModel()
    {
        return OpenAiChatModel.builder()

                .apiKey("your-openai-api-key")

                .modelName("gpt-4o-mini")

                .temperature(0.2)

                .build();
    }
}
