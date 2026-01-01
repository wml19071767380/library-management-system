package com.example.controller;

import lombok.Data;

@Data
public class BorrowRequest {
    private Long userId;
    private Long copyId;
}