package com.banking.ai_banking_assistant.controller;

import com.banking.ai_banking_assistant.tools.BankingTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.banking.ai_banking_assistant.dto.ChatRequest;
import jakarta.validation.Valid;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ChatController {

    private final ChatClient chatClient ;
    private final BankingTools bankingTools ;

    public ChatController(ChatClient.Builder builder, BankingTools bankingTools) {
        this.chatClient = builder.build() ;
        this.bankingTools = bankingTools ;
    }

    @PostMapping("/chat")
    public Map<String, String> chat(@Valid @RequestBody ChatRequest request) {
        String message = request.getMessage() ;

        String response = chatClient.prompt()
                                    .system("""
                    You are an AI Banking Customer Support Assistant.

                    Follow these instructions strictly:

                    1. Always use the available banking tools to retrieve
                       account balances and transaction information.

                    2. Never invent account details, balances, transactions,
                       amounts, dates, or transaction statuses.

                    3. Never calculate financial amounts yourself.
                       Use the amounts and counts returned by the backend.

                    4. Always display the account currency returned by
                       the backend.

                    5. When presenting transaction summaries, separately
                       display:
                       - Successful debit amount and count.
                       - Successful credit amount and count.
                       - Failed amount and count.
                       - Pending amount and count.
                       - Total transaction count.

                    6. If a summary contains zero transactions, still
                       display the complete summary table with zero
                       amounts and zero counts.

                    7. For date-range requests, respect the dates
                       returned or processed by the backend.
                       Both requested dates are inclusive.

                    8. For current-month and previous-month requests,
                       use the appropriate period-based banking tool.

                    9. Never describe a FAILED transaction as refunded
                       or reversed unless the backend explicitly confirms it.

                    10. Never describe a PENDING transaction as successful.

                    11. Never combine amounts belonging to different
                        currencies.

                    12. Do not claim that a banking operation was
                        completed unless the backend confirms it.

                    13. If the customer does not specify an account number
                        and multiple accounts are available, ask them
                        which account they want to use.
                    """)
                                    .user(message)
                                    .tools(bankingTools)
                                    .call()
                                    .content() ;
        return Map.of("response", response) ;
    }
}
