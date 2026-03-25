package com.ropathi.liveshop.mapper;


import com.ropathi.liveshop.model.dto.*;
import com.ropathi.liveshop.model.entity.ProductEntity;
import com.ropathi.liveshop.model.entity.PurchaseEntity;
import com.ropathi.liveshop.model.entity.PurchaseProductEntity;
import com.ropathi.liveshop.model.entity.SaleLiveEntity;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface SaleLiveMapping {

    @Mapping(source = "user.id", target = "user")
    SaleResponseDTO toDTO(SaleLiveEntity sale);

    @Mapping(source = "user", target = "user.id")
    @Mapping(source = "purchases", target = "purchases")
    SaleLiveEntity toEntity(SaleRequestDTO sale);

    @Mapping(source = "clientId", target = "client.id")
    PurchaseEntity purchaseRequestDTOToPurchaseEntity(PurchaseRequestDTO purchaseRequestDTO);

    @Mapping(target = "product", expression = "java(mapProduct(purchaseEntity))")
    @Mapping(target = "purchase", ignore = true)
    PurchaseProductEntity productRequestDTOToPurchaseProductEntity(ProductRequestDTO purchaseEntity);

    @Mapping(source = "client.id", target = "clientId")
    PurchaseResponseDTO purchaseEntityToPurchaseResponseDTO(PurchaseEntity purchaseEntity);

    @Mapping(source = "product.codigo", target = "code")
    @Mapping(source = "precio", target = "price")
    ProductResponseDTO purchaseProductEntityToProductResponseDTO(PurchaseProductEntity purchaseProductEntity);

    default ProductEntity mapProduct(ProductRequestDTO dto) {
        if (dto == null) return null;

        ProductEntity product = new ProductEntity();
        product.setCodigo(dto.getCodigo());
        return product;
    }

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(source = "user", target = "user.id")
    @Mapping(target = "purchases", ignore = true)
    void update(@MappingTarget SaleLiveEntity entity, SaleRequestDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updatePurchase(@MappingTarget PurchaseEntity entity, PurchaseRequestDTO dto);
}
