package com.kinin.shop.phoneshop.controller;

import ch.qos.logback.core.model.Model;
import com.kinin.shop.phoneshop.dto.BrandDTO;
import com.kinin.shop.phoneshop.dto.ModelDTO;
import com.kinin.shop.phoneshop.dto.PageDTO;
import com.kinin.shop.phoneshop.entity.Brand;
import com.kinin.shop.phoneshop.mapper.BrandMapper;
import com.kinin.shop.phoneshop.service.BrandService;
import com.kinin.shop.phoneshop.service.ModelService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("brands")
@SecurityRequirement(name = "bearerAuth")
public class BrandController{
    private final BrandService brandService;
    private final ModelService modelService;
    @PreAuthorize("hasAuthority('brand:write')")
    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<?> create(@RequestBody BrandDTO brandDTO) {
        BrandDTO brand = brandService.create(brandDTO);
        return ResponseEntity.ok(brand);
    }
    @GetMapping("{id}")
    @PreAuthorize("hasAuthority('brand:read')")
    public ResponseEntity<?> getOneBrand(@PathVariable("id") Long brandId){
        BrandDTO brand = brandService.getById(brandId);
        return ResponseEntity.ok(brand);
    }
    @PreAuthorize("hasAuthority('brand:read')")
    @GetMapping
    public ResponseEntity<?> getBrands(@RequestParam Map<String, String> params){
        Page<Brand> page = brandService.getBrands(params);

        PageDTO pageDTO = new PageDTO(page);
        return ResponseEntity.ok(pageDTO);

    }

//    @PreAuthorize("hasAuthority('brand:write')")
    @PutMapping("{id}")
    public ResponseEntity<?> update(@PathVariable("id") Long brandId, @RequestBody BrandDTO brandDTO){
        BrandDTO brand = brandService.update(brandId, brandDTO);
        return ResponseEntity.ok( brand);
    }

    @GetMapping("{id}/models")
    public ResponseEntity<?> getModelsByBrand(@PathVariable("id") Long brandId){
        List<ModelDTO> brands = modelService.getByBrand(brandId);
        return ResponseEntity.ok(brands);
    }
}
