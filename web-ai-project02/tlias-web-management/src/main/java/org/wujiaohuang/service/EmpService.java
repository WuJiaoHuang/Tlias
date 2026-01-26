package org.wujiaohuang.service;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.RequestParam;
import org.wujiaohuang.pojo.Emp;
import org.wujiaohuang.pojo.EmpQueryParam;
import org.wujiaohuang.pojo.LoginInfo;
import org.wujiaohuang.pojo.PageResult;

import java.time.LocalDate;

public interface EmpService {
    PageResult<Emp> page(EmpQueryParam empQueryParam);

    void add(Emp employ);

    void delete(int[] idArray);

    Emp getById(int id);

    void updateEmp(Emp emp);

    LoginInfo login(Emp emp);
    //PageResult<Emp> page(Integer page, Integer pageSize,String name, Integer gender, LocalDate begin, LocalDate end);
}
