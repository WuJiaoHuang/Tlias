package org.wujiaohuang.mapper;


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.wujiaohuang.pojo.Emp;

import java.util.List;

@Mapper
public interface EmpMapper {

    //查询总记录
    @Select("select count(*) from emp e left join dept d on e.dept_id=d.id")
    public Long count();

    //分页查询
    @Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id order by e.id desc")
    public List<Emp> list();
}
