package com.example.library_system_backend.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 节假日配置实体类
 * 对应数据库表: holiday_config
 */
@Data
@TableName("holiday_config")
public class HolidayConfig {

    /**
     * 节假日唯一ID
     * 对应表字段: holiday_id
     */
    @TableId(value = "holiday_id", type = IdType.AUTO)
    private Long holidayId;

    /**
     * 节假日日期
     * 对应表字段: holiday_date
     */
    private LocalDate holidayDate;

    /**
     * 节假日名称：如春节、国庆节、周末等
     * 对应表字段: holiday_name
     */
    private String holidayName;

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