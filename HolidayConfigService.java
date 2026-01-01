package com.example.service;

import java.time.LocalDate;

public interface HolidayConfigService {

    /**
     * 计算应还日期，自动跳过节假日
     * 
     * @param date 初始日期
     * @return 跳过节假日后的日期
     */
    LocalDate skipHolidays(LocalDate date);
}