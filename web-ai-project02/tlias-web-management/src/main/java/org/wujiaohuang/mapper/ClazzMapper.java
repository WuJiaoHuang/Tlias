package org.wujiaohuang.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.wujiaohuang.pojo.ClazzQueryParam;
import org.wujiaohuang.pojo.clazz;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Mapper
public interface ClazzMapper {


    List<clazz> getData(@Param("time")LocalDate time,@Param("p") ClazzQueryParam p);

    @Delete("delete from clazz where id = #{id}")
    void deleteById(Integer id);

    void addClazz(clazz c);

    @Select("select * from clazz where id = #{id}")
    clazz searchById(Integer id);

    void edit(clazz c);

    @Select("select * from clazz")
    List<clazz> listAll();

    List<Map<String, Object>> StudentCountData();
}
