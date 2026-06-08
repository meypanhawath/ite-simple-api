package co.istad.ite.controller;


import co.istad.ite.model.dto.request.CreateProductRequest;
import co.istad.ite.model.dto.response.ProductResponse;
import co.istad.ite.model.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("api/v1/products")
public class ProductRestController {

    private final ProductService productService;

    public ProductRestController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping("")
    public Map<String, Object> getAllProducts(){
        Map<String, Object> response = new HashMap<>(
                Map.of("status", HttpStatus.OK.value(),
                        "message", "Retrieve data successfully!",
                        "payload", productService.findAllProducts()
                        )
        );
        return response;
    }

    @GetMapping("{id}")
    public Map<String, Object> getProductById(@PathVariable Integer id){
        Map<String, Object> response = new HashMap<>(
                Map.of("status", HttpStatus.OK.value(),
                        "message", "Retrieve data successfully!",
                        "payload", productService.findProductById(id)
                )
        );
        return response;
    }

    @PostMapping("")
    public Map<String, Object> createNewProduct(@Validated @RequestBody CreateProductRequest createProductRequest){
        Map<String, Object> response = new HashMap<>(
                Map.of("status", HttpStatus.OK.value(),
                        "message", "Retrieve data successfully!",
                        "payload", productService.saveProduct(createProductRequest)
                )
        );
        return response;
    }

    @PatchMapping("{id}")
    public Map<String, Object> updateProductById(@PathVariable Integer id,
                                                 @RequestBody CreateProductRequest createProductRequest){
        Map<String, Object> response = new HashMap<>(
                Map.of("status", HttpStatus.OK.value(),
                        "message", "Retrieve data successfully!",
                        "payload", productService.patchProductById(id, createProductRequest)
                )
        );
        return response;
    }

    @DeleteMapping("{id}")
    public Map<String, Object> deleteProductById(@PathVariable Integer id){
        Map<String, Object> response = new HashMap<>(
                Map.of("status", HttpStatus.OK.value(),
                        "message", "Retrieve data successfully!",
                        "payload", productService.deleteProductById(id)
                )
        );
        return response;
    }

}
