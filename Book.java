package com.example.library_system_backend.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 图书品种实体类
 * 对应数据库表: book
 */
@Data
@TableName("book")
public class Book {

    /**
     * 图书品种唯一ID
     * 对应表字段: book_id
     */
    @TableId(value = "book_id", type = IdType.AUTO)
    private Long bookId;

    /**
     * ISBN号
     * 对应表字段: isbn
     */
    private String isbn;

    /**
     * 图书名称
     * 对应表字段: book_name
     */
    private String bookName;

    /**
     * 作者
     * 对应表字段: author
     */
    private String author;

    /**
     * 出版社
     * 对应表字段: publisher
     */
    private String publisher;

    /**
     * 中图法分类号
     * 对应表字段: category
     */
    private String category;

    /**
     * 图书原价
     * 对应表字段: price
     */
    private BigDecimal price;

    /**
     * 出版日期
     * 对应表字段: publish_date
     */
    private LocalDate publishDate;

    /**
     * 图书简介
     * 对应表字段: book_desc
     */
    private String bookDesc;

    /**
     * 创建时间
     * 对应表字段: create_time
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     * 对应表字段: update_time
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}