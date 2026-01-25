package org.wujiaohuang.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@AllArgsConstructor
@Data
public class StudentResult {
    private Integer total;
    private List<Student> rows;
}
