package com.htc.ems.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.htc.ems.dto.EmployeeDto;
import com.htc.ems.entity.EmployeeJPAEntity;
import com.htc.ems.exception.ResourceNotFoundException;
import com.htc.ems.mapper.EmployeeEntityDtoMapper;
import com.htc.ems.repository.EmployeeRepository;
import com.htc.ems.service.EmployeeService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService{

	private EmployeeRepository employeeRepository;
	
	@Override
	public EmployeeDto createEmployee(EmployeeDto employeeDto) {
		
		EmployeeJPAEntity employeeJpaEntity = EmployeeEntityDtoMapper.mapToEmployeeEntity(employeeDto);
		EmployeeJPAEntity savedEmployeeJpaEntity = employeeRepository.save(employeeJpaEntity);
		
		return EmployeeEntityDtoMapper.mapToEmployeeDto(savedEmployeeJpaEntity);
	}

	@Override
	public EmployeeDto getEmployeeById(Long employeeId) {
		EmployeeJPAEntity employeeEntity = employeeRepository.findById(employeeId)
			.orElseThrow(() -> new ResourceNotFoundException("Employee not exist with given id: " + employeeId));
		
		return EmployeeEntityDtoMapper.mapToEmployeeDto(employeeEntity);
	}

	@Override
	public List<EmployeeDto> getAllEmployees() {
		List<EmployeeJPAEntity> employeeEntities = employeeRepository.findAll();
		return employeeEntities.stream().map((employee) -> EmployeeEntityDtoMapper.mapToEmployeeDto(employee)).collect(Collectors.toList());
	}

	@Override
	public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updateEmployee) {
		EmployeeJPAEntity employeeEntity = employeeRepository.findById(employeeId).orElseThrow(
				() -> new ResourceNotFoundException("Employee not exist with given id: " + employeeId)  //Lambda impl of supplier functional interface
		);
		
		employeeEntity.setFirstName(updateEmployee.getFirstName());
		employeeEntity.setLastName(updateEmployee.getLastName());
		employeeEntity.setEmail(updateEmployee.getEmail());
		
		EmployeeJPAEntity updatedEmployeeEntity = employeeRepository.save(employeeEntity);
		return EmployeeEntityDtoMapper.mapToEmployeeDto(updatedEmployeeEntity);
	}

	@Override
	public void deleteEmployee(Long employeeId) {
		employeeRepository.findById(employeeId).orElseThrow(
			() -> new ResourceNotFoundException("Employee not exist with given id: " + employeeId)
		);
		
		employeeRepository.deleteById(employeeId);
	}
}
