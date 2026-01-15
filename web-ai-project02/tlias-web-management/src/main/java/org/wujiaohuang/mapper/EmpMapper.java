package org.wujiaohuang.mapper;


import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.wujiaohuang.pojo.Emp;
import org.wujiaohuang.pojo.EmpQueryParam;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface EmpMapper {

    //查询总记录
    @Select("select count(*) from emp e left join dept d on e.dept_id=d.id")
    public Long count();

    //分页查询
    public List<Emp> list(EmpQueryParam empQueryParam);

    //获取到对象生成的主键，并且把主键封装到employ.id
    @Options(useGeneratedKeys = true,keyProperty = "id")
    @Insert("insert into emp(username,name,gender,phone,job,salary,create_time,update_time,dept_id,entry_date)\n" +
            "values(#{username},#{name},#{gender},#{phone},#{job},#{salary},#{createTime},#{updateTime},#{deptId},#{entryDate})\n")
    void insert(Emp employ);
}
