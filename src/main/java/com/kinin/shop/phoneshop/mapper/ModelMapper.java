package com.kinin.shop.phoneshop.mapper;

import com.kinin.shop.phoneshop.dto.ModelDTO;
import com.kinin.shop.phoneshop.entity.Model;
import com.kinin.shop.phoneshop.service.BrandService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring" ,uses = {BrandService.class})
public interface ModelMapper {
    ModelMapper INSTANCE = Mappers.getMapper(ModelMapper.class);
    @Mapping(target = "brand" ,source = "brandId")
    Model toModel(ModelDTO dto);
    @Mapping(target = "brandId", source = "brand.id")
    ModelDTO toModelDTO(Model entity);
}
