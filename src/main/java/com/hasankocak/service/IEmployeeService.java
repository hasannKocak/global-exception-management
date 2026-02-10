package com.hasankocak.service;

import com.hasankocak.dto.DtoEmployee;

public interface IEmployeeService {

    public DtoEmployee findEmployeeById(Long id);
}
