package com.sky.mapper;

import com.sky.entity.SetmealDish;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SetMealDishMapper {


    /**
     * 根据菜品Id来查询套餐Id
     * @param ids
     * @return
     */
    List<Long> getIdByDishId(@Param("ids") List<Long> ids);
}
