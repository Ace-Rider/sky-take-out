package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.constant.MessageConstant;
import com.sky.constant.StatusConstant;
import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.entity.DishFlavor;
import com.sky.exception.DeletionNotAllowedException;
import com.sky.mapper.DishFlavorMapper;
import com.sky.mapper.DishMapper;
import com.sky.mapper.SetMealDishMapper;
import com.sky.mapper.SetmealMapper;
import com.sky.result.PageResult;
import com.sky.service.DishService;
import com.sky.vo.DishVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class DishServiceImpl implements DishService {

    @Autowired
    private DishMapper dishMapper;

    @Autowired
    private DishFlavorMapper dishFlavorMapper;

    @Autowired
    private SetMealDishMapper setMealDishMapper;

    /**
     * 新增菜品与口味
     *
     * @param dishDTO
     */
    @Override
    @Transactional
    public void saveWithFlavor(DishDTO dishDTO) {

        Dish dish = new Dish();
        BeanUtils.copyProperties(dishDTO, dish);

        dishMapper.save(dish);

        List<DishFlavor> flavors = dishDTO.getFlavors();
        if (flavors != null && flavors.size() > 0) {
            flavors.forEach(flavor -> {
                flavor.setDishId(dish.getId());
            });
            dishFlavorMapper.save(flavors);
        }

    }


    /**
     * 分页查询
     * @param dishPageQueryDTO
     */
    @Override
    public PageResult getDishList(DishPageQueryDTO dishPageQueryDTO) {
        PageHelper.startPage(dishPageQueryDTO.getPage(),dishPageQueryDTO.getPageSize());
        List<DishVO> list = dishMapper.getDishList(dishPageQueryDTO);
        Page<DishVO> pageInfo = (Page<DishVO>) list;
        PageResult pageResult = new PageResult(pageInfo.getTotal(),pageInfo.getResult());
        return pageResult;
    }


    /**
     * 删除菜品
     * @param ids
     */
    @Override
    @Transactional
    public void deleteDish(List<Long> ids) {

        // 判断当前菜品是否能够删除-是否存在起售中的菜品
        for (Long id : ids) {
            Dish dish = dishMapper.getDishById(id);
            if (dish.getStatus() == StatusConstant.ENABLE) {
                // 当前菜品处于起售中
                throw new DeletionNotAllowedException(MessageConstant.DISH_ON_SALE);
            }
        }
        // 判断当前菜品是否能够给删除-是否被套餐关联
        List<Long> setMealDishIds = setMealDishMapper.getIdByDishId(ids);
        if (setMealDishIds != null && setMealDishIds.size() > 0) {
            throw new DeletionNotAllowedException(MessageConstant.DISH_BE_RELATED_BY_SETMEAL);
        }
        // 删除菜品表中的数据
        dishMapper.deleteDishById(ids);
        // 删除口味数据
        dishFlavorMapper.deletDishFlavorByDishId(ids);
    }

    /**
     * 获取菜品信息
     * @param id
     * @return
     */
    @Override
    public DishVO getDishById(Long id) {
        Dish dish = dishMapper.getDishById(id);
        DishVO dishVO = new DishVO();
        BeanUtils.copyProperties(dish, dishVO);
        List<DishFlavor> dishFlavor = dishFlavorMapper.getFlavorByDishId(id);
        dishVO.setFlavors(dishFlavor);
        return dishVO;
    }


    /**
     * 修改菜品
     * @param dish
     */
    @Override
    @Transactional
    public void updateDish(DishDTO dish) {
        Dish d  = new  Dish();
        BeanUtils.copyProperties(dish, d);
        dishMapper.updateDish(d);
        List<DishFlavor> dishFlavor = dish.getFlavors();
        if (dishFlavor == null || dishFlavor.size() == 0) {
            return;
        }
        for (DishFlavor flavor : dishFlavor) {
            flavor.setDishId(dish.getId());
        }
        List<Long> ids = new ArrayList<>();
        ids.add(dish.getId());
        dishFlavorMapper.deletDishFlavorByDishId(ids);
        dishFlavorMapper.save(dishFlavor);
    }
}
