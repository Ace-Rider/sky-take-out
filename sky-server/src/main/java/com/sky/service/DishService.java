package com.sky.service;

import com.sky.dto.DishDTO;

public interface DishService {

    /**
     * 保存菜品与口味数据
     * @param dish
     */
    public void saveWithFlavor(DishDTO dish);
}
