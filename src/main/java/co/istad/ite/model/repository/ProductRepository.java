package co.istad.ite.model.repository;


import co.istad.ite.model.dto.request.CreateProductRequest;
import co.istad.ite.model.dto.response.ProductResponse;
import co.istad.ite.model.entity.Product;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Repository
public class ProductRepository {

    List<Product> products = new ArrayList<>(
            List.of(new Product(1, "Coca", "Drink", BigDecimal.valueOf(1.2)),
                    new Product(2, "Fanta", "Drink", BigDecimal.valueOf(1.1)),
                    new Product(3, "Pepsi", "Drink", BigDecimal.valueOf(1.0)))
    );


    public List<Product> getAllProducts(){
        return products;
    }

    public Product getProductById(Integer id){
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Id not found"));
    }

    public Product createNewProduct(Product product){
        products.add(product);
        return product;
    }

    public Product patchProductById(Integer id, Product product){
        Product updateProduct = getProductById(id);
            if (updateProduct.getId().equals(id)){
                if (product.getName() != null) {
                    updateProduct.setId(product.getId());
                }
                if (product.getDescription() != null) {
                    updateProduct.setDescription(product.getDescription());
                }
                if (product.getPrice() != null) {
                    updateProduct.setPrice(product.getPrice());
                }
                return updateProduct;
            } else return updateProduct;
    }

    public Integer deleteProductById(Integer id){
        Product deleteProduct = getProductById(id);

        if (deleteProduct.getId().equals(id)){
            products.remove(deleteProduct);
            return 1;
        } else return 0;

    }

//    public Product getProductById(Integer id){
//        return produc
//    }
}
