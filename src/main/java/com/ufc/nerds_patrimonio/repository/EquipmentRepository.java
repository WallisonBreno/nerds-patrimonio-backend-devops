package com.ufc.nerds_patrimonio.repository;

import com.ufc.nerds_patrimonio.model.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EquipmentRepository extends JpaRepository<Equipment, Long> 
{
    boolean existsBySerialNumber(String serialNumber);
    Optional<Equipment> findBySerialNumber(String serialNumber);
}