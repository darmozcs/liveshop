package com.ropathi.liveshop.service;

import com.ropathi.liveshop.mapper.SaleLiveMapping;
import com.ropathi.liveshop.model.dto.SaleRequestDTO;
import com.ropathi.liveshop.model.dto.SaleResponseDTO;
import com.ropathi.liveshop.model.entity.ProductEntity;
import com.ropathi.liveshop.model.entity.PurchaseProductEntity;
import com.ropathi.liveshop.model.entity.SaleLiveEntity;
import com.ropathi.liveshop.model.entity.UserEntity;
import com.ropathi.liveshop.repository.SaleLiveRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Log4j2
@RequiredArgsConstructor
public class SaleLiveService {

    private final SaleLiveRepository repository;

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
        saleResponseDTO.setDuration(Duration.between(saleResponseDTO.getDateStart(), saleResponseDTO.getDateFinish()));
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

        SaleResponseDTO saleResponseDTO = mapping.toDTO(repository.save(existing));
        saleResponseDTO.setDuration(Duration.between(saleResponseDTO.getDateStart(), saleResponseDTO.getDateFinish()));
        return saleResponseDTO;
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
