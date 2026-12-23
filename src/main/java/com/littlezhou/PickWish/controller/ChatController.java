package com.littlezhou.PickWish.controller;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import org.springframework.web.bind.annotation.*;

@RestController
public class ChatController {

    private final OpenAiChatModel qwenChatModel;

    public ChatController(OpenAiChatModel qwenChatModel){
        this.qwenChatModel = qwenChatModel;
    }

    // 接收前端发来的提问
    public record ChatReq(String prompt){}
    //统一返回前端的包装对象
    public record ChatResp(boolean success,String answer){}


   @PostMapping ("/demo/chat")
    public ChatResp demoChat(@RequestBody ChatReq req){
       try {
           SystemMessage systemMessage = SystemMessage.from("你是安徽高考志愿填报顾问，全程使用中文回答，熟悉安徽高考投档、位次、冲稳保策略，不要输出英文。");
           UserMessage userMessage = UserMessage.from(req.prompt);
           var resp = qwenChatModel.chat(systemMessage,userMessage);
           String answer = resp.aiMessage().text();

           return new ChatResp(true,answer);

       } catch (Exception e) {
           e.printStackTrace();
           return new ChatResp(false,"调用大模型异常：" + e.getMessage());
       }
    }


}
