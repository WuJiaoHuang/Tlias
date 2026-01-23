package org.wujiaohuang.controller;


import com.github.pagehelper.PageInfo;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.wujiaohuang.pojo.ClazzQueryParam;
import org.wujiaohuang.pojo.Result;
import org.wujiaohuang.pojo.clazz;
import org.wujiaohuang.pojo.clazzResult;
import org.wujiaohuang.service.ClazzService;

@RestController
@Slf4j
@RequestMapping("/clazzs")
public class ClazzController {
@Autowired
private ClazzService clazzService;

@GetMapping
public Result getDateByPageHelper(ClazzQueryParam clazzQueryParam){
    clazzResult result = clazzService.getDataByPageHelper(clazzQueryParam);
    return Result.success(result);
}

@DeleteMapping("/{id}")
public Result deleteById(@PathVariable Integer id){
    clazzService.deleteById(id);
    return Result.success();
}

@PostMapping
public Result addClazz(@RequestBody clazz c){
    clazzService.addClazz(c);
    return Result.success();
}

@GetMapping("/{id}")
public Result searchById(@PathVariable Integer id){
    clazz result =  clazzService.searchById(id);
    return Result.success(result);
}
}
