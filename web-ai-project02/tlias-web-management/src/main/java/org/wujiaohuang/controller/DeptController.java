package org.wujiaohuang.controller;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.wujiaohuang.pojo.Dept;
import org.wujiaohuang.pojo.Result;
import org.wujiaohuang.service.DeptService;

import static org.springframework.web.bind.annotation.RequestMethod.GET;

@Slf4j
@RestController
public class DeptController {


    @Autowired
    private DeptService deptService;
    @GetMapping("/depts")
    public Result list(){
        log.info("查询全部部门数据");
        return Result.success(deptService.findAll());
    }


    @DeleteMapping("/depts")
    public Result delete(Integer id){
        log.info("删除部门");
        deptService.delete(id);
        return Result.success();

    }

    @PostMapping("/depts")
    public Result add(@RequestBody Dept dept){
        //这里的{}是占位符
        log.info("添加部门:{}",dept);
        deptService.add(dept);
        return Result.success();
    }
    @GetMapping("/depts/{id}")
    public Result get(@PathVariable Integer id){

        log.info("根据ID查询部门数据:{}",id);
        return Result.success(deptService.get(id));

    }

    @PutMapping ("/depts")
    public Result update(@RequestBody Dept dept){
        log.info("修改部门:{}",dept);
        deptService.update(dept);
        return Result.success();
    }
}
