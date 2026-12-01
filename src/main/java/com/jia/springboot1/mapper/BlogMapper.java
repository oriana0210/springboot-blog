package com.jia.springboot1.mapper;

import com.jia.springboot1.pojo.Blog;
import com.jia.springboot1.pojo.query.BlogQuery;
import com.jia.springboot1.pojo.vo.BlogTypeCount;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BlogMapper {
    List<Blog> list(BlogQuery blogQuery);

    void add(Blog blog);

    void deleteById(Integer id);

    void deleteByIds(@Param("ids") Integer[] ids);

    List<BlogTypeCount> selectBlogTypeCount();
}
