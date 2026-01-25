package org.wujiaohuang.service;

import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.wujiaohuang.pojo.ClazzQueryParam;
import org.wujiaohuang.pojo.clazz;
import org.wujiaohuang.pojo.clazzResult;

import java.util.List;


public interface ClazzService {


    clazzResult getDataByPageHelper(ClazzQueryParam clazzQueryParam);

    void deleteById(Integer id);

    void addClazz(clazz c);

    clazz searchById(Integer id);

    void edit(clazz c);

    List<clazz> listAll();
}
