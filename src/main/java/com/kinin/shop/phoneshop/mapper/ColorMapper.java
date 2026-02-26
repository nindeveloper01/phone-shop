package com.kinin.shop.phoneshop.mapper;

import com.kinin.shop.phoneshop.dto.ColorDTO;
import com.kinin.shop.phoneshop.entity.Color;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ColorMapper {
    ColorMapper INSTANCE = Mappers.getMapper(ColorMapper.class);

    Color toColor(ColorDTO color);
    ColorDTO toColorDTO(Color color);
}
