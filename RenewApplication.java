package com.example.library_system_backend.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 续借申请实体类
 * 对应数据库表: renew_application
 */
@Data // 自动生成 Getter, Setter, toString 等方法
@TableName("renew_application") // 指定对应的数据库表名
public class RenewApplication {

    /**
     * 续借申请唯一ID
     * 对应表字段: renew_id
     */
    @TableId(value = "renew_id", type = IdType.AUTO)
    private Long renewId;

    /**
     * 关联借阅记录ID
     * 对应表字段: record_id
     */
    private Long recordId;

    /**
     * 申请时间
     * 对应表字段: apply_time
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime applyTime;

    /**
     * 审核状态：pending-待审核, approved-已批准, rejected-已拒绝
     * 对应表字段: audit_status
     */
    private String auditStatus;

    /**
     * 审核时间
     * 对应表字段: audit_time
     */
    private LocalDateTime auditTime;

    /**
     * 审核人ID (关联用户表，允许为空)
     * 对应表字段: audit_user_id
     */
    private Long auditUserId;

    /**
     * 通知状态：0-未通知, 1-已通知
     * 对应表字段: is_notified
     */
    private Integer isNotified;

    /**
     * 记录创建时间
     * 对应表字段: create_time
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 记录更新时间
     * 对应表字段: update_time
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}