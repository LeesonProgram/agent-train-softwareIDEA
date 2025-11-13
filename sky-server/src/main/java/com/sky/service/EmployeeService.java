package com.sky.service;

import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.entity.Employee;
import com.sky.result.PageResult;

public interface EmployeeService {

    /**
     * 员工登录
     *
     * @param employeeLoginDTO
     * @return
     */
    Employee login(EmployeeLoginDTO employeeLoginDTO);

    /**
     * 新增员工
     *
     * @param employeeDTO
     */
    void save(EmployeeDTO employeeDTO);

    /**
     * 员工分页查询
     *
     * @param employeePageQueryDTO
     * @return
     */
    PageResult getByPage(EmployeePageQueryDTO employeePageQueryDTO);

    /**
     * 启用禁用员工
     *
     * @param status
     */
    void updateStatus(Integer status,Long id);

    Employee getById(Long id);

    /**
     * 重载update方法，因为是动态sql
     * @param employeeDTO
     */
    void updateMessage(EmployeeDTO employeeDTO);
}
