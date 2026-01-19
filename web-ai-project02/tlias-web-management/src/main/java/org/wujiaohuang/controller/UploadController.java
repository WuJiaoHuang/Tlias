package org.wujiaohuang.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.wujiaohuang.pojo.Result;
import org.wujiaohuang.utils.AliyunOSSOperator;

import java.io.File;
import java.io.IOException;
import java.util.UUID;


//前端传回来的参数要与接收的参数一致，不然就要用@RequestParam
@Slf4j
@RestController
public class UploadController {

    //本地磁盘存储方案
//    @PostMapping("/upload")
//    public Result upload(String name, Integer age, MultipartFile file) throws IOException {
//        log.info("接收参数:{},{},{}",name,age,file);
//        //获取上传文件的原始文件名
//        String originalFilename = file.getOriginalFilename();
//        String newFileName = UUID.randomUUID().toString();
//        //lastIndexOf(".")表示最后一个点的索引(从0开始数)
//        //substring(num)表示从索引为num的开始一直到最后一个字符，这里截取的就类似于(.jpg)
//        //substring(beginIndex,endIndex)左闭右开
//        String type = originalFilename.substring(originalFilename.lastIndexOf("."));
//        //保存文件
//        //注意：这里不能直接用uuid命名，要加上文件后缀名
//        file.transferTo(new File("D:/HuaweiMoveData/Users/HW/Desktop/testFile/"+newFileName+type));
//
//        return Result.success();
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    @PostMapping("/upload")
        public Result upload(MultipartFile file) throws Exception {
            log.info("文件上传:{}",file.getOriginalFilename());
            //将文件交给oss存储管理
            String url = aliyunOSSOperator.upload(file.getBytes(),file.getOriginalFilename());
            log.info("文件上传OSS,url:{}",url);
            return Result.success(url);
    }


}
