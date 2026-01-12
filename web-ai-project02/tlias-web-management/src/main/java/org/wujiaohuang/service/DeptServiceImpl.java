package org.wujiaohuang.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.wujiaohuang.mapper.DeptMapper;
import org.wujiaohuang.pojo.Dept;

import java.time.LocalDateTime;

@Service
public class DeptServiceImpl implements DeptService{

    @Autowired
    private DeptMapper deptMapper;

    @Override
    public Object findAll() {
        return deptMapper.findAll();
    }

    @Override
    public void delete(Integer Id) {
        deptMapper.delete(Id);
    }

    @Override
    public void add(Dept dept) {
        //1.补全基础属性-createTime,updateTime
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        //调用 Mapper 接口方法插入数据
        deptMapper.add(dept);
    }

    @Override
    public Dept get(Integer id) {
        return deptMapper.get(id);
    }

    @Override
    public void update(Dept dept) {
        deptMapper.update(dept);
    }
}
