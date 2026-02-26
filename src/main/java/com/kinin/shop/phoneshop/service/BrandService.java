package com.kinin.shop.phoneshop.service;

import com.kinin.shop.phoneshop.dto.BrandDTO;
import com.kinin.shop.phoneshop.entity.Brand;
import org.springframework.data.domain.Page;

import java.util.Map;

public interface BrandService {
    BrandDTO create(BrandDTO brandDTO);

    BrandDTO getById(Long brandId);

    Page<Brand> getBrands(Map<String, String> params);

    BrandDTO update(Long brandId, BrandDTO brandDTO);
    Brand getId(Long id);
}
