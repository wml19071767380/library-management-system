package com.example.library_system_backend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("user")
public class User {
    @TableId(type = IdType.AUTO)
    private Long userId;
    private String username;
    private String password;
    private String phone;
    private String role;
    private Integer borrowLimit;
    private Boolean isFrozen;
    private BigDecimal unpaidFine;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}