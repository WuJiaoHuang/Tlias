package org.wujiaohuang.service;

import org.wujiaohuang.pojo.Student;
import org.wujiaohuang.pojo.StudentQueryParam;
import org.wujiaohuang.pojo.StudentResult;

import java.util.List;

public interface StudentService {
    StudentResult studentPage(StudentQueryParam p);

    void deleteById(List<Integer> ids);

    void addStudent(Student s);

    Student selectById(Integer id);

    void editStudent(Student s);

    void violation(Integer id, Integer score);
}
