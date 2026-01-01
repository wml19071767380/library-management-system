package com.example.library_system_backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.library_system_backend.entity.Book;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BookMapper extends BaseMapper<Book> {
}