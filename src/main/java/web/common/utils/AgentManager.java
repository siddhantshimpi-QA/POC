package web.common.utils;

import java.util.HashMap;
import java.util.Map;

import web.common.agents.WebBrowserAgent;

public class AgentManager {
    private static Map<String, WebBrowserAgent> agents = new HashMap<>();

    public static WebBrowserAgent getAgent(String name) {
        return agents.computeIfAbsent(name, k -> {
            WebBrowserAgent agent = new WebBrowserAgent();
            agent.start();
            return agent;
        });
    }
}
