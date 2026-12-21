package com.sky.service;

import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.entity.Employee;
import com.sky.result.PageResult;

import java.util.List;

public interface EmployeeService {

    /**
     * 员工登录
     * @param employeeLoginDTO
     * @return
     */
    Employee login(EmployeeLoginDTO employeeLoginDTO);


    /**
     * 新增员工方法
     * @param employeeDTO
     */
    void save(EmployeeDTO employeeDTO);


    /**
     * 获取员工列表
     * @param employeePageQueryDTO
     * @return
     */
    PageResult getEmployeeList(EmployeePageQueryDTO employeePageQueryDTO);

    /**
     * 启用、禁用员工账号
     * @param id
     * @param status
     */
    void updateStatus(Long id, Integer status);


    /**
     * 根据ID获取员工信息
     * @param id
     */
    Employee getEmployeeById(Long id);


    /**
     * 修改员工信息
     * @param employeeDTO
     */
    void updateEmployeeStatus(EmployeeDTO employeeDTO);
}
