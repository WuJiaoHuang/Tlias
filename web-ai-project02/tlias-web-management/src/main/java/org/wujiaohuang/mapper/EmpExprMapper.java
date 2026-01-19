package org.wujiaohuang.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.wujiaohuang.pojo.Emp;
import org.wujiaohuang.pojo.EmpExpr;

import java.util.ArrayList;
import java.util.List;

//员工工作经历的mapper
@Mapper
public interface EmpExprMapper {

    void insertBatch(List<EmpExpr> exprList);

    void delete(int[] idArray);

    @Select("select * from emp_expr where emp_id = #{id}")
    ArrayList<EmpExpr> getById(int id);

    @Delete("delete from emp_expr where emp_id = #{id}")
    void deleteByID(Emp emp);


    void addByID(Emp emp);
}
