package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.result.PageResult;
import com.sky.vo.DishVO;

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


    /**
     * 获取菜品信息
     * @param id
     * @return
     */
    DishVO getDishById(Long id);


    /**
     * 修改菜品
     * @param dish
     */
    void updateDish(DishDTO dish);
}
