package com.ropathi.liveshop.controller;

import com.ropathi.liveshop.model.dto.SaleRequestDTO;
import com.ropathi.liveshop.model.dto.SaleResponseDTO;
import com.ropathi.liveshop.service.SaleLiveService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/live")
@RequiredArgsConstructor
public class SaleController {

    private final SaleLiveService saleService;

    @PostMapping
    public SaleResponseDTO create(@RequestHeader("User-Id") Long id, @RequestBody SaleRequestDTO dto) {
        return saleService.create(dto);
    }

    @GetMapping("/{id}")
    public SaleResponseDTO getById(@PathVariable Long id) {
        return saleService.getById(id);
    }

    @GetMapping
    public List<SaleResponseDTO> getAll(@RequestHeader("User-Id") Long id) {
        return saleService.getAll(id);
    }

    @PutMapping("/{id}")
    public SaleResponseDTO update(@PathVariable Long id,
                                  @RequestBody SaleRequestDTO dto) {
        return saleService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        saleService.delete(id);
    }

    @PostMapping("/start")
    public SaleResponseDTO start(@RequestBody SaleRequestDTO dto) {
        return saleService.start(dto);
    }

    @PostMapping("/{id}/buy")
    public SaleResponseDTO createPurchase(@PathVariable Long id, @RequestBody SaleRequestDTO dto) {
        return saleService.createPurchase(dto, id);
    }

    @PostMapping("/{id}/finish")
    public SaleResponseDTO finish(@PathVariable Long id, @RequestBody SaleRequestDTO dto) {
        return saleService.finish(dto, id);
    }
}
