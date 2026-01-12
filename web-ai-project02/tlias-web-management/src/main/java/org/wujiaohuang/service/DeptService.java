package org.wujiaohuang.service;


import org.wujiaohuang.pojo.Dept;

public interface DeptService {
   //查询所有部门数据
    Object findAll();

    void delete(Integer Id);

    void add(Dept dept);

    Dept get(Integer id);

    void update(Dept dept);
}
