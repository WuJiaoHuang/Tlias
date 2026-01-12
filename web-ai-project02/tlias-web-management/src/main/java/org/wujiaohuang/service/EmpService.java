package org.wujiaohuang.service;

import org.springframework.web.bind.annotation.RequestParam;
import org.wujiaohuang.pojo.Emp;
import org.wujiaohuang.pojo.PageResult;

public interface EmpService {
    PageResult<Emp> page(Integer page, Integer pageSize);
}
