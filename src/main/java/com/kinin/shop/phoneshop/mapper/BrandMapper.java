package com.kinin.shop.phoneshop.mapper;

import com.kinin.shop.phoneshop.dto.BrandDTO;
import com.kinin.shop.phoneshop.entity.Brand;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface BrandMapper {
    BrandMapper INSTANCE = Mappers.getMapper(BrandMapper.class);

    Brand toBrand(BrandDTO dto);

    BrandDTO toBrandDTO(Brand entity);
}