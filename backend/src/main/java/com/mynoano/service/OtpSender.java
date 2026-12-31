package com.mynoano.service;

public interface OtpSender {
    void send(String email, String code);
}