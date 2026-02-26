package com.kinin.shop.phoneshop.mapper;

import com.kinin.shop.phoneshop.dto.ProductDTO;
import com.kinin.shop.phoneshop.dto.ProductImportDTO;
import com.kinin.shop.phoneshop.entity.Product;
import com.kinin.shop.phoneshop.entity.ProductImportHistory;
import com.kinin.shop.phoneshop.service.ColorService;
import com.kinin.shop.phoneshop.service.ModelService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring",
        uses = {ModelService.class, ColorService.class})
public interface ProductMapper {

    @Mapping(target = "model", source = "modelId")
    @Mapping(target = "color", source = "colorId")
    Product toProduct(ProductDTO productDTO);

    @Mapping(target = "dateImport", source = "importDTO.importDate")
    @Mapping(target = "pricePerUnit", source = "importDTO.importPrice")
    @Mapping(target = "product", source = "product")
    @Mapping(target = "id", ignore = true)
    ProductImportHistory toProductImportHistory(ProductImportDTO importDTO, Product product);


}