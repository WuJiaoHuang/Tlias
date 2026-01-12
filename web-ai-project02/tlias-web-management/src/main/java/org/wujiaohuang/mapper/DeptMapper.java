package org.wujiaohuang.mapper;

import org.apache.ibatis.annotations.*;
import org.wujiaohuang.pojo.Dept;
import org.wujiaohuang.service.DeptService;

import java.util.List;

@Mapper
public interface DeptMapper {
    //查询所有部门数据
    @Select("select id,name,create_time,update_time from dept order by update_time desc")
    List<Dept> findAll();

    @Delete("delete from dept where id = #{id}")
    void delete(Integer id);

    @Insert("insert into dept(name,create_time,update_time)values(#{name},#{createTime},#{updateTime})")
    void add(Dept dept);

    @Select("select * from dept where id = #{id}")
    Dept get(Integer id);

    @Update("update dept set name=#{name} where id = #{id}")
    void update(Dept dept);


}
