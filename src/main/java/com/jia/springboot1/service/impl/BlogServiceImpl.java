package com.jia.springboot1.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.jia.springboot1.mapper.BlogMapper;
import com.jia.springboot1.pojo.Blog;
import com.jia.springboot1.pojo.query.BlogQuery;
import com.jia.springboot1.pojo.vo.BlogTypeCount;
import com.jia.springboot1.service.IBlogService;
import com.jia.springboot1.util.LayUITableResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BlogServiceImpl implements IBlogService {
    @Autowired
    private BlogMapper blogMapper;

    @Override
    public LayUITableResult list(BlogQuery blogQuery) {
        //开启分页
        PageHelper.startPage(blogQuery.getPage(), blogQuery.getLimit());
        //因为我们使用PageHelper开启了分页，那么查找所有的sql语句会自动拼接分页参数limit
        List<Blog> list = blogMapper.list(blogQuery);
        //查找一共多少数量，为了算一共有多少也
        PageInfo pageInfo = new PageInfo(list);
        long totalCount = pageInfo.getTotal();

        return LayUITableResult.ok((int) totalCount, list);
    }

    @Override
    @Transactional
    public void deleteById(Integer id) {
        blogMapper.deleteById(id);
    }

    @Override
    @Transactional
    public void deleteAll(Integer[] ids) {
        //一条 SQL 批量删除，配合事务，中途失败整体回滚
        if (ids != null && ids.length > 0) {
            blogMapper.deleteByIds(ids);
        }
    }

    @Override
    @Transactional
    public void add(Blog blog) {
        blogMapper.add(blog);
    }

    @Override
    public List<BlogTypeCount> selectBlogTypeCount() {
        return blogMapper.selectBlogTypeCount();
    }

}
