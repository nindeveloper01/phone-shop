package com.kinin.shop.phoneshop.service.impl;

import com.kinin.shop.phoneshop.dto.BrandDTO;
import com.kinin.shop.phoneshop.entity.Brand;
import com.kinin.shop.phoneshop.exception.ResourceNotFoundException;
import com.kinin.shop.phoneshop.mapper.BrandMapper;
import com.kinin.shop.phoneshop.repository.BrandRepository;
import com.kinin.shop.phoneshop.service.BrandService;
import com.kinin.shop.phoneshop.spec.BrandFilter;
import com.kinin.shop.phoneshop.spec.BrandSpec;
import com.kinin.shop.phoneshop.utils.PageUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class BrandServiceImpl implements BrandService {
    private final BrandRepository brandRepository;
    private final BrandMapper brandMapper;

    @Override
    public BrandDTO create(BrandDTO brandDTO) {
        Brand brand = brandMapper.toBrand(brandDTO);
        brandRepository.save(brand);
        return brandMapper.toBrandDTO(brand);
    }

    @Override
    public BrandDTO getById(Long brandId) {
        Brand brand =  getId(brandId);
        return brandMapper.toBrandDTO(brand);
    }

    @Override
    public Page<Brand> getBrands(Map<String, String> params) {
        BrandFilter brandFilter = new BrandFilter();

        if(params.containsKey("name")) {
            String name = params.get("name");
            brandFilter.setName(name);
        }

        if(params.containsKey("id")) {
            String id = params.get("id");
            brandFilter.setId(Integer.parseInt(id));
        }
        // @TODO add to a function for pageable
        int pageLimit = PageUtil.DEFAULT_PAGE_LIMIT;
        if(params.containsKey(PageUtil.PAGE_LIMIT)) {
            pageLimit = Integer.parseInt(params.get(PageUtil.PAGE_LIMIT));
        }

        int pageNumber = PageUtil.DEFAULT_PAGE_NUMBER;
        if(params.containsKey(PageUtil.PAGE_NUMBER)) {
            pageNumber = Integer.parseInt(params.get(PageUtil.PAGE_NUMBER));
        }

        BrandSpec brandSpec = new BrandSpec(brandFilter);

        Pageable pageable = PageUtil.getPageable(pageNumber, pageLimit);

        //Pageable
        //Page<Brand> findAll = brandRepository.findAll(brandSpec, org.springframework.data.domain.Pageable.ofSize(0));

        return brandRepository.findAll(brandSpec, pageable);
    }

    @Override
    public BrandDTO update(Long brandId, BrandDTO brandDTO) {
        Brand brand = getId(brandId);

        // 2. Update the existing entity's fields with data from the DTO
        brand.setName(brandDTO.getName());
        // Add other fields here if necessary, e.g., brand.setDescription(brandDTO.getDescription());

        // 3. Save the updated entity
        Brand updatedBrand = brandRepository.save(brand);

        // 4. Map the updated entity back to a DTO and return it
        return brandMapper.toBrandDTO(updatedBrand);
    }

    @Override
    public Brand getId(Long id) {
        return brandRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Brand not found",id));
    }
}
