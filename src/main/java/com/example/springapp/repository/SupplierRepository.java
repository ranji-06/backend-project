package com.example.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.springapp.model.Supplier;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {
}
