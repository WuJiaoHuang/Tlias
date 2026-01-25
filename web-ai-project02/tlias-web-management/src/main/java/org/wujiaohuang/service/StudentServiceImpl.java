package org.wujiaohuang.service;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.wujiaohuang.mapper.StudentMapper;
import org.wujiaohuang.pojo.Student;
import org.wujiaohuang.pojo.StudentQueryParam;
import org.wujiaohuang.pojo.StudentResult;

import java.util.List;

@Service
public class StudentServiceImpl implements  StudentService{
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public StudentResult studentPage(StudentQueryParam p) {
        PageHelper.startPage(p.getPage(),p.getPageSize());
        List<Student> s= studentMapper.studentPage();
        Page<Student> page = (Page<Student>)s;
        return new StudentResult((int) page.getTotal(),page.getResult());
    }

    @Override
    public void deleteById(List<Integer> ids) {
        studentMapper.deleteById(ids);
    }

    @Override
    public void addStudent(Student s) {
        studentMapper.addStudent(s);
    }

    @Override
    public Student selectById(Integer id) {
        Student s = studentMapper.selectById(id);
        return s;

    }

    @Override
    public void editStudent(Student s) {
        studentMapper.editStudent(s);
    }

    @Override
    public void violation(Integer id, Integer score) {
        studentMapper.violation(id,score);

    }
}
