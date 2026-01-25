package org.wujiaohuang.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class StudentOption {
    private List<String> clazzList;
    private List<Integer> dataList;
}
