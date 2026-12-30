package com.shopsphere.product.service;

import com.shopsphere.common.exception.DuplicateResourceException;
import com.shopsphere.common.exception.ResourceNotFoundException;
import com.shopsphere.product.dto.CreateProductDto;
import com.shopsphere.product.dto.ProductDto;
import com.shopsphere.product.dto.UpdateProductDto;
import com.shopsphere.product.entities.Product;
import com.shopsphere.product.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    public ProductDto createProduct(Long sellerId, CreateProductDto createProductDto) {
        if (productRepository.existsBySellerIdAndSku(sellerId, createProductDto.getSku())) {
            throw new DuplicateResourceException("DUPLICATE_SKU", "You already have a product with this SKU");
        }

        Product product = modelMapper.map(createProductDto, Product.class);
        product.setSellerId(sellerId);

        Product savedProduct = productRepository.save(product);
        log.info("Seller {} created product {}", sellerId, savedProduct.getId());

        return modelMapper.map(savedProduct, ProductDto.class);
    }

    public ProductDto getProductById(Long productId) {
        Product product = productRepository.findById(productId)
            .orElseThrow(() -> new ResourceNotFoundException("Product", productId));
        return modelMapper.map(product, ProductDto.class);
    }

    public List<ProductDto> getAllProducts() {
        return productRepository.findAll().stream()
            .map(product -> modelMapper.map(product, ProductDto.class))
            .toList();
    }

    public ProductDto updateProduct(Long sellerId, Long productId, UpdateProductDto updateProductDto) {
        Product product = getOwnedProduct(sellerId, productId);
        product.setTitle(updateProductDto.getTitle());
        product.setDescription(updateProductDto.getDescription());
        product.setPrice(updateProductDto.getPrice());

        Product updatedProduct = productRepository.save(product);
        return modelMapper.map(updatedProduct, ProductDto.class);
    }

    public void deleteProduct(Long sellerId, Long productId) {
        productRepository.delete(getOwnedProduct(sellerId, productId));
        log.info("Seller {} deleted product {}", sellerId, productId);
    }

    private Product getOwnedProduct(Long sellerId, Long productId) {
        return productRepository.findByIdAndSellerId(productId, sellerId)
            .orElseThrow(() -> new ResourceNotFoundException("Product", productId));
    }
}
