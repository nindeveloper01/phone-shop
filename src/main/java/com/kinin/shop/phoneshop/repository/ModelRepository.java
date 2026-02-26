package com.kinin.shop.phoneshop.repository;

import com.kinin.shop.phoneshop.entity.Model;
import com.kinin.shop.phoneshop.spec.ModelSpec;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface ModelRepository   extends JpaRepository<Model, Long>, JpaSpecificationExecutor<Model> {
    List<Model> findByBrandId(Long brandId);
}
