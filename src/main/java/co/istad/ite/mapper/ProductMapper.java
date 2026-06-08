package co.istad.ite.mapper;

import co.istad.ite.model.dto.request.CreateProductRequest;
import co.istad.ite.model.dto.response.ProductResponse;
import co.istad.ite.model.entity.Product;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

import java.util.List;


@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductResponse productToProductResponse(Product product);

    Product createProductRequestToProduct(CreateProductRequest createProductRequest);

}
