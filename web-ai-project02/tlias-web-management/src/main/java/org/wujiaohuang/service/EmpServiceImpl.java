package org.wujiaohuang.service;


import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.wujiaohuang.mapper.EmpExprMapper;
import org.wujiaohuang.mapper.EmpMapper;
import org.wujiaohuang.pojo.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService{
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;

    @Autowired
    private EmpLogService empLogService;
    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        //设置分页参数
        PageHelper.startPage(empQueryParam.getPage(),empQueryParam.getPageSize());
        //执行查询
        List<Emp> empList = empMapper.list(empQueryParam);
        Page<Emp> p = (Page<Emp>)empList;
        return new PageResult<Emp>(p.getTotal(),p.getResult());
    }


    @Transactional
    @Override
    public void add(Emp emp) {
        try {
            //添加员工基础信息
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);


            //保存员工工作经历信息
            List<EmpExpr> exprList = emp.getExprList();
            if (!CollectionUtils.isEmpty(exprList)) {
                //遍历集合，为empId赋值
                exprList.forEach(empExpr ->
                        {
                            empExpr.setEmpId(emp.getId());
                        }

                );

                empExprMapper.insertBatch(exprList);
            }
        }finally {
            //记录操作日志
            EmpLog emplog = new EmpLog(null,LocalDateTime.now(),"新增员工:"+emp);
            empLogService.insertLog(emplog);
        }

    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public void delete(int[] idArray) {
        empMapper.delete(idArray);
        empExprMapper.delete(idArray);
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public Emp getById(int id) {

        Emp emp = empMapper.getById(id);
        ArrayList<EmpExpr> expr = empExprMapper.getById(id);
        emp.setExprList(expr);
        return emp;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateEmp(Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.update(emp);
        empExprMapper.deleteByID(emp);
        empExprMapper.addByID(emp);
    }
}
