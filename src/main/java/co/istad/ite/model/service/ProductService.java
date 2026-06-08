package co.istad.ite.model.service;


import co.istad.ite.mapper.ProductMapper;
import co.istad.ite.model.dto.request.CreateProductRequest;
import co.istad.ite.model.dto.response.ProductResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService {

    List<ProductResponse> findAllProducts();
    ProductResponse findProductById(Integer id);
    ProductResponse saveProduct(CreateProductRequest createProductRequest);
    ProductResponse patchProductById(Integer id, CreateProductRequest createProductRequest);
    Integer deleteProductById(Integer id);
}
