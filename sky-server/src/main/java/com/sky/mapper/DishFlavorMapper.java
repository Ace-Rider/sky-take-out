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

    void save(@Param("flavors") List<DishFlavor> flavors);
}
