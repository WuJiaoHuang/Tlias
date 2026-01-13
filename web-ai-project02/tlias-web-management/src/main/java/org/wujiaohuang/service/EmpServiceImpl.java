package org.wujiaohuang.service;


import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.RequestParam;
import org.wujiaohuang.mapper.EmpExprMapper;
import org.wujiaohuang.mapper.EmpMapper;
import org.wujiaohuang.pojo.Emp;
import org.wujiaohuang.pojo.EmpExpr;
import org.wujiaohuang.pojo.EmpQueryParam;
import org.wujiaohuang.pojo.PageResult;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService{
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;

    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        //设置分页参数
        PageHelper.startPage(empQueryParam.getPage(),empQueryParam.getPageSize());
        //执行查询
        List<Emp> empList = empMapper.list(empQueryParam);
        Page<Emp> p = (Page<Emp>)empList;
        return new PageResult<Emp>(p.getTotal(),p.getResult());
    }

    @Override
    public void add(Emp employ) {
        //添加员工基础信息
        employ.setCreateTime(LocalDateTime.now());
        employ.setUpdateTime(LocalDateTime.now());
        empMapper.add(employ);


        //保存员工工作经历信息
        List<EmpExpr> exprList = employ.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            //遍历集合，为empId赋值
            exprList.forEach(empExpr ->
                    {
                        empExpr.setEmpId(employ.getId());
                    }

            );

            empExprMapper.insertBatch(exprList);
        }
    }
//
//    @Override
//    public PageResult<Emp> page(Integer page, Integer pageSize,String name, Integer gender,  LocalDate begin, LocalDate end) {
//        // 设置分页参数
//        PageHelper.startPage(page, pageSize);
//
//        // 执行查询
//        List<Emp> empList = empMapper.list(name, gender, begin,end);
//        //封装pageHelper返回的查询结果，将结果强转为Page<Emp>
//        Page<Emp> p = (Page<Emp>) empList;
//        return new PageResult<Emp>(p.getTotal(),p.getResult());
//    }
}
