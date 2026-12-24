package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.result.PageResult;

import java.util.List;

public interface DishService {

    /**
     * 保存菜品与口味数据
     * @param dish
     */
    public void saveWithFlavor(DishDTO dish);


    /**
     * 分页查询
     * @param dishPageQueryDTO
     */
    PageResult getDishList(DishPageQueryDTO dishPageQueryDTO);


    /**
     * 删除菜品
     * @param ids
     */
    void deleteDish(List<Long> ids);
}
