package com.htc.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.htc.ems.entity.EmployeeJPAEntity;

public interface EmployeeRepository extends JpaRepository<EmployeeJPAEntity, Long>{

}
