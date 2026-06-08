package co.istad.ite.model.service.impl;

import co.istad.ite.mapper.ProductMapper;
import co.istad.ite.model.dto.request.CreateProductRequest;
import co.istad.ite.model.dto.response.ProductResponse;
import co.istad.ite.model.entity.Product;
import co.istad.ite.model.repository.ProductRepository;
import co.istad.ite.model.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;
import java.util.Random;


@Service
public class ProductServiceImpl implements ProductService {

    private final ProductMapper productMapper;
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductMapper productMapper,
                              ProductRepository productRepository){
        this.productMapper = productMapper;
        this.productRepository = productRepository;
    }

    @Override
    public List<ProductResponse> findAllProducts() {
        return productRepository.getAllProducts()
                .stream()
                .map(productMapper::productToProductResponse)
                .toList();
    }

    @Override
    public ProductResponse saveProduct(CreateProductRequest createProductRequest) {
        Product newProduct = productMapper.createProductRequestToProduct(createProductRequest);
        newProduct.setId(new Random().nextInt(999));
        return productMapper.productToProductResponse( productRepository.createNewProduct(newProduct));
    }

    @Override
    public ProductResponse findProductById(Integer id) {
        return productMapper.productToProductResponse(productRepository.getProductById(id));
    }

    @Override
    public ProductResponse patchProductById(Integer id, CreateProductRequest createProductRequest) {
        Product updateProduct = productMapper.createProductRequestToProduct(createProductRequest);
        return productMapper.productToProductResponse(productRepository.patchProductById(id, updateProduct));
    }

    @Override
    public Integer deleteProductById(Integer id) {
        return productRepository.deleteProductById(id);
    }
}
