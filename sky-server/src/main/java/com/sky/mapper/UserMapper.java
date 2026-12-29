package com.sky.mapper;

import com.sky.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapper {


    /**
     * 查询用户
     * @param openId
     * @return
     */
    @Select("select * from user where id = #{openId}")
    public User getUserByOpenId(String openId);


    /**
     * 创建新用户
     * @param user
     */
    void insert(User user);
}
