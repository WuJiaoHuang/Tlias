package org.wujiaohuang.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@AllArgsConstructor
@Data
public class clazzResult {
    private Integer total;
    private List<clazz> rows;
}
