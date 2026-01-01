package com.example.library_system_backend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("borrow_record")
public class BorrowRecord {
    @TableId(type = IdType.AUTO)
    private Long recordId;
    private Long userId;
    private Long bookCopyId;
    private Date borrowDate;
    private Date dueDate;
    private Date returnDate;
    private Boolean returnStatus;
}