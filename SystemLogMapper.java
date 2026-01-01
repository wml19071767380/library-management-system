package com.example.library_system_backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.library_system_backend.entity.SystemLog;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SystemLogMapper extends BaseMapper<SystemLog> {
}