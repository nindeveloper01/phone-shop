package com.kinin.shop.phoneshop.service;

import com.kinin.shop.phoneshop.dto.ModelDTO;
import com.kinin.shop.phoneshop.dto.PageDTO;
import com.kinin.shop.phoneshop.entity.Model;

import java.util.List;
import java.util.Map;

public interface ModelService {
    ModelDTO save(ModelDTO modelDTO);
    List<ModelDTO> getByBrand(Long brandId);
    Model getById(Long id);
    ModelDTO getModelById(Long id);
    PageDTO getModels(Map<String, String> params);
}
