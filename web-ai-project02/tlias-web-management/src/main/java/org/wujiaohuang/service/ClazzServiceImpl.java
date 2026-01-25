package org.wujiaohuang.service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.wujiaohuang.mapper.ClazzMapper;
import org.wujiaohuang.pojo.ClazzQueryParam;
import org.wujiaohuang.pojo.clazz;
import org.wujiaohuang.pojo.clazzResult;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements  ClazzService{
    @Autowired
    private ClazzMapper clazzMapper;


    @Override
    public clazzResult getDataByPageHelper(ClazzQueryParam clazzQueryParam) {
        PageHelper.startPage(clazzQueryParam.getPage(),clazzQueryParam.getPageSize());
        LocalDate time = LocalDate.now();
        List<clazz> result = clazzMapper.getData(time,clazzQueryParam);
        PageInfo<clazz> a =  PageInfo.of(result);
        return new clazzResult((int) a.getTotal(),result);
    }

    @Override
    public void deleteById(Integer id) {
        clazzMapper.deleteById(id);
    }

    @Override
    public void addClazz(clazz c) {
        c.setCreateTime(LocalDateTime.now());
        c.setUpdateTime(LocalDateTime.now());
        clazzMapper.addClazz(c);
    }

    @Override
    public clazz searchById(Integer id) {
        return clazzMapper.searchById(id);
    }

    @Override
    public void edit(clazz c) {
        c.setUpdateTime(LocalDateTime.now());
        clazzMapper.edit(c);
    }

    @Override
    public List<clazz> listAll() {
        List<clazz> result = clazzMapper.listAll();
        return result;
    }
}
