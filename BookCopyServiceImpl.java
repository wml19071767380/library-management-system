package com.example.service.impl;

import com.example.library_system_backend.entity.BookCopy;
import com.example.library_system_backend.mapper.BookCopyMapper;
import com.example.service.BookCopyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookCopyServiceImpl implements BookCopyService {

    @Autowired
    private BookCopyMapper bookCopyMapper;

    @Override
    public boolean isReserved(Long bookCopyId) {
        // 从数据库获取图书副本信息
        BookCopy bookCopy = bookCopyMapper.selectById(bookCopyId);
        // 假设 BookCopy 实体类中有一个 reserved 字段，类型为 Boolean
        return bookCopy != null && Boolean.TRUE.equals(bookCopy.getReserved());
    }

    @Override
    public BookCopy getById(Long bookCopyId) {
        return bookCopyMapper.selectById(bookCopyId);
    }

    @Override
    public boolean update(BookCopy bookCopy) {
        return bookCopyMapper.updateById(bookCopy) > 0;
    }
}