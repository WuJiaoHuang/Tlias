package org.wujiaohuang.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.wujiaohuang.mapper.EmpMapper;
import org.wujiaohuang.pojo.JobOption;

import java.util.List;
import java.util.Map;


@Service
public class ReportServiceImpl implements ReportService{
    @Autowired
    private EmpMapper empMapper;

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
}
