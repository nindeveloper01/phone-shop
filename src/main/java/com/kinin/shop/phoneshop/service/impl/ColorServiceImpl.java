package com.kinin.shop.phoneshop.service.impl;

import com.kinin.shop.phoneshop.dto.ColorDTO;
import com.kinin.shop.phoneshop.entity.Color;
import com.kinin.shop.phoneshop.exception.ResourceNotFoundException;
import com.kinin.shop.phoneshop.mapper.ColorMapper;
import com.kinin.shop.phoneshop.repository.ColorRepository;
import com.kinin.shop.phoneshop.service.ColorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ColorServiceImpl implements ColorService {
    private final ColorRepository colorRepository;
    private final ColorMapper colorMapper;
    @Override
    public ColorDTO create(ColorDTO colorDTO) {
        Color color = colorMapper.toColor(colorDTO);
        color = colorRepository.save(color);
        return colorMapper.toColorDTO(color);
    }

    @Override
    public Color getById(Long id) {
        return colorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Color", id));
    }


}
