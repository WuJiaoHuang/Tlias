package org.wujiaohuang.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.wujiaohuang.mapper.ClazzMapper;
import org.wujiaohuang.mapper.EmpMapper;
import org.wujiaohuang.mapper.StudentMapper;
import org.wujiaohuang.pojo.JobOption;
import org.wujiaohuang.pojo.StudentOption;

import java.util.List;
import java.util.Map;


@Service
public class ReportServiceImpl implements ReportService{
    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private ClazzMapper clazzMapper;

    @Override
    public JobOption getEmpJobData() {
        //调用mapper接口，获取统计数据
        List<Map<String,Object>> list = empMapper.countEmpJobData();

        //组装结束，并返回
        List<Object> jobList =list.stream().map(dataMap-> dataMap.get("pos")).toList();
        List<Object> dataList = list.stream().map(dataMap->dataMap.get("num")).toList();
        return new JobOption(jobList,dataList);
    }

    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        return empMapper.getEmpGender();
    }

    @Override
    public List<Map<String, Object>> getStudentDegree() {
        return studentMapper.getStudentDegree();
    }

    @Override
    public StudentOption getStudentCountData() {
        List<Map<String,Object>> s = clazzMapper.StudentCountData();
        List<String> clazzList = s.stream().map(
                item->(String)item.get("name")).toList();
        List<Integer> dataList = s.stream().map(
                item->((Number)item.get("num")).intValue()
        ).toList();
        return new StudentOption(clazzList,dataList);
    }
}
