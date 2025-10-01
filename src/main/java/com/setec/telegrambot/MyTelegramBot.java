package com.setec.telegrambot;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.request.SendMessage;
import com.pengrad.telegrambot.response.SendResponse;

import lombok.Data;

@Service
@Data
public class MyTelegramBot {
    
    @Value("${token}")
    private String token;

    @Value("${chat_id}")
    private long chatId;

    private TelegramBot bot;

    public SendResponse messageResponse(String text) {
        if (bot == null) {
            bot = new TelegramBot(token);
        }
        return bot.execute(new SendMessage(chatId, text));
    }
}