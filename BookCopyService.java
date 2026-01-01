package com.example.service;

import com.example.library_system_backend.entity.BookCopy;

public interface BookCopyService {

    /**
     * 检查图书副本是否被预约
     * 
     * @param bookCopyId 图书副本ID
     * @return 已被预约返回true，否则返回false
     */
    boolean isReserved(Long bookCopyId);

    /**
     * 根据ID获取图书副本信息
     * 
     * @param bookCopyId 图书副本ID
     * @return 图书副本对象
     */
    BookCopy getById(Long bookCopyId);

    /**
     * 更新图书副本信息
     * 
     * @param bookCopy 图书副本对象
     * @return 更新是否成功
     */
    boolean update(BookCopy bookCopy);
}