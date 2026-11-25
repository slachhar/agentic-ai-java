package org.example;

import dev.langchain4j.agent.tool.ToolSpecification;
import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.mcp.client.DefaultMcpClient;
import dev.langchain4j.mcp.client.McpClient;
import dev.langchain4j.mcp.client.transport.McpTransport;
import dev.langchain4j.mcp.client.transport.stdio.StdioMcpTransport;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

import java.nio.file.FileSystem;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("MCp filesystem demo!");
        OpenAiChatModel model = OpenAiChatModel.builder()
                .apiKey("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")
                .modelName("gpt-4o-mini")
                .build();

        McpTransport transport = StdioMcpTransport.builder()
                .command(List.of(
                        "cmd", "/c",
                        "npx", "-y",
                        "@modelcontextprotocol/server-filesystem",
                        "--read-only",
                        "C:\\Users\\slachhar\\OneDrive - OpenText\\Engine Help"
                ))
                .logEvents(true)
                .build();

        McpClient mcpClient = DefaultMcpClient.builder()
                .key("filesystem-server")
                .transport(transport)
                .build();

//        List<ToolSpecification> tools = mcpClient.listTools();
//        for(ToolSpecification tool : tools)
//        {
//            System.out.println("Tool: " + tool.name());
//            System.out.println("Description: " + tool.description());
//            System.out.println("Parameters: " + tool.parameters());
//        }

        McpToolProvider toolProvider = McpToolProvider.builder()
                .mcpClients(mcpClient)
                .build();

        FileAssistant assistant = AiServices.builder(FileAssistant.class)
                .chatModel(model)
                .toolProvider(toolProvider)
                .build();

        String answer = assistant.chat("Are there any .txt files in the folder?");
        System.out.println("Answer: " + answer);
    }
}