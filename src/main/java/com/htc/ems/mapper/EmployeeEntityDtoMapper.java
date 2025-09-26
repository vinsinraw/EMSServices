package com.htc.ems.mapper;

import com.htc.ems.dto.EmployeeDto;
import com.htc.ems.entity.EmployeeJPAEntity;

/*
 * Employee Dto class/object is used to transfer data from client to server
 * When we build rest services, we use EmployeeDto to capture response from restful apis
 * 
 * Mapper class is created to map EmployeeJPAEntity class to employeeDto and employeeDto to EmployeeJPAEntity class
 * When we build restful services, we need to convert employeeDto to employeeEntity and vice versa.
 * So instead of writing this conversion logic in all the classes, we create this mapper class to keep the common logic.
 */
public class EmployeeEntityDtoMapper {
	//Employee is JPA Entity (DB entity object). EmployeeDto is Java object to which DB values are mapped
	
	//mapping EmployeeEntity to EmployeeDto
	public static EmployeeDto mapToEmployeeDto(EmployeeJPAEntity employeeEntity) {   
		return new EmployeeDto(		
			employeeEntity.getId(),
			employeeEntity.getFirstName(),
			employeeEntity.getLastName(),
			employeeEntity.getEmail()
		);
	}
	
	//mapping EmployeeDto to EmployeeEntity 
	public static EmployeeJPAEntity mapToEmployeeEntity(EmployeeDto employeeDto) {
		return new EmployeeJPAEntity(
			employeeDto.getId(),
			employeeDto.getFirstName(),
			employeeDto.getLastName(),
			employeeDto.getEmail()
		);
	}
}
