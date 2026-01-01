package com.example.library_system_backend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("book_copy")
public class BookCopy {
    @TableId(type = IdType.AUTO)
    private Long copyId;
    private Long bookId;
    private String status;
    private Boolean reserved;
}