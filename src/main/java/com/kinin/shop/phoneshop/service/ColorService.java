package com.kinin.shop.phoneshop.service;


import com.kinin.shop.phoneshop.dto.ColorDTO;
import com.kinin.shop.phoneshop.entity.Color;

public interface ColorService {
    ColorDTO create(ColorDTO color);
    Color getById(Long id);
}