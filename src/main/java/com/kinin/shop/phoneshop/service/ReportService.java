package com.kinin.shop.phoneshop.service;

import com.kinin.shop.phoneshop.dto.ExpenseReportDTO;
import com.kinin.shop.phoneshop.dto.ProductReportDTO;
import com.kinin.shop.phoneshop.projection.ProductSold;

import java.time.LocalDate;
import java.util.List;

public interface ReportService {
    List<ProductSold> getProductSold(LocalDate startDate, LocalDate endDate);

    List<ProductReportDTO> getProductReport(LocalDate startDate, LocalDate endDate);

    List<ExpenseReportDTO> getExpenseReport(LocalDate startDate, LocalDate endDate);
}
