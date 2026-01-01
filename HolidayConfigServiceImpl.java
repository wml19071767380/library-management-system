package com.example.service.impl;

import com.example.service.HolidayConfigService;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;

@Service
public class HolidayConfigServiceImpl implements HolidayConfigService {

    @Override
    public LocalDate skipHolidays(LocalDate date) {
        // 简单实现：跳过周六和周日
        while (isHoliday(date)) {
            date = date.plusDays(1);
        }
        return date;
    }

    /**
     * 判断某一天是否是节假日
     * 
     * @param date 要判断的日期
     * @return 是节假日返回true，否则返回false
     */
    private boolean isHoliday(LocalDate date) {
        // 这里可以扩展，从数据库或配置文件中读取节假日信息
        // 示例：只判断是否是周末
        return date.getDayOfWeek() == DayOfWeek.SATURDAY || date.getDayOfWeek() == DayOfWeek.SUNDAY;
    }
}