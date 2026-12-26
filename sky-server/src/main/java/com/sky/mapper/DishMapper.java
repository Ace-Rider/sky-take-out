package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.enumeration.OperationType;
import com.sky.vo.DishVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DishMapper {

    /**
     * 根据分类id查询菜品数量
     * @param categoryId
     * @return
     */
    @Select("select count(id) from dish where category_id = #{categoryId}")
    Integer countByCategoryId(Long categoryId);


    /**
     * 新增菜品与口味
     * @param dish
     */
    @AutoFill(OperationType.INSERT)
    void save(Dish dish);


    /**
     * 分页查询
     * @param dishPageQueryDTO
     * @return
     */
    List<DishVO> getDishList(DishPageQueryDTO dishPageQueryDTO);

    /**
     * 根据ID查对应的菜品信息
     * @param id
     * @return
     */
    @Select("select * from dish where id = #{id}")
    Dish getDishById(Long id);


    /**
     * 删除菜品
     * @param ids
     */
    void deleteDishById(@Param("ids") List<Long> ids);


    /**
     * 修改菜品
     * @param dish
     */
    @AutoFill(OperationType.UPDATE)
    void updateDish(Dish dish);
}
