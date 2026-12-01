package com.jia.springboot1.controller;

import com.jia.springboot1.pojo.vo.BlogTypeCount;
import com.jia.springboot1.service.IBlogService;
import com.jia.springboot1.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping("/echarts")
public class EChartsController {
    @Autowired
    private IBlogService blogService;

    @RequestMapping("/toECharts")
    public String toECharts() {
        return "echarts";
    }

    @RequestMapping("/selectBlogTypeCount")
    @ResponseBody
    public Result selectBlogTypeCount() {
        List<BlogTypeCount> list = blogService.selectBlogTypeCount();
        return Result.ok(list);
    }

}