package org.wujiaohuang.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import org.wujiaohuang.pojo.Emp;
import org.wujiaohuang.pojo.EmpQueryParam;
import org.wujiaohuang.pojo.PageResult;
import org.wujiaohuang.pojo.Result;
import org.wujiaohuang.service.EmpService;

import java.time.LocalDate;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;
//    @GetMapping
//    public Result get(@RequestParam(defaultValue = "1")Integer page,
//                      @RequestParam( defaultValue = "10")Integer pageSize,
//                      String name, Integer gender, @DateTimeFormat(pattern="yyyy-MM-dd")LocalDate begin,
//                      @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end){
//        log.info("分页查询:{},{},{},{},{},{}",page,pageSize,name,gender,begin,end);
//        PageResult<Emp> pageResult = empService.page(page,pageSize,name,gender,begin,end);
//        return Result.success(pageResult);
//
//    }

    @GetMapping
    public Result get(EmpQueryParam empQueryParam){
        log.info("分页查询:{}",empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }

    @PostMapping
    public Result addEmp(@RequestBody Emp employ){
        log.info("新增员工:{}",employ);
        empService.add(employ);
        return Result.success();
    }
    @DeleteMapping
    public Result delete(@RequestParam int[] ids){
        log.info("删除员工");
        empService.delete(ids);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getByID(@PathVariable int id){
        log.info("通过id查询员工");
        Emp emp = empService.getById(id);
        return Result.success(emp);

    }

    @PutMapping
    public Result updateEmp(@RequestBody Emp emp){
        empService.updateEmp(emp);
        return Result.success();
    }
}
