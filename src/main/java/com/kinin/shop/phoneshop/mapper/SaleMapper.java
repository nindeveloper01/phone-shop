package com.kinin.shop.phoneshop.mapper;

import com.kinin.shop.phoneshop.dto.SaleDTO;
import com.kinin.shop.phoneshop.entity.Sale;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SaleMapper {
    Sale toSale(SaleDTO saleDTO);
    SaleDTO toSaleDTO(Sale sale);
}
