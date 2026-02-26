package com.kinin.shop.phoneshop.service;

import com.kinin.shop.phoneshop.dto.SaleDTO;
import com.kinin.shop.phoneshop.entity.Sale;

public interface SaleService {
    void sell(SaleDTO saleDTO);
    Sale getById(Long saleId);
    void cancelSale(Long saleId);
}
