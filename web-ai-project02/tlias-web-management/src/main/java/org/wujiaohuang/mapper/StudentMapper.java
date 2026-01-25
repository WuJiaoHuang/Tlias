package org.wujiaohuang.mapper;


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.wujiaohuang.pojo.Student;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {

    List<Student> studentPage();

    void deleteById(List<Integer> ids);

    void addStudent(Student s);

    @Select("select * from student where id = #{id}")
    Student selectById(Integer id);

    void editStudent(Student s);

    @Update("update student set violation_score = #{score} where id = #{id}")
    void violation(Integer id, Integer score);

    List<Map<String, Object>> getStudentDegree();
}
