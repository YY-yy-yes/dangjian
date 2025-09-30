package org.exmaple.controller;


import org.exmaple.entiy.Result;
import org.exmaple.entiy.StudyResource;
import org.exmaple.mapper.StudyResourceMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 学习资料表 前端控制器
 * </p>
 *
 * @author author
 * @since 2025-09-28
 */
@RestController
@RequestMapping("/study")
public class StudyResourceController {

    @Autowired
    private StudyResourceMapper studyResourceMapper;

//    查看全部学习列表
    @GetMapping("/list")
    public Result getAlllist(){
        return Result.success(studyResourceMapper.selectList(null));
    }


}
