package fr.simplon.domedespuys.service;

import fr.simplon.domedespuys.dto.AddressDTO;
import fr.simplon.domedespuys.dto.ImageDTO;
import fr.simplon.domedespuys.dto.ProductDTO;
import fr.simplon.domedespuys.entities.Address;
import fr.simplon.domedespuys.entities.Brand;
import fr.simplon.domedespuys.entities.Product;
import fr.simplon.domedespuys.entities.PurchaseProduct;
import fr.simplon.domedespuys.repositories.ProductRepository;
import fr.simplon.domedespuys.service.interfaces.IBrandService;
import fr.simplon.domedespuys.service.interfaces.IImageService;
import fr.simplon.domedespuys.service.interfaces.IProductService;
import fr.simplon.domedespuys.utils.Slugger;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements IProductService {
    private Slugger slugger;
    private ProductRepository productRepository;
    private final IImageService imageService;
    private final IBrandService brandService;
/*
    @Override
    public List<Product> getCollection() {
        return productRepository.findAll();
    }*/
    @Override
    public Page<Product> getCollection(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    @Override
    public Product getById(String id) {
        return productRepository
                .findById(Long.parseLong(id))
                .orElse(null);
    }

    @Override
    public Product create(ProductDTO dto) {
        Product product = new Product();
        dtoToObject(dto, product);
        product.setBrand(brandService.getById(String.valueOf(dto.brandId)));
        productRepository.saveAndFlush(product);

      for(ImageDTO imageDTO : dto.images) {
            imageService.create(imageDTO, product);
        }

        productRepository.flush();
        return product;
    }

    @Override
    public boolean delete(String id) {
        return false;
    }

    @Override
    public Product update(String id, ProductDTO dto) {
        Product product = getById(id);
        if (product != null) {
            dtoToObject(dto, product);
            product.setBrand(brandService.getById(String.valueOf(dto.brandId)));
            productRepository.saveAndFlush(product);

            for(ImageDTO imageDTO : dto.images) {
                imageService.create(imageDTO, product);
            }
            productRepository.flush();
        }
        return product;

    }

    private void dtoToObject(ProductDTO dto, Product product) {
        product.setLabel(dto.label);
        product.setDescription(dto.description);
        product.setSlug(slugger.slugify(dto.label));
        product.setPrice(dto.price);
        product.setCreatedAt(LocalDateTime.now());
    }

}