package com.project.shop.Mapper;

import com.project.shop.DTO.Request.BrandDTO;
import com.project.shop.Model.Brand;
import org.springframework.stereotype.Component;

@Component
public class BrandMapper {
    public Brand toEntity(BrandDTO request
    ) {
        Brand brand = new Brand();
        brand.setName(request.getName());
        brand.setLogo(request.getLogo());
        return brand;
    }
}
