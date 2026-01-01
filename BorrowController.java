package com.example.controller;

import com.example.library_system_backend.common.Result;

import com.example.library_system_backend.entity.BorrowRecord;
import com.example.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/borrow")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    @PostMapping("/create")
    public Result<BorrowRecord> borrowBook(@RequestBody BorrowRequest request) {
        try {
            BorrowRecord record = borrowService.borrow(request.getUserId(), request.getCopyId());
            return Result.success(record);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/return")
    public Result<Boolean> returnBook(@RequestBody ReturnRequest request) {
        try {
            boolean result = borrowService.returnBook(request.getBorrowId(), request.getCopyId());
            return Result.success(result);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}