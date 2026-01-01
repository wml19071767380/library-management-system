package com.example.service;

import com.example.library_system_backend.entity.BorrowRecord;

public interface BorrowService {
    // 借阅图书方法
    BorrowRecord borrow(Long userId, Long copyId);

    // 归还图书方法（新增）
    boolean returnBook(Long borrowId, Long copyId);
}