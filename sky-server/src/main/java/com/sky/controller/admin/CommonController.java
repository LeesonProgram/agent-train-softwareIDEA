package com.sky.controller.admin;

import com.sky.result.Result;
import com.sky.service.CommonService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.Scanner;

@RestController
@RequestMapping("admin/common")
@Api(tags = "文件上传接口")
@Slf4j
public class CommonController {
    @Autowired
    private CommonService commonService;

    @PostMapping("/upload")
    @ApiOperation(value = "上传文件")
    public Result upload(MultipartFile file) {
        Object o = commonService.upload(file);
        return Result.success(o);
    }
}
