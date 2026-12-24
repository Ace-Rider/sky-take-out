package com.sky.mapper;

import com.sky.entity.DishFlavor;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 菜品口味
 */
@Mapper
public interface DishFlavorMapper {

    /**
     * 保存菜品的口味
     * @param flavors
     */
    void save(@Param("flavors") List<DishFlavor> flavors);


    /**
     * 根据菜品的ID来删除对应的口味
     * @param ids
     */
    void deletDishFlavorByDishId(@Param("ids") List<Long> ids);
}
