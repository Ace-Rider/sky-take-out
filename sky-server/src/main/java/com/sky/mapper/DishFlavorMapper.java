package com.sky.mapper;

import com.sky.entity.DishFlavor;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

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


    /**
     * 获取菜品信息
     * @param dishId
     * @return
     */
    @Select("select * from dish_flavor where dish_id = #{dishId}")
    List<DishFlavor> getFlavorByDishId(Long dishId);

}
