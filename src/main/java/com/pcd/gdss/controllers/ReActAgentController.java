package com.GDSS.react_agent.Controller;

import com.GDSS.react_agent.model.ChatResponse;
import com.GDSS.react_agent.model.DeciderRanking;
import com.GDSS.react_agent.model.DecisionResponse;
import com.GDSS.react_agent.service.ReActAgentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/react-agent")
public class ReActAgentController {

    @Autowired
    private ReActAgentService agentService;

    @PostMapping("/process")
    public DecisionResponse processRankings(@RequestParam String sessionId, @RequestBody List<DeciderRanking> rankings) {
        return agentService.processDecision(sessionId, rankings);
    }

    @PostMapping("/chat")
    public ChatResponse handleQuery(@RequestParam String sessionId, @RequestBody String userQuery) {
        return agentService.handleUserQuery(sessionId, userQuery);
    }
}