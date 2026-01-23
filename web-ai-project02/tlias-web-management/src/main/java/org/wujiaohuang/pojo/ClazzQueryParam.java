package org.wujiaohuang.pojo;


import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class ClazzQueryParam {
    private String name;
    //d:月中的天，表示一个月中的第几天
    //D:年中的天，表示一年中的第几天
    @DateTimeFormat(pattern = "yyyy/MM/dd")
    private LocalDate begin;
    @DateTimeFormat(pattern = "yyyy/MM/dd")
    private LocalDate end;
    private Integer page = 1;
    private Integer pageSize = 10;
}
