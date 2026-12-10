package fr.simplon.domedespuys.service;

import com.fasterxml.jackson.annotation.JsonView;
import fr.simplon.domedespuys.dto.PageResponse;
import fr.simplon.domedespuys.dto.PurchaseDTO;
import fr.simplon.domedespuys.entities.Brand;
import fr.simplon.domedespuys.entities.Product;
import fr.simplon.domedespuys.entities.Purchase;
import fr.simplon.domedespuys.repositories.PurchaseRepository;
import fr.simplon.domedespuys.service.interfaces.IPurchaseService;
import fr.simplon.domedespuys.view.ProductView;
import fr.simplon.domedespuys.view.PurchaseView;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
@AllArgsConstructor
public class PurchaseServiceImpl implements IPurchaseService {
    private PurchaseRepository purchaseRepository;
    @Override
    public Purchase getById(String id) {
        return purchaseRepository.findById(Long.parseLong(id)).orElse(null);
    }
/*
    @Override
    public List<Purchase> getCollection() {
        return purchaseRepository.findAll();
    }*/
@Override
public Page<Purchase> getCollection(Pageable pageable) {
    return purchaseRepository.findAll(pageable);
}

    @Override
    public Purchase create(PurchaseDTO dto) {
        return null;
    }



    @Override
    public Purchase update(String id, PurchaseDTO dto) {
        return null;
    }
}
