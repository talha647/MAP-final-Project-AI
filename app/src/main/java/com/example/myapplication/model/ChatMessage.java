package com.example.myapplication.model;

public class ChatMessage {
    private String message;
    private boolean isUser;
    private boolean isCategoryList;

    public ChatMessage(String message, boolean isUser) {
        this.message = message;
        this.isUser = isUser;
        this.isCategoryList = false;
    }

    public ChatMessage(String message, boolean isUser, boolean isCategoryList) {
        this.message = message;
        this.isUser = isUser;
        this.isCategoryList = isCategoryList;
    }

    public String getMessage() { return message; }
    public boolean isUser() { return isUser; }
    public boolean isCategoryList() { return isCategoryList; }
}
