package com.kinin.shop.phoneshop.controller;

import com.kinin.shop.phoneshop.dto.ColorDTO;
import com.kinin.shop.phoneshop.entity.Color;
import com.kinin.shop.phoneshop.entity.Product;
import com.kinin.shop.phoneshop.service.ColorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/colors")
public class ColorController {
    private final ColorService colorService;
    @PostMapping
    public ResponseEntity<?> create(@RequestBody ColorDTO color) {
        ColorDTO colorDTO = colorService.create(color);
        return ResponseEntity.ok(colorDTO);
    }
}
