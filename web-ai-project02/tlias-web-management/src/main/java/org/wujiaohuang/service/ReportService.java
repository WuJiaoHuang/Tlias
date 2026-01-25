package org.wujiaohuang.service;

import org.wujiaohuang.pojo.JobOption;
import org.wujiaohuang.pojo.StudentOption;

import java.util.List;
import java.util.Map;

public interface ReportService {

    JobOption getEmpJobData();

    List<Map<String, Object>> getEmpGenderData();

    List<Map<String, Object>> getStudentDegree();

    StudentOption getStudentCountData();
}
