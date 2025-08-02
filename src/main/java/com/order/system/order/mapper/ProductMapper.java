package com.order.system.order.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.order.system.order.dto.ProductDto;
import com.order.system.order.entity.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDto toDto(Product product);

    Product toEntity(ProductDto productDto);

    // update risorsa
    @Mapping(target = "id", ignore = true)
    void updateProductFromDto(ProductDto dto, @MappingTarget Product entity);
}
