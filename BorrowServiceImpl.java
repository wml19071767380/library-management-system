package com.example.service.impl;

import com.example.library_system_backend.entity.BorrowRecord;
import com.example.service.BorrowService;
import org.springframework.stereotype.Service;

// 删除未使用的 import java.time.LocalDateTime;

@Service
public class BorrowServiceImpl implements BorrowService {

    @Override
    public BorrowRecord borrow(Long userId, Long copyId) {
        // 这里写借阅业务逻辑，示例返回空（需根据实际业务完善）
        return new BorrowRecord();
    }

    @Override
    public boolean returnBook(Long borrowId, Long copyId) {
        // 这里写归还业务逻辑，示例返回true（需根据实际业务完善）
        return true;
    }
}