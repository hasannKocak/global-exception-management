package com.hasankocak.controller;

import com.hasankocak.dto.DtoEmployee;
import com.hasankocak.model.RootEntity;

public interface IRestEmployeeController {

    public RootEntity<DtoEmployee> findEmployeeById(Long id);
    
}
