package com.telusko;

import dev.langchain4j.agentic.AgenticServices;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)
    {
        TravelAdvisor travelAgent = AgenticServices.agentBuilder(TravelAdvisor.class)
                .chatModel(ModelConfig.getChatModel())
                .build();

        String travelPlan = travelAgent.planTrip("Bengaluru", 100000, 5);
        System.out.println(travelPlan);



    }
}