package org.wujiaohuang.mapper;


import org.apache.ibatis.annotations.*;
import org.wujiaohuang.pojo.Emp;
import org.wujiaohuang.pojo.EmpQueryParam;

import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {

    //统计员工性别
    @MapKey("")
    List<Map<String, Object>> getEmpGender();

    //查询总记录
    @Select("select count(*) from emp e left join dept d on e.dept_id=d.id")
    public Long count();

    //分页查询
    public List<Emp> list(EmpQueryParam empQueryParam);

    //获取到对象生成的主键，并且把主键封装到employ.id
    @Options(useGeneratedKeys = true,keyProperty = "id")
    @Insert("insert into emp(username,name,gender,phone,job,salary,create_time,update_time,dept_id,entry_date,image)\n" +
            "values(#{username},#{name},#{gender},#{phone},#{job},#{salary},#{createTime},#{updateTime},#{deptId},#{entryDate},#{image})\n")
    void insert(Emp employ);



    void delete(int[] idArray);

    @Select("select * from emp where id = #{id}")
    Emp getById(int id);

    void update(Emp emp);

    //统计员工职位人数
    @MapKey("")
    List<Map<String, Object>> countEmpJobData();

    @Select("select * from emp where username = #{username} and password=#{password}")
    Emp selectByUsernameAndPassword(Emp emp);
}
