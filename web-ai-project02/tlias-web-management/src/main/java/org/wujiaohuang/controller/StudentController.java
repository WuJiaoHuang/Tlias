package org.wujiaohuang.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.wujiaohuang.pojo.Result;
import org.wujiaohuang.pojo.Student;
import org.wujiaohuang.pojo.StudentQueryParam;
import org.wujiaohuang.pojo.StudentResult;
import org.wujiaohuang.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping
    public Result studentPage(StudentQueryParam p){
        StudentResult r = studentService.studentPage(p);
        return Result.success(r);
    }

    @DeleteMapping("/{ids}")
    public Result deleteById(@PathVariable List<Integer> ids){
        studentService.deleteById(ids);
        return Result.success();
    }

    @PostMapping
    public Result add(@RequestBody Student s){
        studentService.addStudent(s);
        return Result.success();
    }


    @GetMapping("/{id}")
    public Result selectById(@PathVariable Integer id){
        Student s = studentService.selectById(id);
        return Result.success(s);
    }

    @PutMapping
    public Result edit(@RequestBody Student s){
        studentService.editStudent(s);
        return Result.success();
    }

    @PutMapping("/violation/{id}/{score}")
    public Result violation(@PathVariable Integer id,@PathVariable Integer score){
        studentService.violation(id,score);
        return Result.success();
    }

}
