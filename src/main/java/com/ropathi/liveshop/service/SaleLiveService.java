package com.ropathi.liveshop.service;

import com.ropathi.liveshop.mapper.SaleLiveMapping;
import com.ropathi.liveshop.model.dto.ProductRequestDTO;
import com.ropathi.liveshop.model.dto.PurchaseRequestDTO;
import com.ropathi.liveshop.model.dto.SaleRequestDTO;
import com.ropathi.liveshop.model.dto.SaleResponseDTO;
import com.ropathi.liveshop.model.entity.*;
import com.ropathi.liveshop.repository.ProductRepository;
import com.ropathi.liveshop.repository.SaleLiveRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Log4j2
@RequiredArgsConstructor
public class SaleLiveService {

    private final SaleLiveRepository repository;
    private final ProductRepository productRepository;

    private final SaleLiveMapping mapping;

    public SaleResponseDTO create(SaleRequestDTO dto) {
        SaleLiveEntity sale = mapping.toEntity(dto);

        sale.getPurchases().forEach(purchase -> {
            purchase.setSale(sale);

            purchase.getProducts().forEach(pp -> {
                pp.setPurchase(purchase);

                ProductEntity product = new ProductEntity();
                product.setCodigo(pp.getProduct().getCodigo());

                pp.setProduct(product);
            });
        });

        SaleResponseDTO saleResponseDTO = mapping.toDTO(repository.save(sale));
        saleResponseDTO.setDuration(Duration.between(saleResponseDTO.getDateStart(), saleResponseDTO.getDateFinish()));
        return saleResponseDTO;
    }

    public SaleResponseDTO getById(Long id) {
        SaleLiveEntity sale = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sale not found"));
        SaleResponseDTO saleResponseDTO = mapping.toDTO(sale);
        return saleResponseDTO;
    }

    public List<SaleResponseDTO> getAll(Long id) {
        return repository.findByUser(UserEntity.builder().id(id).build())
                .stream()
                .map(saleLiveEntity -> {SaleResponseDTO saleResponseDTO = mapping.toDTO(saleLiveEntity);
        saleResponseDTO.setDuration(Duration.between(saleResponseDTO.getDateStart(), saleResponseDTO.getDateFinish()));
                return saleResponseDTO;})
                .collect(Collectors.toList());
    }

    public SaleResponseDTO update(Long id, SaleRequestDTO dto) {

        SaleLiveEntity existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sale not found"));

        existing.setTotalSale(dto.getTotalSale());
        existing.setTotalClients(dto.getTotalClients());
        existing.setTotalPurchases(dto.getTotalPurchases());
        existing.setDateStart(dto.getDateStart());
        existing.setDateFinish(dto.getDateFinish());

        existing.getPurchases().clear();
        SaleLiveEntity mapped = mapping.toEntity(dto);

        if (mapped.getPurchases() != null) {
            mapped.getPurchases().forEach(purchase -> {

                purchase.setSale(existing);

                if (purchase.getProducts() != null) {
                    purchase.getProducts().forEach(pp -> {
                        pp.setPurchase(purchase);

                        ProductEntity product = new ProductEntity();
                        product.setCodigo(pp.getProduct().getCodigo());

                        product = productRepository.save(product);

                        pp.setProduct(product);
                    });
                }

                existing.getPurchases().add(purchase);
            });
        }

        SaleLiveEntity saved = repository.save(existing);

        SaleResponseDTO response = mapping.toDTO(saved);

        response.setDuration(Duration.between(
                response.getDateStart(),
                response.getDateFinish()
        ));

        return response;
    }
    public void delete(Long id) {
        repository.deleteById(id);
    }

    public SaleResponseDTO start(SaleRequestDTO dto) {
        SaleLiveEntity sale = mapping.toEntity(dto);
        List<PurchaseEntity> purchasesE = new ArrayList<>();
        sale.setPurchases(purchasesE);
        SaleResponseDTO saleDTO = mapping.toDTO(repository.save(sale));
        return saleDTO;
    }

    public SaleResponseDTO createPurchase(SaleRequestDTO dto, Long id) {
        Optional<SaleLiveEntity> existing = repository.findById(id);

        if (existing.isPresent()) {
            SaleLiveEntity sale = existing.get();

            PurchaseEntity purchaseEntity =
                    mapping.purchaseRequestDTOToPurchaseEntity(dto.getPurchases().getFirst());

            purchaseEntity.setSale(sale);
            sale.getPurchases().add(purchaseEntity);

            SaleLiveEntity saved = repository.save(sale);

            return mapping.toDTO(saved);
        } else {
            return SaleResponseDTO.builder().build();
        }
    }

    public SaleResponseDTO finish(SaleRequestDTO dto, Long id) {
        Optional<SaleLiveEntity> existing = repository.findById(id);

        if (existing.isEmpty()) {
            return SaleResponseDTO.builder().build();
        }

        SaleLiveEntity sale = existing.get();

        mapping.update(sale, dto);

        for (PurchaseEntity purchase : sale.getPurchases()) {

            purchase.setSale(sale);

            PurchaseRequestDTO purchaseDTO = dto.getPurchases().stream()
                    .filter(p -> Objects.equals(p.getClientId(), purchase.getClient().getId()))
                    .findFirst()
                    .orElse(null);

            if (Objects.nonNull(purchaseDTO)) {
                log.info("purchaseDTO: {}", purchaseDTO);
                mapping.updatePurchase(purchase, purchaseDTO);

                // 🔥 CLAVE: eliminar productos viejos
                if (purchase.getProducts() != null) {
                    purchase.getProducts().clear();
                }

                List<PurchaseProductEntity> newProducts = new ArrayList<>();

                if (Objects.nonNull(purchaseDTO.getProducts())) {

                    for (ProductRequestDTO ppDTO : purchaseDTO.getProducts()) {

                        PurchaseProductEntity pp = new PurchaseProductEntity();

                        pp.setPurchase(purchase);
                        ProductEntity product = new ProductEntity();
                        product.setCodigo(ppDTO.getCodigo());
                        product = productRepository.save(product);
                        pp.setProduct(product);
                        pp.setColor(ppDTO.getColor());
                        pp.setPrecio(ppDTO.getPrecio());

                        newProducts.add(pp);
                    }
                }

                purchase.getProducts().clear();
                purchase.getProducts().addAll(newProducts);
            }
        }

        SaleLiveEntity saved = repository.save(sale);

        return mapping.toDTO(saved);
    }
}
