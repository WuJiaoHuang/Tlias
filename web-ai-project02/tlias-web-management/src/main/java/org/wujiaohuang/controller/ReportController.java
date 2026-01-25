package org.wujiaohuang.controller;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.wujiaohuang.pojo.JobOption;
import org.wujiaohuang.pojo.Result;
import org.wujiaohuang.pojo.StudentOption;
import org.wujiaohuang.service.ReportService;
import org.wujiaohuang.service.StudentService;

import java.util.List;
import java.util.Map;


@Slf4j
@RestController
@RequestMapping("/report")
public class ReportController {
    @Autowired
    ReportService reportService;

    @GetMapping("/empJobData")
    public Result getJobData(){
        log.info("统计员工职位人数");

        JobOption jobOption = reportService.getEmpJobData();
        return Result.success(jobOption);
    }

    @GetMapping("/empGenderData")
    public Result getEmpGenderData(){
        log.info("统计员工性别人数");
        List<Map<String,Object>> result = reportService.getEmpGenderData();
        return Result.success(result);
    }
    @GetMapping("/studentDegreeData")
    public Result getStudentDegree(){
        List<Map<String,Object>> result = reportService.getStudentDegree();
        return Result.success(result);
    }

    @GetMapping("/studentCountData")
    public Result getStudentCountData(){
        StudentOption s = reportService.getStudentCountData();
        return Result.success(s);
    }
}
