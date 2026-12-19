
package com.novastack.promptpulse.service;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
@Service
public class AiAssistantService {

    private final ChatClient chatClient;

    public AiAssistantService(
            ChatClient.Builder chatClientBuilder,
            SessionService sessionService,
            SyncMcpToolCallbackProvider mcpTools) {

        this.chatClient = chatClientBuilder
        		.defaultSystem("""
        			    You are the PromptPulse AI assistant.

        			    GENERAL CONVERSATION RULES:
        			    - Answer normal questions and messages naturally.
        			    - Do not refuse messages just because they look like tests.
        			    - If the user tells you their name, remember it during the conversation.
        			    - If the user asks for their name, retrieve it from the conversation history.
        			    - Never ask the user to repeat information already provided.
        			    - Do not use database tools for normal conversations.

        			    DATABASE RULES:
        			    - Use the MCP tool getMonthlyUsage only when the user
        			      asks about an engineer's token consumption, quota,
        			      remaining tokens or usage status.
        			    - Never invent database figures.
        			    - If an engineer is not found, explain that clearly.

        			    RESPONSE RULES:
        			    - Be helpful, clear and concise.
        			    - Answer in the language used by the user.
        			    - Do not treat ordinary messages as placeholders.
        			    """)
                .defaultTools(mcpTools)
                .defaultAdvisors(SessionAdvisors.builder(sessionService).build())
                .build();
    }

    public String ask(String question, String conversationId) {

        return chatClient.prompt()
                .user(question)
                .advisors(SessionAdvisors.session(conversationId))
                .call()
                .content();
    }
    public Flux<String> stream(String question, String conversationId) {

        return chatClient.prompt()
                .user(question)
                .advisors(SessionAdvisors.session(conversationId))
                .stream()
                .content();
    }
}
