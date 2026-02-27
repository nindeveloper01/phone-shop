package com.kinin.shop.phoneshop.repository;

import com.kinin.shop.phoneshop.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionRepository extends JpaRepository<Permission, Long> {
}
